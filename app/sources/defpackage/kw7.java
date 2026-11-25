package defpackage;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kw7 {
    public String a;
    public short b;
    public int c;
    public float d;

    public static String a(int i) {
        String str = "00000000" + Integer.toHexString(i);
        return "#".concat(str.substring(str.length() - 8));
    }

    public final kw7 b() {
        kw7 kw7Var = new kw7();
        kw7Var.c = Level.ALL_INT;
        kw7Var.d = Float.NaN;
        kw7Var.a = this.a;
        kw7Var.b = this.b;
        kw7Var.c = this.c;
        kw7Var.d = this.d;
        return kw7Var;
    }

    public final String c() {
        return this.a;
    }

    public final String toString() {
        String strO = u.o(new StringBuilder(), this.a, CoreConstants.COLON_CHAR);
        switch (this.b) {
            case 900:
                return strO + this.c;
            case 901:
                return strO + this.d;
            case 902:
                return strO.concat(a(this.c));
            case 903:
                return strO.concat("null");
            default:
                return strO.concat("????");
        }
    }
}
