package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class osx {
    public static final Pattern g = Pattern.compile("\\s*\\d+\\s*(,\\s*\\d+\\s*)?");
    public final String a;
    public String[] b;
    public String c;
    public Object[] d;
    public String e;
    public String f;

    public osx(String str) {
        this.a = str;
    }

    public final fzq a() {
        StringBuilder sbR = u.r(SyslogConstants.LOG_CLOCK, "SELECT ");
        String[] strArr = this.b;
        if (strArr == null || strArr.length == 0) {
            sbR.append("* ");
        } else {
            int length = strArr.length;
            for (int i = 0; i < length; i++) {
                String str = strArr[i];
                if (i > 0) {
                    sbR.append(", ");
                }
                sbR.append(str);
            }
            sbR.append(' ');
        }
        sbR.append("FROM ");
        sbR.append(this.a);
        String str2 = this.c;
        if (str2 != null && str2.length() != 0) {
            sbR.append(" WHERE ");
            sbR.append(str2);
        }
        String str3 = this.e;
        if (str3 != null && str3.length() != 0) {
            sbR.append(" ORDER BY ");
            sbR.append(str3);
        }
        String str4 = this.f;
        if (str4 != null && str4.length() != 0) {
            sbR.append(" LIMIT ");
            sbR.append(str4);
        }
        return new fzq(sbR.toString(), this.d, (byte) 20);
    }

    public final void b(String str) {
        str.getClass();
        boolean zMatches = g.matcher(str).matches();
        if (str.length() == 0 || zMatches) {
            this.f = str;
        } else {
            wg3.l("invalid LIMIT clauses:".concat(str));
        }
    }
}
