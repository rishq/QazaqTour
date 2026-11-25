package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class sn6 implements rwv {
    public final un6 a;
    public final un6 b;
    public final un6 c;
    public final un6 d;

    public sn6(un6 un6Var, un6 un6Var2, un6 un6Var3, un6 un6Var4) {
        this.a = un6Var;
        this.b = un6Var2;
        this.c = un6Var3;
        this.d = un6Var4;
    }

    @Override // defpackage.rwv
    public final p45 a(long j, huh huhVar, j39 j39Var) {
        float fA = this.a.a(j, j39Var);
        float fA2 = this.b.a(j, j39Var);
        float fA3 = this.c.a(j, j39Var);
        float fA4 = this.d.a(j, j39Var);
        float fD = bhw.d(j);
        float f = fA + fA4;
        if (f > fD) {
            float f2 = fD / f;
            fA *= f2;
            fA4 *= f2;
        }
        float f3 = fA2 + fA3;
        if (f3 > fD) {
            float f4 = fD / f3;
            fA2 *= f4;
            fA3 *= f4;
        }
        if (fA < 0.0f || fA2 < 0.0f || fA3 < 0.0f || fA4 < 0.0f) {
            StringBuilder sbU = rr4.u("Corner size in Px can't be negative(topStart = ", fA, ", topEnd = ", fA2, ", bottomEnd = ");
            sbU.append(fA3);
            sbU.append(", bottomStart = ");
            sbU.append(fA4);
            sbU.append(")!");
            jmg.a(sbU.toString());
        }
        return c(j, fA, fA2, fA3, fA4, huhVar);
    }

    public sn6 b(un6 un6Var, un6 un6Var2, un6 un6Var3, un6 un6Var4) {
        return new w0(un6Var, un6Var2, un6Var3, un6Var4);
    }

    public p45 c(long j, float f, float f2, float f3, float f4, huh huhVar) {
        if (f + f2 + f3 + f4 == 0.0f) {
            return new jeo(cn1.e(0L, j));
        }
        zis zisVarE = cn1.e(0L, j);
        return new keo(new jwt(zisVarE.a, zisVarE.b, zisVarE.c, zisVarE.d, (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L), (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), (((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L)));
    }
}
