package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class uv40 {
    public static final uv40 c;
    public static final uv40 d;
    public final boolean a;
    public final Throwable b;

    static {
        if (nw40.g) {
            d = null;
            c = null;
        } else {
            d = new uv40(null, false);
            c = new uv40(null, true);
        }
    }

    public uv40(Throwable th, boolean z) {
        this.a = z;
        this.b = th;
    }
}
