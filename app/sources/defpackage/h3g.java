package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class h3g extends d3g {
    public boolean e;

    public h3g(i3g i3gVar) {
        super(i3gVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.c) {
            return;
        }
        if (!this.e) {
            a();
        }
        this.c = true;
    }

    @Override // defpackage.d3g, defpackage.tsw
    public final long read(fm3 fm3Var, long j) {
        fm3Var.getClass();
        if (j < 0) {
            wg3.l(d6e.i(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.c) {
            k530.f("closed");
            return 0L;
        }
        if (this.e) {
            return -1L;
        }
        long j2 = super.read(fm3Var, j);
        if (j2 != -1) {
            return j2;
        }
        this.e = true;
        a();
        return -1L;
    }
}
