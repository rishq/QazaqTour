package ch.qos.logback.core.pattern.util;

import defpackage.k530;
import defpackage.u;
import io.netty.util.internal.StringUtil;

/* JADX INFO: loaded from: classes.dex */
public class RegularEscapeUtil implements IEscapeUtil {
    public static String basicEscape(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt == '\\') {
                i += 2;
                cCharAt = str.charAt(i2);
                if (cCharAt == 'n') {
                    cCharAt = '\n';
                } else if (cCharAt == 'r') {
                    cCharAt = StringUtil.CARRIAGE_RETURN;
                } else if (cCharAt == 't') {
                    cCharAt = '\t';
                } else if (cCharAt == 'f') {
                    cCharAt = '\f';
                }
            } else {
                i = i2;
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    @Override // ch.qos.logback.core.pattern.util.IEscapeUtil
    public void escape(String str, StringBuffer stringBuffer, char c, int i) {
        if (str.indexOf(c) >= 0) {
            stringBuffer.append(c);
            return;
        }
        if (c == '\\') {
            stringBuffer.append(c);
            return;
        }
        if (c != '_') {
            if (c == 'n') {
                stringBuffer.append('\n');
                return;
            }
            if (c == 'r') {
                stringBuffer.append(StringUtil.CARRIAGE_RETURN);
                return;
            }
            if (c == 't') {
                stringBuffer.append('\t');
                return;
            }
            String escapeCharsForListing = formatEscapeCharsForListing(str);
            StringBuilder sb = new StringBuilder("Illegal char '");
            sb.append(c);
            sb.append(" at column ");
            sb.append(i);
            sb.append(". Only \\\\, \\_");
            k530.l(u.p(sb, escapeCharsForListing, ", \\t, \\n, \\r combinations are allowed as escape characters."));
        }
    }

    public String formatEscapeCharsForListing(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            sb.append(", \\");
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }
}
