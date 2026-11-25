package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class iy30 {
    public static final Pattern c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    public static final Pattern d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    public final rd50 a = new rd50();
    public final StringBuilder b = new StringBuilder();

    public static String a(rd50 rd50Var, StringBuilder sb) {
        b(rd50Var);
        if (rd50Var.n() == 0) {
            return null;
        }
        String strC = c(rd50Var, sb);
        if (!"".equals(strC)) {
            return strC;
        }
        char cT = (char) rd50Var.t();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(cT);
        return sb2.toString();
    }

    public static void b(rd50 rd50Var) {
        while (true) {
            for (boolean z = true; rd50Var.n() > 0 && z; z = false) {
                int i = rd50Var.b;
                byte[] bArr = rd50Var.a;
                byte b = bArr[i];
                char c2 = (char) b;
                if (c2 == '\t' || c2 == '\n' || c2 == '\f' || c2 == '\r' || c2 == ' ') {
                    rd50Var.k(1);
                } else {
                    int i2 = rd50Var.c;
                    if (i + 2 <= i2) {
                        int i3 = i + 1;
                        if (b == 47) {
                            int i4 = i + 2;
                            if (bArr[i3] == 42) {
                                while (true) {
                                    int i5 = i4 + 1;
                                    if (i5 >= i2) {
                                        break;
                                    }
                                    if (((char) bArr[i4]) == '*' && ((char) bArr[i5]) == '/') {
                                        i2 = i4 + 2;
                                        i4 = i2;
                                    } else {
                                        i4 = i5;
                                    }
                                }
                                rd50Var.k(i2 - rd50Var.b);
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            return;
        }
    }

    public static String c(rd50 rd50Var, StringBuilder sb) {
        char c2;
        sb.setLength(0);
        int i = rd50Var.b;
        int i2 = rd50Var.c;
        loop0: while (true) {
            boolean z = false;
            while (true) {
                if (i < i2 && !z) {
                    c2 = (char) rd50Var.a[i];
                    if ((c2 >= 'A' && c2 <= 'Z') || ((c2 >= 'a' && c2 <= 'z') || ((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                        break;
                    }
                    z = true;
                } else {
                    break loop0;
                }
            }
            sb.append(c2);
            i++;
        }
        rd50Var.k(i - rd50Var.b);
        return sb.toString();
    }
}
