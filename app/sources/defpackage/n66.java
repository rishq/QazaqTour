package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n66 extends o66 {
    public final aut e;
    public final aut f;
    public final float[] g;

    public n66(aut autVar, aut autVar2) {
        float[] fArrM;
        super(autVar2, autVar, autVar2, null);
        this.e = autVar;
        this.f = autVar2;
        float[] fArr = wp.c.b;
        o230 o230Var = autVar.d;
        float[] fArr2 = autVar.i;
        o230 o230Var2 = autVar2.d;
        float[] fArr3 = autVar2.j;
        if (o41.k(o230Var, o230Var2)) {
            fArrM = o41.M(fArr3, fArr2);
        } else {
            float[] fArrA = o230Var.a();
            float[] fArrA2 = o230Var2.a();
            o230 o230Var3 = oo3.d;
            fArrM = o41.M(o41.k(o230Var2, o230Var3) ? fArr3 : o41.J(o41.M(o41.i(fArr, fArrA2, new float[]{0.964212f, 1.0f, 0.825188f}), autVar2.i)), o41.k(o230Var, o230Var3) ? fArr2 : o41.M(o41.i(fArr, fArrA, new float[]{0.964212f, 1.0f, 0.825188f}), fArr2));
        }
        this.g = fArrM;
    }

    @Override // defpackage.o66
    public final long a(long j) {
        float fH = vz4.h(j);
        float fG = vz4.g(j);
        float fE = vz4.e(j);
        float fD = vz4.d(j);
        wtt wttVar = this.e.p;
        float fC = (float) wttVar.c(fH);
        float fC2 = (float) wttVar.c(fG);
        float fC3 = (float) wttVar.c(fE);
        float[] fArr = this.g;
        float f = (fArr[6] * fC3) + (fArr[3] * fC2) + (fArr[0] * fC);
        float f2 = (fArr[7] * fC3) + (fArr[4] * fC2) + (fArr[1] * fC);
        float f3 = (fArr[8] * fC3) + (fArr[5] * fC2) + (fArr[2] * fC);
        aut autVar = this.f;
        wtt wttVar2 = autVar.m;
        return uq50.a((float) wttVar2.c(f), (float) wttVar2.c(f2), (float) wttVar2.c(f3), fD, autVar);
    }
}
