package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vfv implements aky {
    public long a = 0;
    public long b = 0;
    public mfv c = e3o.o;
    public final /* synthetic */ tfv d;
    public final /* synthetic */ tgv e;
    public final /* synthetic */ long f;

    public vfv(long j, tfv tfvVar, tgv tgvVar) {
        this.d = tfvVar;
        this.e = tgvVar;
        this.f = j;
    }

    @Override // defpackage.aky
    public final void a(long j, mfv mfvVar) {
        this.c = mfvVar;
        guh guhVar = (guh) this.d.invoke();
        tgv tgvVar = this.e;
        if (guhVar != null) {
            if (!guhVar.h()) {
                return;
            }
            mfv mfvVar2 = this.c;
            zf zfVar = ((ugv) tgvVar).f;
            if (zfVar != null) {
                zfVar.invoke(Boolean.TRUE, guhVar, new z1o(j), mfvVar2);
            }
            this.a = j;
        }
        if (vgv.a(tgvVar, this.f)) {
            this.b = 0L;
        }
    }

    @Override // defpackage.aky
    public final void d(long j) {
        guh guhVar = (guh) this.d.invoke();
        if (guhVar == null || !guhVar.h()) {
            return;
        }
        tgv tgvVar = this.e;
        if (vgv.a(tgvVar, this.f)) {
            long jI = z1o.i(this.b, j);
            this.b = jI;
            long jI2 = z1o.i(this.a, jI);
            if (((ugv) tgvVar).c(guhVar, jI2, this.a, this.c, true)) {
                this.a = jI2;
                this.b = 0L;
            }
        }
    }

    @Override // defpackage.aky
    public final void onCancel() {
        ofv ofvVar;
        long j = this.f;
        tgv tgvVar = this.e;
        if (!vgv.a(tgvVar, j) || (ofvVar = ((ugv) tgvVar).h) == null) {
            return;
        }
        ofvVar.invoke();
    }

    @Override // defpackage.aky
    public final void onStop() {
        ofv ofvVar;
        long j = this.f;
        tgv tgvVar = this.e;
        if (!vgv.a(tgvVar, j) || (ofvVar = ((ugv) tgvVar).h) == null) {
            return;
        }
        ofvVar.invoke();
    }

    @Override // defpackage.aky
    public final void b() {
    }

    @Override // defpackage.aky
    public final void c() {
    }
}
