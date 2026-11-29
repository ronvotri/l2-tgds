package org.l2jmobius.gameserver.custom;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.logging.Logger;
import org.l2jmobius.gameserver.managers.PhantomManager;
import org.l2jmobius.gameserver.model.actor.Creature;
import org.l2jmobius.gameserver.model.actor.Player;
import org.l2jmobius.gameserver.network.GameClient;
import org.l2jmobius.gameserver.network.enums.ChatType;

/** Final bot-chat formatting per recipient; player chat and packet state are never rewritten. */
public final class BotChatVietnamese {
    private static final Map<String, String> EXACT = new HashMap<>();
    private static final List<String[]> TEMPLATES = new ArrayList<>();
    private static final List<Pattern> PATTERNS = new ArrayList<>();
    static {
        try {
            for (String line : Files.readAllLines(Paths.get("data/lang/vi/bot-chat.tsv"), StandardCharsets.UTF_8)) {
                String[] fields = line.split("\t", -1);
                if (fields.length != 2) continue;
                String source = new String(Base64.getDecoder().decode(fields[0]), StandardCharsets.UTF_8);
                String translated = new String(Base64.getDecoder().decode(fields[1]), StandardCharsets.UTF_8);
                if (source.contains("{arg}")) {
                    PATTERNS.add(Pattern.compile("^" + Pattern.quote(source).replace("{arg}", "\\E(.+?)\\Q") + "$"));
                    TEMPLATES.add(translated.split("\\{arg\\}", -1));
                } else EXACT.put(source, translated);
            }
        } catch (Exception error) {
            Logger.getLogger(BotChatVietnamese.class.getName()).warning("BotChatVietnamese: " + error.getMessage());
        }
    }

    public static String text(String text, Creature sender, String name, GameClient client) { return text(text,sender,name,client,null); }

    public static String text(String text, Creature sender, String name, GameClient client, ChatType channel) {
        if (text == null || name == null) return text;
        if (sender instanceof Player && !PhantomManager.getInstance().isPhantom((Player) sender)) return text;
        if (sender == null && (name.startsWith("->") || name.isEmpty())) return text;
        String translated = EXACT.getOrDefault(text, text);
        if (translated.equals(text)) {
            for (int index = 0; index < PATTERNS.size(); index++) {
                Matcher matcher = PATTERNS.get(index).matcher(text);
                String[] parts = TEMPLATES.get(index);
                if (!matcher.matches() || parts.length != matcher.groupCount() + 1) continue;
                StringBuilder out = new StringBuilder(parts[0]);
                for (int group = 1; group <= matcher.groupCount(); group++) out.append(matcher.group(group)).append(parts[group]);
                translated = out.toString();
                break;
            }
        }
        Player recipient = client == null ? null : client.getPlayer();
        boolean direct = channel == ChatType.WHISPER || channel == ChatType.FRIEND;
        String chosen = !direct || recipient == null ? "" : recipient.getVariables().getString("VI_CHAT_ADDRESS", "");
        return prose(translated, chosen);
    }

    public static String prose(String text, String chosen) {
        String address = chosen.equals("ong") || chosen.equals("ông") ? "ông" : chosen.equals("ba") || chosen.equals("bà") ? "bà" : "bạn";
        Matcher protectedParts = Pattern.compile("(\\[\\[.*?\\]\\]|https?://\\S+)").matcher(text);
        StringBuilder out = new StringBuilder(); int cursor = 0;
        while (protectedParts.find()) {
            out.append(words(text.substring(cursor, protectedParts.start()), address)).append(protectedParts.group());
            cursor = protectedParts.end();
        }
        return out.append(words(text.substring(cursor), address)).toString();
    }
    private static String words(String text, String address) {
        return text.replaceAll("(?iuU)\\b(mình|tôi)\\b", "tui")
            .replaceAll("(?iuU)\\b(?:ông\\s*(?:/|hoặc|hay)\\s*bà|ong\\s*/\\s*ba)\\b", Matcher.quoteReplacement(address))
            .replaceAll("(?iuU)\\bbạn\\b", Matcher.quoteReplacement(address));
    }
}
