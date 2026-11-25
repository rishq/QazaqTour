package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class o460 {
    public static final o460 c;
    public static final o460 d;
    public final boolean a;
    public final Throwable b;

    static {
        if (x460.e) {
            d = null;
            c = null;
        } else {
            d = new o460(null, false);
            c = new o460(null, true);
        }
    }

    public o460(Throwable th, boolean z) {
        this.a = z;
        this.b = th;
    }
}
