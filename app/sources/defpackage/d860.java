package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class d860 implements kyw {
    public static final d860 d;
    public static final d860 e;
    public static final d860 f;
    public static final d860 g;
    public static final d860 h;
    public static final d860 i;
    public final /* synthetic */ byte b;
    public final String c;

    static {
        byte b = 0;
        d = new d860("TINK", b);
        e = new d860("CRUNCHY", b);
        f = new d860("NO_PREFIX", b);
        byte b2 = 1;
        g = new d860("TINK", b2);
        h = new d860("CRUNCHY", b2);
        i = new d860("NO_PREFIX", b2);
    }

    public /* synthetic */ d860(String str, byte b) {
        this.b = b;
        this.c = str;
    }

    @Override // defpackage.kyw
    public Iterator a(zxm zxmVar, CharSequence charSequence) {
        return new jyw(this, zxmVar, charSequence, (byte) 1);
    }

    public String toString() {
        byte b = this.b;
        String str = this.c;
        switch (b) {
            case 0:
            case 1:
                return str;
            default:
                return super.toString();
        }
    }
}
