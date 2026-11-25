package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ws3 extends zud {
    public final /* synthetic */ ys3 c;
    public final /* synthetic */ xs3 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ws3(ys3 ys3Var, xs3 xs3Var, ygw ygwVar) {
        super(ygwVar);
        this.c = ys3Var;
        this.d = xs3Var;
    }

    @Override // defpackage.zud, defpackage.ygw, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ys3 ys3Var = this.c;
        xs3 xs3Var = this.d;
        synchronized (ys3Var) {
            if (xs3Var.b) {
                return;
            }
            xs3Var.b = true;
            super.close();
            ((oh9) this.d.c).c();
        }
    }
}
