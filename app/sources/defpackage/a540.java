package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class a540 extends d540 {
    public final boolean i;

    public a540(k440 k440Var, z140 z140Var, int i) {
        super(k440Var, "lX7Ros7P0iIUcvtNHUv4w251LjEysSeKk+GMaeRlDGSoAtFhlMV2cZDKW9all6MA", "Nja0+UFQndq3CGvmIApKkpLrE9ayFb3u5RBufCtuuPA=", z140Var, i, 61);
        this.i = k440Var.o.a;
    }

    @Override // defpackage.d540
    public final void a() {
        long jLongValue = ((Long) this.f.invoke(null, this.b.a, Boolean.valueOf(this.i))).longValue();
        synchronized (this.e) {
            z140 z140Var = this.e;
            z140Var.d();
            m240.I((m240) z140Var.c, jLongValue);
        }
    }
}
