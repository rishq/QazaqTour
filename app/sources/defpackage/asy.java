package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class asy {
    public final int a;
    public final gx2 b;
    public final o1 c;
    public asy d;
    public long e;
    public long f;
    public long g = Long.MIN_VALUE;
    public final /* synthetic */ xzi h;

    public asy(xzi xziVar, int i, gx2 gx2Var, o1 o1Var) {
        this.h = xziVar;
        this.a = i;
        this.b = gx2Var;
        this.c = o1Var;
    }

    public final void a(long j, long j2, long j3, long j4, float[] fArr) {
        zws zwsVar;
        zws zwsVar2;
        long j5 = this.h.d;
        gx2 gx2Var = this.b;
        w4n w4nVarW0 = ln1.w0(gx2Var, 2);
        bvh bvhVarY0 = ln1.y0(gx2Var);
        boolean zJ = bvhVarY0.J();
        xs2 xs2Var = bvhVarY0.G;
        if (zJ) {
            if (((w4n) xs2Var.e) != w4nVarW0) {
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (j >> 32)) << 32);
                long j6 = w4nVarW0.d;
                w4n w4nVar = (w4n) xs2Var.e;
                w4nVar.getClass();
                long jP = szr.P(w4nVar.y(w4nVarW0, jFloatToRawIntBits));
                zwsVar = new zws(jP, (4294967295L & ((long) (((int) (jP & 4294967295L)) + ((int) (j6 & 4294967295L))))) | (((long) (((int) (jP >> 32)) + ((int) (j6 >> 32)))) << 32), j3, j4, j5, fArr, gx2Var);
            } else {
                zwsVar = new zws(j, j2, j3, j4, j5, fArr, gx2Var);
            }
            zwsVar2 = zwsVar;
        } else {
            zwsVar2 = null;
        }
        if (zwsVar2 == null) {
            return;
        }
        this.c.invoke(zwsVar2);
    }

    public final void b() {
        xzi xziVar = this.h;
        jgl jglVar = (jgl) xziVar.e;
        int i = this.a;
        asy asyVar = (asy) jglVar.g(i);
        if (asyVar != null) {
            if (asyVar == this) {
                asy asyVar2 = this.d;
                this.d = null;
                if (asyVar2 == null) {
                    bvh bvhVarY0 = ln1.y0(this.b.b);
                    if (bvhVarY0.h) {
                        ((a41) evh.a(bvhVarY0)).getRectManager().b.t(bvhVarY0.c, false);
                        return;
                    }
                    return;
                }
                int iD = jglVar.d(i);
                Object[] objArr = jglVar.c;
                Object obj = objArr[iD];
                jglVar.b[iD] = i;
                objArr[iD] = asyVar2;
                return;
            }
            int iD2 = jglVar.d(i);
            Object[] objArr2 = jglVar.c;
            Object obj2 = objArr2[iD2];
            jglVar.b[iD2] = i;
            objArr2[iD2] = asyVar;
            while (true) {
                asy asyVar3 = asyVar.d;
                if (asyVar3 == null) {
                    break;
                }
                if (asyVar3 == this) {
                    asyVar.d = this.d;
                    this.d = null;
                    return;
                }
                asyVar = asyVar3;
            }
        }
        asy asyVar4 = (asy) xziVar.f;
        if (asyVar4 == this) {
            xziVar.f = asyVar4.d;
            this.d = null;
            return;
        }
        asy asyVar5 = asyVar4 != null ? asyVar4.d : null;
        while (true) {
            asy asyVar6 = asyVar4;
            asyVar4 = asyVar5;
            if (asyVar4 == null) {
                return;
            }
            if (asyVar4 == this) {
                if (asyVar6 != null) {
                    asyVar6.d = asyVar4.d;
                }
                this.d = null;
                return;
            }
            asyVar5 = asyVar4.d;
        }
    }
}
