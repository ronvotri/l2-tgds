"""Speak only server-authorized trade facts. Java still owns stock, price and actions."""
import re
from viet_support import fold

def amount(n):
    n=int(n)
    if n>=1000000:return f'{n/1000000:g}kk'
    if n>=1000:return f'{n/1000:g}k'
    return str(n)

def reply(mode, message, headers):
    q=re.sub(r'\s+', ' ', fold(message)).strip(' .!')
    if mode=='NOSELL':
        verb='mua' if headers.get('X-Deal','').upper()=='SELL' else 'bán'
        return f'Hiện các bot không {verb} {message.strip()}. Bạn thử cửa hàng NPC hoặc người chơi khác nhé.'
    if mode not in ('WHISPER','OFFER'):return None
    side=headers.get('X-Deal-Side','').upper()
    item=headers.get('X-Deal-Item','').strip()
    unit=headers.get('X-Deal-Unit-Price','')
    count=headers.get('X-Deal-Count','')
    valid=(side in ('SELL','BUY') and item and unit.isdigit() and int(unit)>0)
    accepted=bool(re.fullmatch(r'(?:deal|yes|ok|okay|dong y|chot(?: di| nha| nhe)?|toi dong y|tui dong y|minh dong y|mua luon|lay luon|ban luon|trade|giao dich)(?:[, ]+meet at (?:gatekeeper|warehouse))?',q))
    accepted=accepted or q in ('lets meet','meet me','deal meet at gatekeeper','deal meet at warehouse')
    cancelled=q in ('cancel deal','huy','huy giao dich','khong mua','khong mua nua','khong ban','khong ban nua')
    trade_intent=accepted or cancelled or bool(re.search(r'\b(?:wtb|wts|trade|giao dich|mua|ban do|chot|meet|gap o)\b',q))
    if not valid:
        if mode=='OFFER' or trade_intent:
            return 'Chưa có đơn mua bán được server xác nhận với mình. Bạn rao !mua Karmian Gloves (hoặc !mua tay karmian), rồi trả lời đúng bot gửi giá nhé.'
        return None
    action='bán' if side=='SELL' else 'mua'
    needs=headers.get('X-Deal-Needs-Count','false').lower()=='true'
    if cancelled:return 'Đã nhận yêu cầu hủy giao dịch. [[MEET:cancel]]'
    if needs:return f'Mình {action} {item}, giá {amount(unit)} Adena mỗi cái. Bạn cần bao nhiêu cái?'
    if not count.isdigit() or int(count)<=0:
        return 'Server chưa xác nhận số lượng. Bạn cho biết số lượng muốn giao dịch nhé.'
    qty=int(count); total=qty*int(unit)
    plus=headers.get('X-Deal-Enchant','0')
    name=(f'+{plus} ' if plus.isdigit() and int(plus)>0 else '')+item
    details=f'{qty} {name}, tổng {amount(total)} Adena'
    decision=headers.get('X-Deal-Decision','').upper()
    if decision=='REJECT':return f'Mình chưa đồng ý giá bạn đề nghị. Giá hiện tại: {details}. Bạn muốn mua bán với giá này không?'
    if decision=='CLARIFY':return f'Bạn đang nói giá hay số lượng? Giá hiện tại: {details}. Bạn ghi rõ giúp mình nhé.'
    state=headers.get('X-Meet-State','').lower()
    if accepted:
        spot=headers.get('X-Meet-Spot','gatekeeper').lower()
        if 'warehouse' in q:spot='warehouse'
        elif 'gatekeeper' in q:spot='gatekeeper'
        if spot not in ('gatekeeper','warehouse'):spot='gatekeeper'
        # Tags are transition requests only. The game checks the player's explicit
        # acceptance, current deal, stock and meeting status before acting.
        return f'Chốt {details}. Mình mở cửa hàng giao dịch khi đến chỗ hẹn. [[SHOP]] [[MEET:{spot}]]'
    if state=='travelling':return f'Đơn hiện tại: {details}. Mình đang đi đến chỗ hẹn; đến nơi bạn bấm vào cửa hàng của mình để mua bán nhé.'
    if state=='waiting':return f'Đơn hiện tại: {details}. Bạn đến chỗ hẹn và bấm vào cửa hàng của mình để mua bán nhé.'
    return f'Mình {action} {details}. Nếu đồng ý, bạn nhắn “dong y”; mình sẽ hẹn tại Gatekeeper và mở cửa hàng khi đến nơi.'
