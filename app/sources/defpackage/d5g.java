package defpackage;

import ch.qos.logback.core.CoreConstants;
import org.jsoup.helper.ValidationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class d5g {
    public final /* synthetic */ byte a;
    public final String b;
    public int c;

    public d5g(String str) {
        this.a = (byte) 1;
        this.c = 0;
        tb20.K(str);
        this.b = str;
    }

    public static String o(String str) {
        StringBuilder sbB = hdx.b();
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        int i = 0;
        char c = 0;
        while (i < length) {
            char c2 = charArray[i];
            if (c2 != '\\') {
                sbB.append(c2);
            } else if (c == '\\') {
                sbB.append(c2);
            }
            i++;
            c = c2;
        }
        return hdx.g(sbB);
    }

    public String a() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0071 A[LOOP:0: B:3:0x0009->B:45:0x0071, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x0055 A[EDGE_INSN: B:47:0x0055->B:38:0x0055 BREAK  A[LOOP:0: B:3:0x0009->B:45:0x0071], SYNTHETIC] */
    public String b(char c, char c2) {
        int i = -1;
        int i2 = -1;
        char c3 = 0;
        boolean z = false;
        boolean z2 = false;
        int i3 = 0;
        boolean z3 = false;
        while (!i()) {
            char cE = e();
            if (c3 != '\\') {
                if (cE == '\'' && cE != c && !z) {
                    z2 = !z2;
                } else if (cE == '\"' && cE != c && !z2) {
                    z = !z;
                }
                if (!z2 && !z && !z3) {
                    if (cE == c) {
                        i3++;
                        if (i == -1) {
                            i = this.c;
                        }
                    } else if (cE == c2) {
                        i3--;
                    }
                }
                if (i3 <= 0) {
                    break;
                }
                c3 = cE;
            } else if (cE == 'Q') {
                z3 = true;
            } else if (cE == 'E') {
                z3 = false;
            }
            if (i3 > 0 && c3 != 0) {
                i2 = this.c;
            }
            if (i3 <= 0) {
                break;
                break;
            }
            c3 = cE;
        }
        String strSubstring = i2 >= 0 ? this.b.substring(i, i2) : "";
        if (i3 <= 0) {
            return strSubstring;
        }
        throw new ValidationException(d6e.B("Did not find balanced marker at '", strSubstring, "'"));
    }

    public String c() {
        String strN;
        int i = this.c;
        String str = this.b;
        int iIndexOf = str.indexOf(")", i);
        if (iIndexOf != -1) {
            strN = str.substring(this.c, iIndexOf);
            this.c = strN.length() + this.c;
        } else {
            strN = n();
        }
        j(")");
        return strN;
    }

    public int d() {
        return this.c;
    }

    public char e() {
        int i = this.c;
        this.c = i + 1;
        return this.b.charAt(i);
    }

    public void f(String str) {
        if (!k(str)) {
            k530.f("Queue did not match expected sequence");
            return;
        }
        int length = str.length();
        int length2 = this.b.length();
        int i = this.c;
        if (length <= length2 - i) {
            this.c = i + length;
        } else {
            k530.f("Queue not long enough to consume sequence");
        }
    }

    public String g() {
        String str;
        int i = this.c;
        loop0: while (true) {
            boolean zI = i();
            str = this.b;
            if (zI) {
                break;
            }
            if (!m()) {
                char[] cArr = {CoreConstants.DASH_CHAR, '_'};
                if (!i()) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= 2) {
                            break loop0;
                        }
                        if (str.charAt(this.c) == cArr[i2]) {
                            break;
                        }
                        i2++;
                    }
                } else {
                    break;
                }
            }
            this.c++;
        }
        return str.substring(i, this.c);
    }

    public boolean h() {
        boolean z = false;
        while (!i() && hdx.e(this.b.charAt(this.c))) {
            this.c++;
            z = true;
        }
        return z;
    }

    public boolean i() {
        return this.b.length() - this.c == 0;
    }

    public boolean j(String str) {
        if (!k(str)) {
            return false;
        }
        this.c = str.length() + this.c;
        return true;
    }

    public boolean k(String str) {
        return this.b.regionMatches(true, this.c, str, 0, str.length());
    }

    public boolean l(String... strArr) {
        for (String str : strArr) {
            if (k(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean m() {
        return !i() && Character.isLetterOrDigit(this.b.charAt(this.c));
    }

    public String n() {
        int i = this.c;
        String str = this.b;
        String strSubstring = str.substring(i);
        this.c = str.length();
        return strSubstring;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return this.b.substring(this.c);
            default:
                return super.toString();
        }
    }

    public d5g(int i, String str) {
        this.a = (byte) 0;
        this.c = i;
        this.b = str;
    }
}
