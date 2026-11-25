package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j5 {
    public static final j5 c;
    public static final j5 d;
    public final boolean a;
    public final Throwable b;

    static {
        if (q5.e) {
            d = null;
            c = null;
        } else {
            d = new j5(null, false);
            c = new j5(null, true);
        }
    }

    public j5(Throwable th, boolean z) {
        this.a = z;
        this.b = th;
    }
}
