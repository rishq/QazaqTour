package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class p2 {
    public static final p2 c;
    public static final p2 d;
    public final boolean a;
    public final Throwable b;

    static {
        if (h3.e) {
            d = null;
            c = null;
        } else {
            d = new p2(null, false);
            c = new p2(null, true);
        }
    }

    public p2(Throwable th, boolean z) {
        this.a = z;
        this.b = th;
    }
}
