package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jox {
    public static final jox c;
    public boolean a;
    public long b;

    static {
        jox joxVar = new jox();
        joxVar.b = -9223372036854775807L;
        joxVar.a = false;
        c = joxVar;
    }

    public long a() {
        if (this.a) {
            return Long.MAX_VALUE;
        }
        return Math.max(0L, this.b - System.nanoTime());
    }
}
