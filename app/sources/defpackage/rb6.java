package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rb6 extends n7l implements fm5, sok {
    public lbo p;
    public final uzu q;
    public boolean r;
    public rl3 s;
    public final kzu t;
    public boolean v;
    public boolean x;
    public final il3 u = new il3((byte) 0);
    public long w = -1;

    public rb6(lbo lboVar, uzu uzuVar, boolean z, rl3 rl3Var, kzu kzuVar) {
        this.p = lboVar;
        this.q = uzuVar;
        this.r = z;
        this.s = rl3Var;
        this.t = kzuVar;
    }

    public static boolean e1(rb6 rb6Var, zis zisVar, long j, long j2, int i) {
        if ((i & 1) != 0) {
            j = rb6Var.d1();
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = 0;
        }
        long jG1 = rb6Var.g1(zisVar, j3, j2);
        return Math.abs(Float.intBitsToFloat((int) (jG1 >> 32))) <= 0.5f && Math.abs(Float.intBitsToFloat((int) (jG1 & 4294967295L))) <= 0.5f;
    }

    @Override // defpackage.n7l
    public final boolean R0() {
        return false;
    }

    @Override // defpackage.sok
    public final void a(long j) {
        int iG;
        long j2;
        long jD1 = d1();
        this.w = j;
        int i = ob6.a[this.p.ordinal()];
        if (i == 1) {
            iG = Intrinsics.g((int) (j & 4294967295L), (int) (jD1 & 4294967295L));
        } else {
            if (i != 2) {
                k530.a();
                return;
            }
            iG = Intrinsics.g((int) (j >> 32), (int) (jD1 >> 32));
        }
        if (iG >= 0) {
            return;
        }
        if (this.r) {
            j2 = 0;
        } else {
            j2 = this.p == lbo.Vertical ? ((long) (((int) (jD1 & 4294967295L)) - ((int) (j & 4294967295L)))) & 4294967295L : ((long) (((int) (jD1 >> 32)) - ((int) (j >> 32)))) << 32;
        }
        long j3 = j2;
        zis zisVar = (zis) this.t.invoke();
        if (zisVar == null || this.x || this.v || !e1(this, zisVar, jD1, 0L, 2) || e1(this, zisVar, 0L, j3, 1)) {
            return;
        }
        this.v = true;
        f1(j3);
    }

    public final float c1(rl3 rl3Var, long j) {
        char c;
        float f;
        long j2;
        zis zisVar;
        int iCompare;
        long j3 = this.w;
        cil cilVar = this.u.a;
        int i = cilVar.d - 1;
        Object[] objArr = cilVar.b;
        if (i < objArr.length) {
            zisVar = null;
            while (true) {
                if (i < 0) {
                    c = ' ';
                    f = 0.0f;
                    j2 = 4294967295L;
                    break;
                }
                zis zisVar2 = (zis) ((nb6) objArr[i]).a.invoke();
                if (zisVar2 != null) {
                    long jD = zisVar2.d();
                    long jK0 = bb20.K0(d1());
                    f = 0.0f;
                    int i2 = ob6.a[this.p.ordinal()];
                    if (i2 == 1) {
                        c = ' ';
                        j2 = 4294967295L;
                        iCompare = Float.compare(Float.intBitsToFloat((int) (jD & 4294967295L)), Float.intBitsToFloat((int) (jK0 & 4294967295L)));
                    } else {
                        if (i2 != 2) {
                            k530.a();
                            return 0.0f;
                        }
                        c = ' ';
                        j2 = 4294967295L;
                        iCompare = Float.compare(Float.intBitsToFloat((int) (jD >> 32)), Float.intBitsToFloat((int) (jK0 >> 32)));
                    }
                    if (iCompare > 0) {
                        if (zisVar != null) {
                            break;
                        }
                        zisVar = zisVar2;
                        break;
                    }
                    zisVar = zisVar2;
                }
                i--;
            }
        } else {
            c = ' ';
            f = 0.0f;
            j2 = 4294967295L;
            zisVar = null;
        }
        if (zisVar == null) {
            zis zisVar3 = this.v ? (zis) this.t.invoke() : null;
            if (zisVar3 == null) {
                return f;
            }
            zisVar = zisVar3;
        }
        long jK1 = bb20.K0(j3);
        int i3 = ob6.a[this.p.ordinal()];
        if (i3 == 1) {
            float f2 = zisVar.b;
            return rl3Var.a(f2 - ((int) (j & j2)), zisVar.d - f2, Float.intBitsToFloat((int) (jK1 & j2)));
        }
        if (i3 == 2) {
            float f3 = zisVar.a;
            return rl3Var.a(f3 - ((int) (j >> c)), zisVar.c - f3, Float.intBitsToFloat((int) (jK1 >> c)));
        }
        k530.a();
        return f;
    }

    public final long d1() {
        long j = this.w;
        if (uug.a(j, -1L)) {
            return 0L;
        }
        return j;
    }

    public final void f1(long j) {
        rl3 rl3VarH1 = h1();
        if (this.x) {
            jmg.c("launchAnimation called when previous animation was running");
        }
        h1().getClass();
        rl3.a.getClass();
        ln1.f0(Q0(), null, yo6.UNDISPATCHED, new qb6(this, new ge10(ql3.b), rl3VarH1, j, (Continuation) null), 1);
    }

    public final long g1(zis zisVar, long j, long j2) {
        long jK0 = bb20.K0(j);
        int i = ob6.a[this.p.ordinal()];
        if (i == 1) {
            rl3 rl3VarH1 = h1();
            float f = zisVar.b;
            return (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(rl3VarH1.a(f - ((int) (j2 & 4294967295L)), zisVar.d - f, Float.intBitsToFloat((int) (jK0 & 4294967295L))))) & 4294967295L);
        }
        if (i != 2) {
            k530.a();
            return 0L;
        }
        rl3 rl3VarH2 = h1();
        float f2 = zisVar.a;
        return (((long) Float.floatToRawIntBits(rl3VarH2.a(f2 - ((int) (j2 >> 32)), zisVar.c - f2, Float.intBitsToFloat((int) (jK0 >> 32))))) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
    }

    public final rl3 h1() {
        rl3 rl3Var = this.s;
        return rl3Var == null ? (rl3) yg8.u(this, tl3.a()) : rl3Var;
    }
}
