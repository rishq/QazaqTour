package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ufv implements txs {
    public final long b;
    public final tgv c;
    public final long d;
    public lng e;
    public sfl f;
    public final o7l g;

    public ufv(long j, tgv tgvVar, long j2) {
        lng lngVar = lng.f;
        this.b = j;
        this.c = tgvVar;
        this.d = j2;
        this.e = lngVar;
        o7l o7lVarO = chj.O(j, new tfv(this, (byte) 2), tgvVar);
        qsq.a.getClass();
        this.g = j740.P(o7lVarO, hzg.e);
    }

    @Override // defpackage.txs
    public final void d() {
        sfl sflVar = new sfl(this.b, new tfv(this, (byte) 0), new tfv(this, (byte) 1));
        ((ugv) this.c).e(sflVar);
        this.f = sflVar;
    }

    @Override // defpackage.txs
    public final void i() {
        sfl sflVar = this.f;
        if (sflVar != null) {
            ((ugv) this.c).f(sflVar);
            this.f = null;
        }
    }

    @Override // defpackage.txs
    public final void k() {
        sfl sflVar = this.f;
        if (sflVar != null) {
            ((ugv) this.c).f(sflVar);
            this.f = null;
        }
    }
}
