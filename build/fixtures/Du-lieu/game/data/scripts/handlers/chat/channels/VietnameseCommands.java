package handlers.chat.channels;

import java.text.Normalizer;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Translate explicit commands and structured Living Worlds shout queries; ordinary conversation is never rewritten. */
public final class VietnameseCommands {
    private static final Pattern RECRUIT_ROLE_CHECK = Pattern.compile(
        "\\b(?:team|healer|hoi mau|buffer|ho tro|buff|tank|do don|nuker|phap su|archer|cung thu|dagger|sat thu"
        + "|warrior|chien binh|dd|sat thuong|prophet|pp|se|ee|bd|sws|wc|ol|shillien|dark elf|darkelf|df|de"
        + "|human|nguoi|orc|dance|dancer|mua kiem|sing|singer|hat kiem|warcryer|war cryer|overlord)\\b");

    private static final Pattern LEVEL_NUM = Pattern.compile("(?:\\b(?:lv|lvl|level|cap(?: do)?|tam)\\s*\\.?\\s*(\\d{1,2})\\b|\\b(\\d{1,2})\\s*(?:lv|lvl|level|cap)\\b)");
    private static final Pattern ANY_LEVEL_NUM = Pattern.compile("\\b(\\d{1,2})\\b");

    private static final Pattern CLAN_ASK_RE = Pattern.compile(
        "^(?:(?:co|con|ai biet)\\s+)?(?:bang|bang hoi|clan|guild|hoi)\\s+nao\\s+(?:dang\\s+)?(?:tuyen|nhan|con cho|con slot|cho vao)\\b.*"
        + "|^(?:!?\\s*)?(?:tim|can tim|muon tim|xin vao|can vao|muon vao|cho minh vao|cho toi vao|cho xin vao)\\s+(?:1\\s+|mot\\s+)?(?:bang|bang hoi|clan|guild)(?:\\b.*)?$");

    private static final Pattern CASTLE_OWNER_RE = Pattern.compile(
        "(?:\\b(?:ai|bang nao|hoi nao|clan nao|ben nao)\\s+(?:dang\\s+)?(?:giu|cam|chiem|so huu|lam chu)(?:\\s+thanh)?\\b"
        + "|\\bthanh\\s+[a-z]+\\s+(?:cua ai|cua bang nao|ai giu|bang nao giu|thuoc ve ai)\\b)");

    private static final Pattern CASTLE_SIEGE_RE = Pattern.compile(
        "\\b(?:cong thanh|thu thanh|lich siege|dang ky siege|dang ky cong thanh)\\b");

    private static final Pattern SPOT_ASK_RE = Pattern.compile(
        "(?:\\b(?:farm|cay|cay cap|train|luyen|luyen cap|san|danh quai|up cap|up lv|len cap)\\b[^.!?]{0,25}?\\b(?:o dau|cho nao|bai nao|map nao|khu nao|vung nao)\\b"
        + "|\\b(?:o dau|cho nao|bai nao|map nao|khu nao)\\b[^.!?]{0,25}?\\b(?:farm|cay|cay cap|train|luyen|san|danh quai|ngon|on)\\b"
        + "|\\b(?:bai|cho|map|khu)\\s+(?:farm|cay|train|luyen|san)\\b)");

    private static final Pattern RAID_ASK_RE = Pattern.compile(
        "(?:\\b(?:di|san|danh|lap doi|tim doi|co doi nao|co nhom nao|co ai|ai)\\b[^.!?]{0,25}?\\b(?:raid|raid boss|rb|boss)\\b"
        + "|\\b(?:boss|raid boss|rb|queen ant|qa|aq|core|orfen|zaken|baium|antharas|valakas|frintezza|barakiel)\\b[^.!?]{0,25}?"
        + "\\b(?:con song|chet chua|ra chua|spawn chua|hoi sinh chua|co ai di|ai di|ai san|ai danh)\\b"
        + "|\\b(?:co ai|ai)\\s+(?:dang\\s+)?(?:di\\s+)?(?:san|danh)\\s+(?:queen ant|qa|aq|core|orfen|zaken|baium|antharas|valakas|frintezza|barakiel)\\b)");

    private static final Pattern PLACE_AFTER_RE = Pattern.compile(
        "^(?:co ai|ai dang|co nguoi nao|co ban nao|ai)\\s+(?:dang\\s+)?(?:o\\s+gan|o\\s+quanh|o|tai|gan|quanh)\\s+(.+?)$");

    private static final Pattern PLACE_BEFORE_RE = Pattern.compile(
        "^(?:o\\s+gan|o\\s+quanh|o|tai|gan|quanh)\\s+(.+?)\\s+(?:co ai|co nguoi nao|ai o do)\\b.*$");

    private static final Pattern PLACE_TAIL_STRIP = Pattern.compile(
        "(?i)\\s+(?:không|khong|ko|k|hông|hong|chưa|chua|vậy|vay|thế|the|nhỉ|nhi|ạ|a|ơi|oi|anh em|ae|mọi người|moi nguoi|[?.!,])+$");

    private static final Pattern GROUP_LEVEL_ASK_RE = Pattern.compile(
        "^(?:co ai|ai|co ban nao|co nguoi nao|tim nguoi|can nguoi)\\b.*\\b(?:cap|cap do|lv|lvl|level)\\s*\\.?\\s*(\\d{1,2})\\b.*$");

    private static final Pattern GROUP_ASK_RE = Pattern.compile(
        "^(?:!?\\s*)?(?:tim nhom|tim to doi|tim doi|tim nguoi di san|tim nguoi farm|tim nguoi cay|tim pt|can pt|can nhom|can to doi"
        + "|(?:co ai|ai)\\s+(?:ranh\\s+|muon\\s+|can\\s+)?(?:lap doi|lap nhom|vao doi|vao nhom|pt|party|di san chung|di farm chung|cay chung|di chung|duo))\\b.*$");

    private VietnameseCommands() {}

    public static String fold(String text) {
        return Normalizer.normalize(text.replace('đ','d').replace('Đ','D'),Normalizer.Form.NFD)
            .replaceAll("\\p{M}+", "").toLowerCase(Locale.ROOT).trim().replaceAll("\\s+", " ");
    }

    public static String recruitment(String text) {
        String trimmed = text.trim();
        boolean bang = trimmed.startsWith("!");
        String body = fold(text).replaceFirst("^!", "").trim();
        if (!body.matches("^(tim|tuyen)(\\s+.*)?$")) return text;
        String afterVerb = body.replaceFirst("^(tim|tuyen)\\s*", "");
        // Do not hijack Living Worlds clan/group questions like "tìm bang" or "tìm nhóm";
        // preserve "!tim team" and explicit phantom class/role recruitment.
        if (body.matches("(?:tim|tuyen) (?:team|pt|doi)(?: farm)?(?: (?:lv|lvl|level|cap|cap do) ?[0-9]{1,2})?")) {
            if (!bang && body.startsWith("tim doi") && !body.contains("farm")) {
                return text;
            }
            Matcher level = Pattern.compile("(?:lv|lvl|level|cap(?: do)?)\\s*([0-9]{1,2})").matcher(body);
            String wantedLevel = level.find() ? level.group(1) : "60";
            return "lf tank healer prophet se bd sws 2 dd farm lv " + wantedLevel;
        }
        if (afterVerb.isEmpty() || !RECRUIT_ROLE_CHECK.matcher(afterVerb).find()) {
            return text;
        }
        body=body.replaceFirst("^(tim|tuyen)(?=\\s|$)","lf");
        String[][] terms={{"hoi mau","healer"},{"ho tro","buffer"},{"do don","tank"},
            {"phap su","nuker"},{"cung thu","archer"},{"sat thu","dagger"},
            {"chien binh","warrior"},{"sat thuong","dd"},{"cap do","lv"},{"cap","lv"}};
        for(String[] term:terms)body=body.replaceAll("\\b"+term[0]+"\\b",term[1]);
        // Exact requested profession wins; no new skills are granted to that class.
        body=body.replaceAll("\\b(?:buff )?(?:df|de|dark elf|darkelf|shillien elder)\\b", "se");
        body=body.replaceAll("\\b(?:buff )?(?:human|nguoi)\\b", "prophet");
        body=body.replaceAll("\\b(?:dance|dancer|mua kiem)\\b", "bd");
        body=body.replaceAll("\\b(?:sing|singer|hat kiem)\\b", "sws");
        body=body.replaceAll("\\b(?:buff )?orc\\b", "wc");
        body=body.replaceAll("\\b(?:warcryer|war cryer)\\b", "wc");
        body=body.replaceAll("\\boverlord\\b", "ol");
        body=body.replaceAll("\\bbuff\\s+(?=(?:pp|prophet|se|ee|bd|sws|wc|ol)\\b)", "");
        if(body.matches("lf(?:\\s+(?:buff|buffer))?"))body="lf prophet";
        body=body.replaceAll("\\b(?:buff|buffer)(?=\\s+(?:lv|level|lvl)\\b|$)", "prophet");
        if(!body.matches(".*\\b(?:lv|level|lvl)\\s*\\.?\\s*\\d+.*"))body+=" lv 60";
        return body;
    }

    /** Convert structured Vietnamese world/clan/party shout questions for LivingChatter while leaving normal chat untouched. */
    public static String livingShout(String text) {
        if (text == null || text.isBlank()) return text;
        String recruited = recruitment(text);
        if (!recruited.equals(text)) return recruited;

        String f = fold(text).replaceAll("[?.!,;]+$", "").trim();
        if (f.isEmpty()) return text;

        // 1. Clan recruitment question ("có bang nào tuyển không?", "tìm bang", "xin vào bang")
        if (CLAN_ASK_RE.matcher(f).matches()) {
            return "any clan recruiting?";
        }

        // 2. Castle owner / siege questions ("ai giữ thành Aden?", "tuần này có công thành không?")
        if (CASTLE_OWNER_RE.matcher(f).find()) {
            return "who owns castle? " + text;
        }
        if (CASTLE_SIEGE_RE.matcher(f).find()) {
            if (f.contains("dang ky") || f.contains("tan cong") || f.contains("phe cong")) {
                return "who is attacking siege? " + text;
            }
            return "any siege this week? " + text;
        }

        // 3. Hunting spot by level ("cấp 30 farm ở đâu?", "bãi train lv 40 ở đâu?")
        if (SPOT_ASK_RE.matcher(f).find()) {
            int lvl = extractLevel(f, true);
            return lvl > 0 ? ("where to level at " + lvl + "?") : "where to level?";
        }

        // 4. Raid boss question ("có ai đi săn Queen Ant không?", "ai đi raid không?")
        if (RAID_ASK_RE.matcher(f).find()) {
            return "anyone going to raid? " + text;
        }

        // 5. Group / level party question ("có ai cấp 25 không?", "tìm nhóm cấp 30", "có ai lập đội không?")
        Matcher gl = GROUP_LEVEL_ASK_RE.matcher(f);
        if (gl.matches()) {
            int lvl = Integer.parseInt(gl.group(1));
            if (lvl >= 1 && lvl <= 80) {
                return "any level " + lvl + " around?";
            }
        }
        if (GROUP_ASK_RE.matcher(f).matches()) {
            int lvl = extractLevel(f, false);
            return lvl > 0 ? ("any level " + lvl + " around?") : "looking for party";
        }

        // 6. Who is at <town/zone> ("có ai ở Giran không?", "ở Cruma Tower có ai không?")
        String place = extractPlace(f);
        if (place != null && place.length() >= 3 && place.length() <= 40) {
            return "anyone in " + place + "?";
        }

        return text;
    }

    private static int extractLevel(String folded, boolean allowBareNumber) {
        Matcher m = LEVEL_NUM.matcher(folded);
        if (m.find()) {
            String g = m.group(1) != null ? m.group(1) : m.group(2);
            int v = Integer.parseInt(g);
            if (v >= 1 && v <= 80) return v;
        }
        if (allowBareNumber) {
            Matcher b = ANY_LEVEL_NUM.matcher(folded);
            if (b.find()) {
                int v = Integer.parseInt(b.group(1));
                if (v >= 1 && v <= 80) return v;
            }
        }
        return 0;
    }

    private static String extractPlace(String folded) {
        String candidate = null;
        Matcher m1 = PLACE_AFTER_RE.matcher(folded);
        if (m1.matches()) {
            candidate = m1.group(1);
        } else {
            Matcher m2 = PLACE_BEFORE_RE.matcher(folded);
            if (m2.matches()) {
                candidate = m2.group(1);
            }
        }
        if (candidate == null) return null;
        String prev;
        do {
            prev = candidate;
            candidate = PLACE_TAIL_STRIP.matcher(candidate).replaceAll("").trim();
        } while (!candidate.equals(prev));
        candidate = candidate.replaceFirst("^(?:thanh|thi tran|lang|bai|khu)\\s+", "").trim();
        if (candidate.matches(".*\\b(?:cap|lv|lvl|level|pt|party|nhom|bang|clan)\\b.*")) {
            return null;
        }
        return candidate;
    }

    public static String trade(String text) {
        String plain=fold(text).replaceFirst("^!", "");
        String side=null;
        if(plain.matches("^(?:mua|can mua|muon mua)(?:\\s+.*)?$")) {
            side="wtb ";plain=plain.replaceFirst("^(?:can mua|muon mua|mua)\\s*", "");
        } else if(plain.matches("^(?:ban do|can ban|muon ban)(?:\\s+.*)?$")) {
            side="wts ";plain=plain.replaceFirst("^(?:ban do|can ban|muon ban)\\s*", "");
        } else if(plain.matches("^(?:wtb|wts)\\s+.*")) {
            side=plain.substring(0,4);plain=plain.substring(4);
        }
        if(side==null)return text;
        // Resolve only unambiguous item nicknames, never a whole ambiguous set.
        String[][] aliases={{"(?:tay|gang tay|gang) karmian","Karmian Gloves"},
            {"ao karmian","Karmian Tunic"},{"quan karmian","Karmian Stockings"},
            {"(?:giay|chan) karmian","Karmian Boots"},
            {"(?:cuon|giay) (?:cuong hoa|enchant) vu khi d","Enchant Weapon D-grade"},
            {"(?:cuon|giay) (?:cuong hoa|enchant) giap d","Enchant Armor D-grade"}};
        String before=plain;
        for(String[] alias:aliases)plain=plain.replaceAll("\\b"+alias[0]+"\\b",alias[1]);
        if(!plain.equals(before))return side+plain;
        // Preserve exact English names, item links, quantities and prices.
        if(side.equals("wtb "))return text.replaceFirst("(?iu)^!?\\s*(?:cần mua|can mua|muốn mua|muon mua|mua)\\s*", "wtb ");
        return text.replaceFirst("(?iu)^!?\\s*(?:bán đồ|ban do|cần bán|can ban|muốn bán|muon ban)\\s*", "wts ");
    }

    /** Explicit trade confirmations only, used for bot PMs, never human PMs. */
    public static String tradeReply(String text) {
        String q=fold(text).replaceFirst("[.!]+$", "").trim();
        if(q.equals("trade")||q.matches("nhan do che tao|lay do che tao|nhan hang che tao"))return "trade";
        if(q.matches("kiem tra don|tinh trang don|xem don che tao"))return "status";
        if(q.matches("huy don che tao|huy che tao"))return "cancel";
        if(q.matches("(?:dong y|chot|chot di|chot nha|chot nhe|ok chot|toi dong y|tui dong y|minh dong y|mua luon|ban luon|lay luon|giao dich|trade)"))return "deal";
        if(q.matches("(?:khong mua(?: nua)?|khong ban(?: nua)?|huy|huy giao dich|huy mua|thoi khong mua)"))return "cancel deal";
        if(q.matches("(?:(?:dong y|chot|ok)[, ]+)?(?:gap|hen|gap nhau|toi dang|tui dang|minh dang|toi|tui|minh) (?:o |tai )?(?:gk|gatekeeper|cong dich chuyen|nguoi gac cong)(?: (?:gludin|nhe|nha))?"))return "deal meet at gatekeeper";
        if(q.matches("(?:gap|hen|gap nhau) (?:o |tai )?(?:kho|warehouse|thu kho)"))return "deal meet at warehouse";
        return text;
    }

    public static boolean wikiQuestion(String text) {
        String q=fold(text);
        if(q.matches("^(?:!?tim|!?tuyen|!?lf|wtb|wts|mua|can mua|ban do)\\b.*"))return false;
        return q.contains("?") || q.matches(".*\\b(?:wiki|o dau|cho nao|la gi|la sao|lam sao|cach dung|huong dan|spoil|drop|loot|co empower|co recharge)\\b.*");
    }

    public static String order(String text) {
        String body=fold(text).replaceFirst("[.!]+$", "");
        if(body.matches("(?:nhuong duong|ne ra|ne chut|tranh ra|cho toi qua|cho minh qua|dung chan duong)"))return "move";
        if(body.matches("lap trai|cam trai|dong trai"))return "camp";
        if(body.matches("giai tan trai|bo trai|dung cam trai"))return "break camp";
        if(body.matches("dung gom quai|dung keo quai"))return "stop pull";
        if(body.matches("(?:gom quai|keo quai)(?: [123])?"))return "pull"+body.replaceFirst("^(?:gom quai|keo quai)", "");
        if(body.matches("hat lai|sing lai"))return "resing";
        if(body.matches("mua lai|nhay lai|dance lai"))return "dance";
        if(body.matches("buff mana|buff mp|hoi mana|hoi mp|bom mana|bom mp|recharge"))return "recharge";
        if(body.matches("dung (?:buff mana|hoi mp|bom mana|recharge)"))return "stop recharge";
        if(body.matches("buff empower|buff phep|buff sat thuong phep"))return "buff empower";
        if(body.matches("(di )?theo (toi|minh)|di theo"))return "follow";
        if(body.matches("dung lai|dung yen|doi toi|doi minh"))return "stay";
        if(body.matches("tan cong|ho tro tan cong"))return "assist";
        if(body.matches("tu danh|tu do tan cong"))return "attack freely";
        if(body.matches("roi nhom|roi doi|roi to doi"))return "bye";
        if(body.matches("vao nhom|vao doi|vao to doi|moi nhom"))return "party";
        if(body.matches("hoi mau|hoi mau cho toi|chua mau"))return "heal";
        return text;
    }
}
