package defpackage;

import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ur60 {
    public static final ur60 h;
    public final int a;
    public final int b;
    public final int c;
    public final byte[] d;
    public final int e;
    public final int f;
    public int g;

    static {
        int i = -1;
        h = new ur60(1, 2, 3, null, i, i);
        int i2 = vi50.a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
    }

    public /* synthetic */ ur60(int i, int i2, int i3, byte[] bArr, int i4, int i5) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = bArr;
        this.e = i4;
        this.f = i5;
    }

    public static int a(int i) {
        if (i == 1) {
            return 1;
        }
        if (i != 9) {
            return (i == 4 || i == 5 || i == 6 || i == 7) ? 2 : -1;
        }
        return 6;
    }

    public static int b(int i) {
        if (i == 1) {
            return 3;
        }
        if (i == 4) {
            return 10;
        }
        if (i == 13) {
            return 2;
        }
        if (i == 16) {
            return 6;
        }
        if (i != 18) {
            return (i == 6 || i == 7) ? 3 : -1;
        }
        return 7;
    }

    public static boolean e(ur60 ur60Var) {
        if (ur60Var == null) {
            return true;
        }
        int i = ur60Var.a;
        if (i != -1 && i != 1 && i != 2) {
            return false;
        }
        int i2 = ur60Var.b;
        if (i2 != -1 && i2 != 2) {
            return false;
        }
        int i3 = ur60Var.c;
        if ((i3 != -1 && i3 != 3) || ur60Var.d != null) {
            return false;
        }
        int i4 = ur60Var.f;
        if (i4 != -1 && i4 != 8) {
            return false;
        }
        int i5 = ur60Var.e;
        return i5 == -1 || i5 == 8;
    }

    public static String f(int i) {
        if (i == -1) {
            return "Unset color range";
        }
        if (i != 1) {
            return i != 2 ? fbu.f(i, "Undefined color range ") : "Limited range";
        }
        return "Full range";
    }

    public static String g(int i) {
        if (i == -1) {
            return "Unset color space";
        }
        if (i == 6) {
            return "BT2020";
        }
        if (i != 1) {
            return i != 2 ? fbu.f(i, "Undefined color space ") : "BT601";
        }
        return "BT709";
    }

    public static String h(int i) {
        if (i == -1) {
            return "Unset color transfer";
        }
        if (i == 10) {
            return "Gamma 2.2";
        }
        if (i == 1) {
            return "Linear";
        }
        if (i == 2) {
            return "sRGB";
        }
        if (i == 3) {
            return "SDR SMPTE 170M";
        }
        if (i != 6) {
            return i != 7 ? fbu.f(i, "Undefined color transfer ") : "HLG";
        }
        return "ST2084 PQ";
    }

    public final String c() {
        String strK;
        String str;
        int i;
        if (d()) {
            String strG = g(this.a);
            String strF = f(this.b);
            String strH = h(this.c);
            int i2 = vi50.a;
            Locale locale = Locale.US;
            strK = u.k(strG, "/", strF, "/", strH);
        } else {
            strK = "NA/NA/NA";
        }
        int i3 = this.e;
        if (i3 == -1 || (i = this.f) == -1) {
            str = "NA/NA";
        } else {
            str = i3 + "/" + i;
        }
        return d6e.B(strK, "/", str);
    }

    public final boolean d() {
        return (this.a == -1 || this.b == -1 || this.c == -1) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ur60.class == obj.getClass()) {
            ur60 ur60Var = (ur60) obj;
            if (this.a == ur60Var.a && this.b == ur60Var.b && this.c == ur60Var.c && Arrays.equals(this.d, ur60Var.d) && this.e == ur60Var.e && this.f == ur60Var.f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.g;
        if (i != 0) {
            return i;
        }
        int iHashCode = ((((Arrays.hashCode(this.d) + ((((((this.a + 527) * 31) + this.b) * 31) + this.c) * 31)) * 31) + this.e) * 31) + this.f;
        this.g = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        String strG = g(this.a);
        String strF = f(this.b);
        String strH = h(this.c);
        int i = this.e;
        String strH2 = i != -1 ? rr4.h(i, "bit Luma") : "NA";
        int i2 = this.f;
        String strH3 = i2 != -1 ? rr4.h(i2, "bit Chroma") : "NA";
        boolean z = this.d != null;
        StringBuilder sbW = rr4.w("ColorInfo(", strG, ", ", strF, ", ");
        hza.j(strH, ", ", ", ", sbW, z);
        return rr4.r(sbW, strH2, ", ", strH3, ")");
    }
}
