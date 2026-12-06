package com.contoh.namai;

import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

/** Parser kode warna: &c, &l, &r, &#RRGGBB. "&_" = nama kosong. */
public final class WarnaTeks {
    private static final Style BASE = Style.EMPTY.withItalic(false).withColor(Formatting.WHITE);

    private WarnaTeks() {}

    public static boolean isKosong(String in) {
        return in != null && in.trim().equals("&_");
    }

    public static Text parse(String in) {
        if (isKosong(in)) return Text.literal(" ");

        MutableText out = Text.empty();
        StringBuilder buf = new StringBuilder();
        Style st = BASE;

        for (int i = 0; i < in.length(); i++) {
            char c = in.charAt(i);
            if (c == '&' && i + 1 < in.length()) {
                if (in.charAt(i + 1) == '#' && i + 8 <= in.length()) {
                    try {
                        int rgb = Integer.parseInt(in.substring(i + 2, i + 8), 16);
                        flush(out, buf, st);
                        st = st.withColor(rgb);
                        i += 7;
                        continue;
                    } catch (NumberFormatException ignored) {
                    }
                }
                Formatting f = Formatting.byCode(in.charAt(i + 1));
                if (f != null) {
                    flush(out, buf, st);
                    if (f == Formatting.RESET) st = BASE;
                    else if (f.isColor()) st = st.withColor(f);
                    else st = st.withFormatting(f);
                    i++;
                    continue;
                }
            }
            buf.append(c);
        }
        flush(out, buf, st);
        return out;
    }

    private static void flush(MutableText out, StringBuilder b, Style s) {
        if (b.length() > 0) {
            out.append(Text.literal(b.toString()).setStyle(s));
            b.setLength(0);
        }
    }
}
