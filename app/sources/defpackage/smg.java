package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class smg extends w4n {
    public static final o71 V;
    public final h9y T;
    public rmg U;

    static {
        o71 o71VarJ = jq6.j();
        o71VarJ.e(vz4.f);
        o71VarJ.l(1.0f);
        o71VarJ.m(1);
        V = o71VarJ;
    }

    public smg(bvh bvhVar) {
        super(bvhVar);
        h9y h9yVar = new h9y();
        h9yVar.e = 0;
        this.T = h9yVar;
        h9yVar.i = this;
        this.U = bvhVar.i != null ? new rmg(this) : null;
    }

    @Override // defpackage.znk
    public final int B(int i) {
        k930 k930VarV = this.p.v();
        mok mokVarO = k930VarV.o();
        bvh bvhVar = (bvh) k930VarV.c;
        return mokVarO.e((w4n) bvhVar.G.e, bvhVar.n(), i);
    }

    @Override // defpackage.znk
    public final int G(int i) {
        k930 k930VarV = this.p.v();
        mok mokVarO = k930VarV.o();
        bvh bvhVar = (bvh) k930VarV.c;
        return mokVarO.c((w4n) bvhVar.G.e, bvhVar.n(), i);
    }

    @Override // defpackage.znk
    public final int M(int i) {
        k930 k930VarV = this.p.v();
        mok mokVarO = k930VarV.o();
        bvh bvhVar = (bvh) k930VarV.c;
        return mokVarO.a((w4n) bvhVar.G.e, bvhVar.n(), i);
    }

    @Override // defpackage.znk
    public final jdq S(long j) {
        n0(j);
        bvh bvhVar = this.p;
        cil cilVarA = bvhVar.A();
        Object[] objArr = cilVarA.b;
        int i = cilVarA.d;
        for (int i2 = 0; i2 < i; i2++) {
            ((bvh) objArr[i2]).H.p.h1(zuh.NotUsed);
        }
        B1(bvhVar.x.b(this, bvhVar.n(), j));
        s1();
        return this;
    }

    @Override // defpackage.znk
    public final int c(int i) {
        k930 k930VarV = this.p.v();
        mok mokVarO = k930VarV.o();
        bvh bvhVar = (bvh) k930VarV.c;
        return mokVarO.d((w4n) bvhVar.G.e, bvhVar.n(), i);
    }

    @Override // defpackage.w4n
    public final void d1() {
        if (this.U == null) {
            this.U = new rmg(this);
        }
    }

    @Override // defpackage.w4n
    public final ekj g1() {
        return this.U;
    }

    @Override // defpackage.jdq
    public final void i0(long j, float f, Function1 function1) {
        y1(j, f, function1, null);
        if (this.k) {
            return;
        }
        this.p.H.p.a1();
    }

    @Override // defpackage.w4n
    public final n7l i1() {
        return this.T;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Code duplicated, block: B:18:0x0043  */
    /* JADX WARN: Code duplicated, block: B:20:0x004e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0061  */
    /* JADX WARN: Code duplicated, block: B:33:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0073 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.w4n
    public final void o1(s4n s4nVar, long j, bvf bvfVar, int i, boolean z) {
        int i2;
        boolean z2;
        Object[] objArr;
        int i3;
        bvh bvhVar;
        long jD;
        bvh bvhVar2 = this.p;
        boolean z3 = false;
        if (s4nVar.x(bvhVar2)) {
            if (!J1(j)) {
                i2 = i;
                if (i2 == 1 && (Float.floatToRawIntBits(a1(j, h1())) & Integer.MAX_VALUE) < 2139095040) {
                    z2 = false;
                }
                if (z3) {
                    int i4 = bvfVar.d;
                    cil cilVarZ = bvhVar2.z();
                    objArr = cilVarZ.b;
                    i3 = cilVarZ.d - 1;
                    while (i3 >= 0) {
                        bvhVar = (bvh) objArr[i3];
                        if (bvhVar.J()) {
                            s4nVar.r(bvhVar, j, bvfVar, i2, z2);
                            jD = bvfVar.d();
                            if (pjf.D(jD) >= 0.0f && pjf.K(jD) && !pjf.J(jD) && !s4nVar.w(bvfVar, bvhVar)) {
                                break;
                            }
                        }
                        i3--;
                        i2 = i;
                    }
                    bvfVar.d = i4;
                }
            }
            i2 = i;
            z2 = z;
            z3 = true;
            if (z3) {
                int i5 = bvfVar.d;
                cil cilVarZ2 = bvhVar2.z();
                objArr = cilVarZ2.b;
                i3 = cilVarZ2.d - 1;
                while (i3 >= 0) {
                    bvhVar = (bvh) objArr[i3];
                    if (bvhVar.J()) {
                        s4nVar.r(bvhVar, j, bvfVar, i2, z2);
                        jD = bvfVar.d();
                        if (pjf.D(jD) >= 0.0f) {
                            continue;
                        }
                    }
                    i3--;
                    i2 = i;
                }
                bvfVar.d = i5;
            }
        }
        i2 = i;
        z2 = z;
        if (z3) {
            int i6 = bvfVar.d;
            cil cilVarZ3 = bvhVar2.z();
            objArr = cilVarZ3.b;
            i3 = cilVarZ3.d - 1;
            while (i3 >= 0) {
                bvhVar = (bvh) objArr[i3];
                if (bvhVar.J()) {
                    s4nVar.r(bvhVar, j, bvfVar, i2, z2);
                    jD = bvfVar.d();
                    if (pjf.D(jD) >= 0.0f) {
                        continue;
                    }
                }
                i3--;
                i2 = i;
            }
            bvfVar.d = i6;
        }
    }

    @Override // defpackage.ckj
    public final int v0(az azVar) {
        rmg rmgVar = this.U;
        if (rmgVar != null) {
            return rmgVar.v0(azVar);
        }
        Integer num = (Integer) this.p.H.p.s0().get(azVar);
        return num != null ? num.intValue() : Level.ALL_INT;
    }
}
