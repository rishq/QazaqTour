package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t130 {
    public static final Pattern c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    public static final Pattern d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    public final lop a = new lop();
    public final StringBuilder b = new StringBuilder();

    public static String a(lop lopVar, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int i = lopVar.b;
        int i2 = lopVar.c;
        while (i < i2 && !z) {
            char c2 = (char) lopVar.a[i];
            if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                z = true;
            } else {
                i++;
                sb.append(c2);
            }
        }
        lopVar.N(i - lopVar.b);
        return sb.toString();
    }

    public static String b(lop lopVar, StringBuilder sb) {
        c(lopVar);
        if (lopVar.a() == 0) {
            return null;
        }
        String strA = a(lopVar, sb);
        if (!strA.isEmpty()) {
            return strA;
        }
        return "" + ((char) lopVar.z());
    }

    public static void c(lop lopVar) {
        while (true) {
            for (boolean z = true; lopVar.a() > 0 && z; z = false) {
                int i = lopVar.b;
                byte[] bArr = lopVar.a;
                byte b = bArr[i];
                char c2 = (char) b;
                if (c2 == '\t' || c2 == '\n' || c2 == '\f' || c2 == '\r' || c2 == ' ') {
                    lopVar.N(1);
                } else {
                    int i2 = lopVar.c;
                    int i3 = i + 2;
                    if (i3 <= i2) {
                        int i4 = i + 1;
                        if (b == 47 && bArr[i4] == 42) {
                            while (true) {
                                int i5 = i3 + 1;
                                if (i5 >= i2) {
                                    break;
                                }
                                if (((char) bArr[i3]) == '*' && ((char) bArr[i5]) == '/') {
                                    i3 += 2;
                                    i2 = i3;
                                } else {
                                    i3 = i5;
                                }
                            }
                            lopVar.N(i2 - lopVar.b);
                        }
                    }
                }
            }
            return;
        }
    }
}
