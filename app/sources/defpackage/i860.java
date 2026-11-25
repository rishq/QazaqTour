package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class i860 {
    public static final i860 c;
    public static final i860 d;
    public static final i860 e;
    public static final i860 f;
    public static final i860 g;
    public static final i860 h;
    public static final i860 i;
    public final /* synthetic */ byte a;
    public final String b;

    static {
        byte b = 0;
        c = new i860("TINK", b);
        d = new i860("CRUNCHY", b);
        e = new i860("NO_PREFIX", b);
        byte b2 = 1;
        f = new i860("TINK", b2);
        g = new i860("CRUNCHY", b2);
        h = new i860("LEGACY", b2);
        i = new i860("NO_PREFIX", b2);
    }

    public /* synthetic */ i860(String str, byte b) {
        this.a = b;
        this.b = str;
    }

    public static i860 a(lop lopVar) {
        String str;
        byte b = 2;
        lopVar.N(2);
        int iZ = lopVar.z();
        int i2 = iZ >> 1;
        int iZ2 = ((lopVar.z() >> 3) & 31) | ((iZ & 1) << 5);
        if (i2 == 4 || i2 == 5 || i2 == 7 || i2 == 8) {
            str = "dvhe";
        } else if (i2 == 9) {
            str = "dvav";
        } else {
            if (i2 != 10) {
                return null;
            }
            str = "dav1";
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(i2 < 10 ? ".0" : ".");
        sb.append(i2);
        return new i860(rr4.q(sb, iZ2 < 10 ? ".0" : ".", iZ2), b);
    }

    public String toString() {
        byte b = this.a;
        String str = this.b;
        switch (b) {
            case 0:
            case 1:
                return str;
            default:
                return super.toString();
        }
    }
}
