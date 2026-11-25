package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class u440 extends d540 {
    public final long i;

    public u440(k440 k440Var, z140 z140Var, long j, int i) {
        super(k440Var, "ZFQ8Usl03GVbm6FFMmeSH7p/f/dDlZfuQw0gtftw4j1XaHWjVibn46gmN/WjoCN2", "nES3L8mGkoWrH5JqEq3hlXv3CaWWC5TytOWxYGABsdE=", z140Var, i, 25);
        this.i = j;
    }

    @Override // defpackage.d540
    public final void a() {
        long jLongValue = ((Long) this.f.invoke(null, null)).longValue();
        synchronized (this.e) {
            try {
                z140 z140Var = this.e;
                z140Var.d();
                m240.J0((m240) z140Var.c, jLongValue);
                long j = this.i;
                if (j != 0) {
                    z140 z140Var2 = this.e;
                    z140Var2.d();
                    m240.X((m240) z140Var2.c, jLongValue - j);
                    z140 z140Var3 = this.e;
                    long j2 = this.i;
                    z140Var3.d();
                    m240.Y((m240) z140Var3.c, j2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
