package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ee20 implements yd20, a350 {
    public byte b;

    @Override // defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        ((y070) obj).E1(this.b);
    }

    @Override // defpackage.yd20
    public int j() {
        return this.b;
    }

    @Override // defpackage.yd20
    public int k() {
        return 0;
    }

    @Override // defpackage.wd20
    public af1 u(long j, af1 af1Var, af1 af1Var2, af1 af1Var3) {
        return j < ((long) this.b) * 1000000 ? af1Var : af1Var2;
    }

    @Override // defpackage.wd20
    public af1 o(long j, af1 af1Var, af1 af1Var2, af1 af1Var3) {
        return af1Var3;
    }
}
