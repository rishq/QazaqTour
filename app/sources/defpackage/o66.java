package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class o66 {
    public final h05 a;
    public final h05 b;
    public final h05 c;
    public final float[] d;

    /* JADX WARN: Illegal instructions before constructor call */
    public o66(h05 h05Var, h05 h05Var2, int i) {
        h05 h05VarC = p45.E(h05Var.b, 12884901888L) ? o41.c(h05Var) : h05Var;
        h05 h05VarC2 = p45.E(h05Var2.b, 12884901888L) ? o41.c(h05Var2) : h05Var2;
        float[] fArrA = oo3.g;
        float[] fArr = null;
        if (i == 3) {
            boolean zE = p45.E(h05Var.b, 12884901888L);
            boolean zE2 = p45.E(h05Var2.b, 12884901888L);
            if ((!zE || !zE2) && (zE || zE2)) {
                o230 o230Var = ((aut) (zE ? h05Var : h05Var2)).d;
                float[] fArrA2 = zE ? o230Var.a() : fArrA;
                fArrA = zE2 ? o230Var.a() : fArrA;
                fArr = new float[]{fArrA2[0] / fArrA[0], fArrA2[1] / fArrA[1], fArrA2[2] / fArrA[2]};
            }
        }
        this(h05Var2, h05VarC, h05VarC2, fArr);
    }

    public long a(long j) {
        float fH = vz4.h(j);
        float fG = vz4.g(j);
        float fE = vz4.e(j);
        float fD = vz4.d(j);
        h05 h05Var = this.b;
        long jD = h05Var.d(fH, fG, fE);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jD >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jD & 4294967295L));
        float fE2 = h05Var.e(fH, fG, fE);
        float[] fArr = this.d;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fE2 *= fArr[2];
        }
        float f = fIntBitsToFloat;
        float f2 = fIntBitsToFloat2;
        return this.c.f(f, f2, fE2, fD, this.a);
    }

    public o66(h05 h05Var, h05 h05Var2, h05 h05Var3, float[] fArr) {
        this.a = h05Var;
        this.b = h05Var2;
        this.c = h05Var3;
        this.d = fArr;
    }
}
