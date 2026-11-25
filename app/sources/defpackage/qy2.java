package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qy2 extends n7l implements xr9, ozn, zhv {
    public long p;
    public yl3 q;
    public float r;
    public rwv s;
    public long t;
    public huh u;
    public p45 v;
    public rwv w;
    public p45 x;

    @Override // defpackage.ozn
    public final void M() {
        this.t = 9205357640488583168L;
        this.u = null;
        this.v = null;
        this.w = null;
        hzg.y(this);
    }

    @Override // defpackage.n7l
    public final boolean R0() {
        return false;
    }

    @Override // defpackage.zhv
    public final void T(miv mivVar) {
        jiv.m(mivVar, this.s);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0158  */
    /* JADX WARN: Code duplicated, block: B:42:0x015f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0189  */
    /* JADX WARN: Code duplicated, block: B:45:0x018d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0194  */
    /* JADX WARN: Code duplicated, block: B:49:0x019b  */
    /* JADX WARN: Code duplicated, block: B:50:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:52:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:53:0x01f6  */
    @Override // defpackage.xr9
    public final void f(dvh dvhVar) {
        p45 p45Var;
        cyc cycVar;
        long j;
        char c;
        yl3 yl3Var;
        float f;
        yl3 yl3Var2;
        v71 v71Var;
        keo keoVar;
        m74 m74Var = dvhVar.b;
        if (this.s == bb20.k) {
            if (!l610.a(this.p, vz4.j)) {
                yr9.o0(dvhVar, this.p, 0L, 0L, 0.0f, null, null, 126);
            }
            yl3 yl3Var3 = this.q;
            if (yl3Var3 != null) {
                yr9.K(dvhVar, yl3Var3, 0L, 0L, this.r, null, 118);
            }
        } else {
            cyc cycVar2 = cyc.g;
            if (bhw.b(m74Var.e(), this.t) && dvhVar.getLayoutDirection() == this.u && Intrinsics.f(this.w, this.s)) {
                p45Var = this.v;
                p45Var.getClass();
            } else {
                isg.N(this, new pb(this, dvhVar, (byte) 16));
                p45Var = this.x;
                this.x = null;
            }
            p45 p45Var2 = p45Var;
            this.v = p45Var2;
            this.t = m74Var.e();
            this.u = dvhVar.getLayoutDirection();
            this.w = this.s;
            p45Var2.getClass();
            if (l610.a(this.p, vz4.j)) {
                cycVar = cycVar2;
            } else {
                long j2 = this.p;
                if (p45Var2 instanceof jeo) {
                    zis zisVar = ((jeo) p45Var2).i;
                    float f2 = zisVar.a;
                    cycVar = cycVar2;
                    dvhVar.l0(j2, (((long) Float.floatToRawIntBits(zisVar.b)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32), o41.X(zisVar), 1.0f, cycVar, null, 3);
                } else {
                    cycVar = cycVar2;
                    if (p45Var2 instanceof keo) {
                        keo keoVar2 = (keo) p45Var2;
                        v71 v71Var2 = keoVar2.j;
                        if (v71Var2 != null) {
                            dvhVar.m(v71Var2, j2, 1.0f, cycVar);
                        } else {
                            jwt jwtVar = keoVar2.i;
                            float f3 = jwtVar.b;
                            float f4 = jwtVar.a;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (jwtVar.h >> 32));
                            c = ' ';
                            j = 4294967295L;
                            dvhVar.P0(j2, (((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), (((long) Float.floatToRawIntBits(jwtVar.c - f4)) << 32) | (((long) Float.floatToRawIntBits(jwtVar.d - f3)) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), cycVar, 1.0f, 3);
                            cycVar = cycVar;
                        }
                    } else {
                        c = ' ';
                        j = 4294967295L;
                        if (!(p45Var2 instanceof ieo)) {
                            k530.a();
                            return;
                        }
                        dvhVar.m(((ieo) p45Var2).i, j2, 1.0f, cycVar);
                    }
                    yl3Var = this.q;
                    if (yl3Var != null) {
                        f = this.r;
                        if (p45Var2 instanceof jeo) {
                            zis zisVar2 = ((jeo) p45Var2).i;
                            dvhVar.I0(yl3Var, (((long) Float.floatToRawIntBits(zisVar2.a)) << c) | (((long) Float.floatToRawIntBits(zisVar2.b)) & j), o41.X(zisVar2), f, cycVar, 3);
                        } else {
                            if (p45Var2 instanceof keo) {
                                keoVar = (keo) p45Var2;
                                yl3Var2 = yl3Var;
                                v71Var = keoVar.j;
                                if (v71Var != null) {
                                    jwt jwtVar2 = keoVar.i;
                                    float f5 = jwtVar2.b;
                                    float f6 = jwtVar2.a;
                                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jwtVar2.h >> c));
                                    dvhVar.E(yl3Var2, (((long) Float.floatToRawIntBits(f6)) << c) | (((long) Float.floatToRawIntBits(f5)) & j), (((long) Float.floatToRawIntBits(jwtVar2.c - f6)) << c) | (((long) Float.floatToRawIntBits(jwtVar2.d - f5)) & j), (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & j) | (Float.floatToRawIntBits(fIntBitsToFloat2) << c), f, cycVar);
                                }
                            } else if (p45Var2 instanceof ieo) {
                                k530.a();
                                return;
                            } else {
                                yl3Var2 = yl3Var;
                                v71Var = ((ieo) p45Var2).i;
                            }
                            dvhVar.Q(v71Var, yl3Var2, f, cycVar, 3);
                        }
                    }
                }
            }
            c = ' ';
            j = 4294967295L;
            yl3Var = this.q;
            if (yl3Var != null) {
                f = this.r;
                if (p45Var2 instanceof jeo) {
                    zis zisVar3 = ((jeo) p45Var2).i;
                    dvhVar.I0(yl3Var, (((long) Float.floatToRawIntBits(zisVar3.a)) << c) | (((long) Float.floatToRawIntBits(zisVar3.b)) & j), o41.X(zisVar3), f, cycVar, 3);
                } else {
                    if (p45Var2 instanceof keo) {
                        keoVar = (keo) p45Var2;
                        yl3Var2 = yl3Var;
                        v71Var = keoVar.j;
                        if (v71Var != null) {
                            jwt jwtVar3 = keoVar.i;
                            float f7 = jwtVar3.b;
                            float f8 = jwtVar3.a;
                            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jwtVar3.h >> c));
                            dvhVar.E(yl3Var2, (((long) Float.floatToRawIntBits(f8)) << c) | (((long) Float.floatToRawIntBits(f7)) & j), (((long) Float.floatToRawIntBits(jwtVar3.c - f8)) << c) | (((long) Float.floatToRawIntBits(jwtVar3.d - f7)) & j), (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & j) | (Float.floatToRawIntBits(fIntBitsToFloat3) << c), f, cycVar);
                        }
                    } else if (p45Var2 instanceof ieo) {
                        k530.a();
                        return;
                    } else {
                        yl3Var2 = yl3Var;
                        v71Var = ((ieo) p45Var2).i;
                    }
                    dvhVar.Q(v71Var, yl3Var2, f, cycVar, 3);
                }
            }
        }
        dvhVar.a();
    }

    @Override // defpackage.zhv
    public final boolean h() {
        return false;
    }
}
