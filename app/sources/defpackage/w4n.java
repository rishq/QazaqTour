package defpackage;

import androidx.compose.ui.node.Owner;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.handler.codec.http.HttpConstants;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class w4n extends ckj implements znk, guh, aro {
    public static final rdt O = new rdt();
    public static final sth P = new sth();
    public static final float[] Q = hmk.a();
    public static final r4n R = new r4n();
    public static final pk5 S = new pk5(19);
    public float B;
    public mhl C;
    public sth D;
    public boolean F;
    public boolean G;
    public m4f H;
    public k74 I;
    public t4n J;
    public boolean L;
    public zqo M;
    public m4f N;
    public final bvh p;
    public w4n q;
    public w4n r;
    public boolean s;
    public boolean t;
    public Function1 u;
    public j39 v;
    public huh w;
    public nok y;
    public ugl z;
    public float x = 0.8f;
    public long A = 0;
    public rwv E = bb20.k;
    public final v91 K = new v91(this, 14);

    public w4n(bvh bvhVar) {
        this.p = bvhVar;
        this.v = bvhVar.z;
        this.w = bvhVar.A;
    }

    public static w4n D1(guh guhVar) {
        w4n w4nVar;
        fkj fkjVar = guhVar instanceof fkj ? (fkj) guhVar : null;
        if (fkjVar != null && (w4nVar = fkjVar.b.p) != null) {
            return w4nVar;
        }
        guhVar.getClass();
        return (w4n) guhVar;
    }

    @Override // defpackage.guh
    public final zis A(guh guhVar, boolean z) {
        if (!i1().o) {
            gmg.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        if (!guhVar.h()) {
            gmg.b("LayoutCoordinates " + guhVar + " is not attached!");
        }
        w4n w4nVarD1 = D1(guhVar);
        w4nVarD1.r1();
        w4n w4nVarE1 = e1(w4nVarD1);
        mhl mhlVar = this.C;
        if (mhlVar == null) {
            mhlVar = new mhl();
            this.C = mhlVar;
        }
        mhlVar.a = 0.0f;
        mhlVar.b = 0.0f;
        mhlVar.c = (int) (guhVar.g() >> 32);
        mhlVar.d = (int) (guhVar.g() & 4294967295L);
        while (w4nVarD1 != w4nVarE1) {
            w4nVarD1.z1(mhlVar, z, false);
            if (mhlVar.b()) {
                return zis.e;
            }
            w4nVarD1 = w4nVarD1.r;
            w4nVarD1.getClass();
        }
        X0(w4nVarE1, mhlVar, z);
        return new zis(mhlVar.a, mhlVar.b, mhlVar.c, mhlVar.d);
    }

    public final void A1() {
        if (this.M != null) {
            if (this.N != null) {
                this.N = null;
            }
            H1(null, false);
            this.p.W(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [n7l] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [n7l] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [cil] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [cil] */
    public final void B1(nok nokVar) {
        w4n w4nVar;
        nok nokVar2 = this.y;
        if (nokVar != nokVar2) {
            this.y = nokVar;
            bvh bvhVar = this.p;
            int i = 0;
            if (nokVar2 == null || nokVar.getWidth() != nokVar2.getWidth() || nokVar.d() != nokVar2.d()) {
                int width = nokVar.getWidth();
                int iD = nokVar.d();
                zqo zqoVar = this.M;
                if (zqoVar != null) {
                    ((p4f) zqoVar).l((((long) width) << 32) | (((long) iD) & 4294967295L));
                } else if (bvhVar.J() && (w4nVar = this.r) != null) {
                    w4nVar.p1();
                }
                m0((((long) iD) & 4294967295L) | (((long) width) << 32));
                if (this.u != null) {
                    I1(false);
                }
                boolean zG = y4n.g(4);
                n7l n7lVarI1 = i1();
                if (zG || (n7lVarI1 = n7lVarI1.f) != null) {
                    for (n7l n7lVarK1 = k1(zG); n7lVarK1 != null && (n7lVarK1.e & 4) != 0; n7lVarK1 = n7lVarK1.g) {
                        if ((n7lVarK1.d & 4) != 0) {
                            ?? T0 = n7lVarK1;
                            ?? cilVar = 0;
                            while (T0 != 0) {
                                if (T0 instanceof xr9) {
                                    ((xr9) T0).n0();
                                } else if ((T0.d & 4) != 0 && (T0 instanceof du8)) {
                                    n7l n7lVar = ((du8) T0).q;
                                    int i2 = 0;
                                    T0 = T0;
                                    cilVar = cilVar;
                                    while (n7lVar != null) {
                                        if ((n7lVar.d & 4) != 0) {
                                            i2++;
                                            cilVar = cilVar;
                                            if (i2 == 1) {
                                                T0 = n7lVar;
                                            } else {
                                                if (cilVar == 0) {
                                                    cilVar = new cil(new n7l[16]);
                                                }
                                                if (T0 != 0) {
                                                    cilVar.c(T0);
                                                    T0 = 0;
                                                }
                                                cilVar.c(n7lVar);
                                            }
                                        }
                                        n7lVar = n7lVar.g;
                                        T0 = T0;
                                        cilVar = cilVar;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                T0 = ln1.t0(cilVar);
                            }
                        }
                        if (n7lVarK1 == n7lVarI1) {
                            break;
                        }
                    }
                }
                Owner owner = bvhVar.o;
                if (owner != null) {
                    ((a41) owner).x(bvhVar);
                }
                bvhVar.O(this);
            }
            ugl uglVar = this.z;
            if ((uglVar == null || uglVar.e == 0) && nokVar.a().isEmpty()) {
                return;
            }
            ugl uglVar2 = this.z;
            Map mapA = nokVar.a();
            if (uglVar2 != null && uglVar2.e == mapA.size()) {
                Object[] objArr = uglVar2.b;
                int[] iArr = uglVar2.c;
                long[] jArr = uglVar2.a;
                int length = jArr.length - 2;
                if (length < 0) {
                    return;
                }
                int i3 = 0;
                loop0: while (true) {
                    long j = jArr[i3];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = i; i5 < i4; i5++) {
                            if ((255 & j) < 128) {
                                int i6 = (i3 << 3) + i5;
                                Object obj = objArr[i6];
                                int i7 = iArr[i6];
                                Integer num = (Integer) mapA.get((az) obj);
                                if (num == null || num.intValue() != i7) {
                                    break loop0;
                                }
                            }
                            j >>= 8;
                        }
                        if (i4 != 8) {
                            return;
                        }
                    }
                    if (i3 == length) {
                        return;
                    }
                    i3++;
                    i = 0;
                }
            }
            bvhVar.H.p.a().g();
            ugl uglVar3 = this.z;
            if (uglVar3 == null) {
                ugl uglVar4 = ign.a;
                uglVar3 = new ugl();
                this.z = uglVar3;
            }
            uglVar3.a();
            for (Map.Entry entry : nokVar.a().entrySet()) {
                uglVar3.g(((Number) entry.getValue()).intValue(), entry.getKey());
            }
        }
    }

    @Override // defpackage.guh
    public final long C(long j) {
        long jV = V(j);
        a41 a41Var = (a41) evh.a(this.p);
        a41Var.B();
        return hmk.b(jV, a41Var.B1);
    }

    public final void C1(n7l n7lVar, s4n s4nVar, long j, bvf bvfVar, int i, boolean z, float f) {
        ygl yglVar = bvfVar.b;
        if (n7lVar == null) {
            o1(s4nVar, j, bvfVar, i, z);
            return;
        }
        if (!s4nVar.m(n7lVar)) {
            C1(oo3.O(n7lVar, s4nVar.d()), s4nVar, j, bvfVar, i, z, f);
            return;
        }
        if (!s4nVar.b(n7lVar)) {
            w1(oo3.O(n7lVar, s4nVar.d()), s4nVar, j, bvfVar, i, z, f, false);
            return;
        }
        v4n v4nVar = new v4n(this, n7lVar, s4nVar, j, bvfVar, i, z, f);
        pgl pglVar = bvfVar.c;
        if (bvfVar.d == yglVar.h() - 1) {
            int i2 = bvfVar.d;
            int i3 = i2 + 1;
            bvfVar.f(i3, yglVar.h());
            bvfVar.d++;
            yglVar.a(n7lVar);
            pglVar.a(j740.i(f, z, false));
            v4nVar.invoke();
            bvfVar.d = i2;
            if (i3 == yglVar.h() - 1 || pjf.J(bvfVar.d())) {
                int i4 = bvfVar.d + 1;
                yglVar.m(i4);
                pglVar.d(i4);
                return;
            }
            return;
        }
        long jD = bvfVar.d();
        int i5 = bvfVar.d;
        int iH = yglVar.h();
        int i6 = iH - 1;
        bvfVar.d = i6;
        bvfVar.f(iH, yglVar.h());
        bvfVar.d++;
        yglVar.a(n7lVar);
        pglVar.a(j740.i(f, z, false));
        v4nVar.invoke();
        bvfVar.d = i6;
        long jD2 = bvfVar.d();
        if (bvfVar.d + 1 >= yglVar.h() - 1 || pjf.v(jD, jD2) <= 0) {
            bvfVar.f(bvfVar.d + 1, yglVar.h());
        } else {
            int i7 = i5 + 1;
            boolean zJ = pjf.J(jD2);
            int i8 = bvfVar.d;
            bvfVar.f(i7, zJ ? i8 + 2 : i8 + 1);
        }
        bvfVar.d = i5;
    }

    public final zis E1() {
        if (i1().o) {
            guh guhVarT = szr.t(this);
            mhl mhlVar = this.C;
            if (mhlVar == null) {
                mhlVar = new mhl();
                this.C = mhlVar;
            }
            long jZ0 = Z0(h1());
            int i = (int) (jZ0 >> 32);
            mhlVar.a = -Float.intBitsToFloat(i);
            int i2 = (int) (jZ0 & 4294967295L);
            mhlVar.b = -Float.intBitsToFloat(i2);
            mhlVar.c = Float.intBitsToFloat(i) + b0();
            mhlVar.d = Float.intBitsToFloat(i2) + a0();
            while (this != guhVarT) {
                this.z1(mhlVar, false, true);
                if (!mhlVar.b()) {
                    this = this.r;
                    this.getClass();
                }
            }
            return new zis(mhlVar.a, mhlVar.b, mhlVar.c, mhlVar.d);
        }
        return zis.e;
    }

    @Override // defpackage.guh
    public final void F(float[] fArr) {
        Owner ownerA = evh.a(this.p);
        w4n w4nVarD1 = D1(szr.t(this));
        G1(w4nVarD1, fArr);
        if (ownerA instanceof a41) {
            ((a41) ownerA).r(fArr);
            return;
        }
        long jO = w4nVarD1.O(0L);
        if ((9223372034707292159L & jO) != 9205357640488583168L) {
            hmk.f(Float.intBitsToFloat((int) (jO >> 32)), Float.intBitsToFloat((int) (jO & 4294967295L)), fArr);
        }
    }

    @Override // defpackage.ckj
    public final ckj F0() {
        return this.q;
    }

    public final void F1(w4n w4nVar, float[] fArr) {
        if (Intrinsics.f(w4nVar, this)) {
            return;
        }
        w4n w4nVar2 = this.r;
        w4nVar2.getClass();
        w4nVar2.F1(w4nVar, fArr);
        if (!mug.b(this.A, 0L)) {
            float[] fArr2 = Q;
            hmk.d(fArr2);
            long j = this.A;
            hmk.f(-((int) (j >> 32)), -((int) (j & 4294967295L)), fArr2);
            hmk.e(fArr, fArr2);
        }
        zqo zqoVar = this.M;
        if (zqoVar != null) {
            ((p4f) zqoVar).g(fArr);
        }
    }

    public final void G1(w4n w4nVar, float[] fArr) {
        while (!this.equals(w4nVar)) {
            zqo zqoVar = this.M;
            if (zqoVar != null) {
                ((p4f) zqoVar).o(fArr);
            }
            long j = this.A;
            if (!mug.b(j, 0L)) {
                float[] fArr2 = Q;
                hmk.d(fArr2);
                hmk.f((int) (j >> 32), (int) (j & 4294967295L), fArr2);
                hmk.e(fArr, fArr2);
            }
            this = this.r;
            this.getClass();
        }
    }

    public final void H1(Function1 function1, boolean z) {
        Owner owner;
        if (function1 != null && this.N != null) {
            gmg.a("layerBlock can't be provided when explicitLayer is provided");
        }
        bvh bvhVar = this.p;
        boolean z2 = (!z && this.u == function1 && Intrinsics.f(this.v, bvhVar.z) && this.w == bvhVar.A) ? false : true;
        this.v = bvhVar.z;
        this.w = bvhVar.A;
        boolean zI = bvhVar.I();
        v91 v91Var = this.K;
        if (!zI || function1 == null) {
            this.u = null;
            zqo zqoVar = this.M;
            if (zqoVar != null) {
                p4f p4fVar = (p4f) zqoVar;
                if (!cn1.V(p4fVar.e())) {
                    bvhVar.O(this);
                }
                p4fVar.a();
                this.M = null;
                bvhVar.K = true;
                v91Var.invoke();
                if (i1().o && bvhVar.J() && (owner = bvhVar.o) != null) {
                    ((a41) owner).x(bvhVar);
                }
            }
            this.L = false;
            return;
        }
        this.u = function1;
        if (this.M != null) {
            if (z2) {
                I1(true);
                return;
            }
            return;
        }
        Owner ownerA = evh.a(bvhVar);
        t4n t4nVar = this.J;
        if (t4nVar == null) {
            t4n t4nVar2 = new t4n(this, new dni(this, HttpConstants.CR));
            this.J = t4nVar2;
            t4nVar = t4nVar2;
        }
        zqo zqoVarH = ((a41) ownerA).h(t4nVar, v91Var, null);
        p4f p4fVar2 = (p4f) zqoVarH;
        p4fVar2.l(this.d);
        p4fVar2.k(this.A);
        this.M = zqoVarH;
        I1(true);
        bvhVar.K = true;
        v91Var.invoke();
    }

    public final void I1(boolean z) {
        Owner owner;
        if (this.N != null) {
            return;
        }
        zqo zqoVar = this.M;
        Function1 function1 = this.u;
        if (zqoVar == null) {
            if (function1 == null) {
                return;
            }
            gmg.b("null layer with a non-null layerBlock");
            return;
        }
        if (function1 == null) {
            throw u.y("updateLayerParameters requires a non-null layerBlock");
        }
        rdt rdtVar = O;
        rdtVar.a();
        bvh bvhVar = this.p;
        rdtVar.t = bvhVar.z;
        rdtVar.u = bvhVar.A;
        rdtVar.s = bb20.K0(this.d);
        ((a41) evh.a(bvhVar)).getSnapshotObserver().a.d(this, ja1.E, new nc0(function1, this, (byte) 10));
        sth sthVar = this.D;
        if (sthVar == null) {
            sthVar = new sth();
            this.D = sthVar;
        }
        sth sthVar2 = P;
        sthVar2.getClass();
        sthVar2.a = sthVar.a;
        sthVar2.b = sthVar.b;
        sthVar2.c = sthVar.c;
        sthVar2.d = sthVar.d;
        sthVar2.e = sthVar.e;
        sthVar2.f = sthVar.f;
        sthVar2.g = sthVar.g;
        sthVar2.h = sthVar.h;
        sthVar2.i = sthVar.i;
        sthVar.a = rdtVar.c;
        sthVar.b = rdtVar.d;
        sthVar.c = rdtVar.f;
        sthVar.d = rdtVar.g;
        sthVar.e = rdtVar.k;
        sthVar.f = rdtVar.l;
        sthVar.g = rdtVar.m;
        sthVar.h = rdtVar.n;
        sthVar.i = rdtVar.o;
        ((p4f) zqoVar).q(rdtVar);
        boolean z2 = this.t;
        this.t = rdtVar.q;
        this.x = rdtVar.e;
        boolean z3 = sthVar2.a == sthVar.a && sthVar2.b == sthVar.b && sthVar2.c == sthVar.c && sthVar2.d == sthVar.d && sthVar2.e == sthVar.e && sthVar2.f == sthVar.f && sthVar2.g == sthVar.g && sthVar2.h == sthVar.h && fo00.a(sthVar2.i, sthVar.i);
        if (z && ((!z3 || z2 != this.t) && (owner = bvhVar.o) != null)) {
            ((a41) owner).x(bvhVar);
        }
        if (z3) {
            return;
        }
        bvhVar.O(this);
        if (bvhVar.Q > 0) {
            a41 a41Var = (a41) evh.a(bvhVar);
            fzq fzqVar = (fzq) a41Var.i1.f;
            if (bvhVar.Q > 0) {
                ((cil) fzqVar.c).c(bvhVar);
                bvhVar.P = true;
            }
            a41Var.E(null);
        }
    }

    public final boolean J1(long j) {
        if ((((9187343241974906880L ^ (j & 9187343241974906880L)) - 4294967297L) & (-9223372034707292160L)) != 0) {
            return false;
        }
        zqo zqoVar = this.M;
        return zqoVar == null || !this.t || ((p4f) zqoVar).h(j);
    }

    @Override // defpackage.ckj
    public final boolean M0() {
        return this.y != null;
    }

    @Override // defpackage.ckj
    public final bvh N0() {
        return this.p;
    }

    @Override // defpackage.guh
    public final long O(long j) {
        if (!i1().o) {
            gmg.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return ((a41) evh.a(this.p)).s(V(j));
    }

    @Override // defpackage.ckj
    public final nok Q0() {
        nok nokVar = this.y;
        if (nokVar != null) {
            return nokVar;
        }
        k530.f("Asking for measurement result of unmeasured layout modifier");
        return null;
    }

    @Override // defpackage.ckj
    public final ckj R0() {
        return this.r;
    }

    @Override // defpackage.ckj
    public final long S0() {
        return this.A;
    }

    @Override // defpackage.guh
    public final guh T() {
        boolean z = i1().o;
        bvh bvhVar = this.p;
        if (!z) {
            StringBuilder sb = new StringBuilder("LayoutCoordinate operations are only valid when isAttached is true");
            for (bvh bvhVarW = bvhVar; bvhVarW != null; bvhVarW = bvhVarW.w()) {
                sb.append("\n|");
                sb.append(bvhVarW);
                sb.append(" isAttached=");
                sb.append(bvhVarW.I());
                sb.append(" modifier=");
                sb.append(bvhVarW.L);
                sb.append(" tail=");
                sb.append(i1());
            }
            gmg.b(sb.toString());
        }
        r1();
        return ((w4n) bvhVar.G.e).r;
    }

    @Override // defpackage.guh
    public final long V(long j) {
        if (!i1().o) {
            gmg.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        r1();
        while (this != null) {
            bvh bvhVar = this.p;
            if (this == ((w4n) bvhVar.G.e) && !bvhVar.d) {
                long jB = ((a41) evh.a(bvhVar)).getRectManager().b(bvhVar);
                if (!mug.b(jB, 9223372034707292159L)) {
                    return szr.I(j, jB);
                }
            }
            zqo zqoVar = this.M;
            if (zqoVar != null) {
                j = ((p4f) zqoVar).j(j, false);
            }
            j = szr.I(j, this.A);
            this = this.r;
        }
        return j;
    }

    @Override // defpackage.ckj
    public final void W0() {
        m4f m4fVar = this.N;
        long j = this.A;
        if (m4fVar != null) {
            h0(j, this.B, m4fVar);
        } else {
            i0(j, this.B, this.u);
        }
    }

    public final void X0(w4n w4nVar, mhl mhlVar, boolean z) {
        if (w4nVar == this) {
            return;
        }
        w4n w4nVar2 = this.r;
        if (w4nVar2 != null) {
            w4nVar2.X0(w4nVar, mhlVar, z);
        }
        long j = this.A;
        float f = (int) (j >> 32);
        mhlVar.a -= f;
        mhlVar.c -= f;
        float f2 = (int) (j & 4294967295L);
        mhlVar.b -= f2;
        mhlVar.d -= f2;
        zqo zqoVar = this.M;
        if (zqoVar != null) {
            ((p4f) zqoVar).i(mhlVar, true);
            if (this.t && z) {
                long j2 = this.d;
                mhlVar.a(0.0f, 0.0f, (int) (j2 >> 32), (int) (j2 & 4294967295L));
            }
        }
    }

    public final long Y0(w4n w4nVar, long j) {
        if (w4nVar == this) {
            return j;
        }
        w4n w4nVar2 = this.r;
        return (w4nVar2 == null || Intrinsics.f(w4nVar, w4nVar2)) ? f1(j) : f1(w4nVar2.Y0(w4nVar, j));
    }

    public final long Z0(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - b0();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - a0();
        return (((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat / 2.0f))) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat2 / 2.0f))) & 4294967295L);
    }

    public final float a1(long j, long j2) {
        if (b0() >= Float.intBitsToFloat((int) (j2 >> 32)) && a0() >= Float.intBitsToFloat((int) (j2 & 4294967295L))) {
            return Float.POSITIVE_INFINITY;
        }
        long jZ0 = Z0(j2);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jZ0 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jZ0 & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
        float fMax = Math.max(0.0f, fIntBitsToFloat3 < 0.0f ? -fIntBitsToFloat3 : fIntBitsToFloat3 - b0());
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat4 < 0.0f ? -fIntBitsToFloat4 : fIntBitsToFloat4 - a0()))) & 4294967295L);
        if (fIntBitsToFloat > 0.0f || fIntBitsToFloat2 > 0.0f) {
            int i = (int) (jFloatToRawIntBits >> 32);
            if (Float.intBitsToFloat(i) <= fIntBitsToFloat) {
                int i2 = (int) (jFloatToRawIntBits & 4294967295L);
                if (Float.intBitsToFloat(i2) <= fIntBitsToFloat2) {
                    float fIntBitsToFloat5 = Float.intBitsToFloat(i);
                    float fIntBitsToFloat6 = Float.intBitsToFloat(i2);
                    return (fIntBitsToFloat6 * fIntBitsToFloat6) + (fIntBitsToFloat5 * fIntBitsToFloat5);
                }
            }
        }
        return Float.POSITIVE_INFINITY;
    }

    @Override // defpackage.j39
    public final float b() {
        return this.p.z.b();
    }

    public final void b1(k74 k74Var, m4f m4fVar) {
        zqo zqoVar = this.M;
        if (zqoVar != null) {
            ((p4f) zqoVar).b(k74Var, m4fVar);
            return;
        }
        long j = this.A;
        float f = (int) (j >> 32);
        float f2 = (int) (j & 4294967295L);
        k74Var.g(f, f2);
        c1(k74Var, m4fVar);
        k74Var.g(-f, -f2);
    }

    public final void c1(k74 k74Var, m4f m4fVar) {
        w4n w4nVar;
        k74 k74Var2;
        m4f m4fVar2;
        n7l n7lVarJ1 = j1(4);
        if (n7lVarJ1 == null) {
            x1(k74Var, m4fVar);
            return;
        }
        bvh bvhVar = this.p;
        bvhVar.getClass();
        dvh sharedDrawScope = ((a41) evh.a(bvhVar)).getSharedDrawScope();
        long jK0 = bb20.K0(this.d);
        sharedDrawScope.getClass();
        cil cilVar = null;
        while (n7lVarJ1 != null) {
            if (n7lVarJ1 instanceof xr9) {
                w4nVar = this;
                k74Var2 = k74Var;
                m4fVar2 = m4fVar;
                sharedDrawScope.c(k74Var2, jK0, w4nVar, (xr9) n7lVarJ1, m4fVar2);
            } else {
                w4nVar = this;
                k74Var2 = k74Var;
                m4fVar2 = m4fVar;
                if ((n7lVarJ1.d & 4) != 0 && (n7lVarJ1 instanceof du8)) {
                    int i = 0;
                    for (n7l n7lVar = ((du8) n7lVarJ1).q; n7lVar != null; n7lVar = n7lVar.g) {
                        if ((n7lVar.d & 4) != 0) {
                            i++;
                            if (i == 1) {
                                n7lVarJ1 = n7lVar;
                            } else {
                                if (cilVar == null) {
                                    cilVar = new cil(new n7l[16]);
                                }
                                if (n7lVarJ1 != null) {
                                    cilVar.c(n7lVarJ1);
                                    n7lVarJ1 = null;
                                }
                                cilVar.c(n7lVar);
                            }
                        }
                    }
                    if (i == 1) {
                    }
                }
                k74Var = k74Var2;
                this = w4nVar;
                m4fVar = m4fVar2;
            }
            n7lVarJ1 = ln1.t0(cilVar);
            k74Var = k74Var2;
            this = w4nVar;
            m4fVar = m4fVar2;
        }
    }

    public abstract void d1();

    @Override // defpackage.aro
    public final boolean e0() {
        return (this.M == null || this.s || !this.p.I()) ? false : true;
    }

    public final w4n e1(w4n w4nVar) {
        bvh bvhVarW = w4nVar.p;
        bvh bvhVar = this.p;
        if (bvhVarW == bvhVar) {
            n7l n7lVarI1 = w4nVar.i1();
            n7l n7lVarI2 = i1();
            if (!n7lVarI2.b.o) {
                gmg.b("visitLocalAncestors called on an unattached node");
            }
            for (n7l n7lVar = n7lVarI2.b.f; n7lVar != null; n7lVar = n7lVar.f) {
                if ((n7lVar.d & 2) != 0 && n7lVar == n7lVarI1) {
                    return w4nVar;
                }
            }
            return this;
        }
        while (bvhVarW.q > bvhVar.q) {
            bvhVarW = bvhVarW.w();
            bvhVarW.getClass();
        }
        bvh bvhVarW2 = bvhVar;
        while (bvhVarW2.q > bvhVarW.q) {
            bvhVarW2 = bvhVarW2.w();
            bvhVarW2.getClass();
        }
        while (bvhVarW != bvhVarW2) {
            bvhVarW = bvhVarW.w();
            bvhVarW2 = bvhVarW2.w();
            if (bvhVarW == null || bvhVarW2 == null) {
                k530.l("layouts are not part of the same hierarchy");
                return null;
            }
        }
        if (bvhVarW2 != bvhVar) {
            if (bvhVarW != w4nVar.p) {
                return (smg) bvhVarW.G.d;
            }
            return w4nVar;
        }
        return this;
    }

    @Override // defpackage.guh
    public final void f(guh guhVar, float[] fArr) {
        w4n w4nVarD1 = D1(guhVar);
        w4nVarD1.r1();
        w4n w4nVarE1 = e1(w4nVarD1);
        hmk.d(fArr);
        w4nVarD1.G1(w4nVarE1, fArr);
        F1(w4nVarE1, fArr);
    }

    public final long f1(long j) {
        long j2 = this.A;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32)) - ((int) (j2 >> 32)))) << 32);
        zqo zqoVar = this.M;
        return zqoVar != null ? ((p4f) zqoVar).j(jFloatToRawIntBits, true) : jFloatToRawIntBits;
    }

    @Override // defpackage.guh
    public final long g() {
        return this.d;
    }

    public abstract ekj g1();

    @Override // defpackage.azg
    public final huh getLayoutDirection() {
        return this.p.A;
    }

    @Override // defpackage.guh
    public final boolean h() {
        return i1().o;
    }

    @Override // defpackage.jdq
    public void h0(long j, float f, m4f m4fVar) {
        y1(j, f, null, m4fVar);
        if (this.k) {
            return;
        }
        this.p.H.p.a1();
    }

    public final long h1() {
        return this.v.L0(this.p.B.e());
    }

    public abstract n7l i1();

    public final n7l j1(int i) {
        boolean zG = y4n.g(i);
        n7l n7lVarI1 = i1();
        if (!zG && (n7lVarI1 = n7lVarI1.f) == null) {
            return null;
        }
        for (n7l n7lVarK1 = k1(zG); n7lVarK1 != null && (n7lVarK1.e & i) != 0; n7lVarK1 = n7lVarK1.g) {
            if ((n7lVarK1.d & i) != 0) {
                return n7lVarK1;
            }
            if (n7lVarK1 == n7lVarI1) {
                return null;
            }
        }
        return null;
    }

    public final n7l k1(boolean z) {
        n7l n7lVarI1;
        xs2 xs2Var = this.p.G;
        if (((w4n) xs2Var.e) == this) {
            return (n7l) xs2Var.g;
        }
        w4n w4nVar = this.r;
        if (!z) {
            if (w4nVar != null) {
                return w4nVar.i1();
            }
            return null;
        }
        if (w4nVar == null || (n7lVarI1 = w4nVar.i1()) == null) {
            return null;
        }
        return n7lVarI1.g;
    }

    public final void l1(n7l n7lVar, s4n s4nVar, long j, bvf bvfVar, int i, boolean z) {
        if (n7lVar == null) {
            o1(s4nVar, j, bvfVar, i, z);
            return;
        }
        if (!s4nVar.m(n7lVar)) {
            l1(oo3.O(n7lVar, s4nVar.d()), s4nVar, j, bvfVar, i, z);
            return;
        }
        int i2 = bvfVar.d;
        ygl yglVar = bvfVar.b;
        bvfVar.f(i2 + 1, yglVar.h());
        bvfVar.d++;
        yglVar.a(n7lVar);
        bvfVar.c.a(j740.i(-1.0f, z, false));
        l1(oo3.O(n7lVar, s4nVar.d()), s4nVar, j, bvfVar, i, z);
        bvfVar.d = i2;
    }

    public final void m1(n7l n7lVar, s4n s4nVar, long j, bvf bvfVar, int i, boolean z, float f) {
        if (n7lVar == null) {
            o1(s4nVar, j, bvfVar, i, z);
            return;
        }
        if (!s4nVar.m(n7lVar)) {
            m1(oo3.O(n7lVar, s4nVar.d()), s4nVar, j, bvfVar, i, z, f);
            return;
        }
        int i2 = bvfVar.d;
        ygl yglVar = bvfVar.b;
        bvfVar.f(i2 + 1, yglVar.h());
        bvfVar.d++;
        yglVar.a(n7lVar);
        bvfVar.c.a(j740.i(f, z, false));
        w1(oo3.O(n7lVar, s4nVar.d()), s4nVar, j, bvfVar, i, z, f, true);
        bvfVar.d = i2;
    }

    @Override // defpackage.guh
    public final long n(long j) {
        if (!i1().o) {
            gmg.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        guh guhVarT = szr.t(this);
        a41 a41Var = (a41) evh.a(this.p);
        a41Var.B();
        return y(guhVarT, z1o.h(hmk.b(j, a41Var.C1), guhVarT.V(0L)));
    }

    public final void n1(s4n s4nVar, long j, bvf bvfVar, int i, boolean z) {
        boolean z2;
        ygl yglVar = bvfVar.b;
        n7l n7lVarJ1 = j1(s4nVar.d());
        boolean z3 = false;
        if (!J1(j)) {
            if (i == 1) {
                float fA1 = a1(j, h1());
                if ((Float.floatToRawIntBits(fA1) & Integer.MAX_VALUE) < 2139095040) {
                    if (bvfVar.d != yglVar.h() - 1) {
                        if (pjf.v(bvfVar.d(), j740.i(fA1, false, false)) <= 0) {
                            return;
                        }
                    }
                    m1(n7lVarJ1, s4nVar, j, bvfVar, i, false, fA1);
                    return;
                }
                return;
            }
            return;
        }
        if (n7lVarJ1 == null) {
            o1(s4nVar, j, bvfVar, i, z);
            return;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        if (fIntBitsToFloat >= 0.0f && fIntBitsToFloat2 >= 0.0f && fIntBitsToFloat < b0() && fIntBitsToFloat2 < a0()) {
            l1(n7lVarJ1, s4nVar, j, bvfVar, i, z);
            return;
        }
        float fA2 = i == 1 ? a1(j, h1()) : Float.POSITIVE_INFINITY;
        if ((Float.floatToRawIntBits(fA2) & Integer.MAX_VALUE) < 2139095040) {
            if (bvfVar.d == yglVar.h() - 1) {
                z2 = z;
            } else {
                z2 = z;
                if (pjf.v(bvfVar.d(), j740.i(fA2, z2, false)) > 0) {
                }
            }
            z3 = true;
        } else {
            z2 = z;
        }
        w1(n7lVarJ1, s4nVar, j, bvfVar, i, z2, fA2, z3);
    }

    public void o1(s4n s4nVar, long j, bvf bvfVar, int i, boolean z) {
        w4n w4nVar = this.q;
        if (w4nVar != null) {
            w4nVar.n1(s4nVar, w4nVar.f1(j), bvfVar, i, z);
        }
    }

    public final void p1() {
        zqo zqoVar = this.M;
        if (zqoVar != null) {
            ((p4f) zqoVar).f();
            return;
        }
        w4n w4nVar = this.r;
        if (w4nVar != null) {
            w4nVar.p1();
        }
    }

    public final boolean q1() {
        if (this.M != null && this.x <= 0.0f) {
            return true;
        }
        w4n w4nVar = this.r;
        if (w4nVar != null) {
            return w4nVar.q1();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [n7l] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [n7l] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [cil] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [cil] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    @Override // defpackage.jdq, defpackage.znk
    public final Object r() {
        bvh bvhVar = this.p;
        if (!bvhVar.G.e(64)) {
            return null;
        }
        i1();
        els elsVar = new els();
        for (n7l n7lVar = (h9y) bvhVar.G.f; n7lVar != null; n7lVar = n7lVar.f) {
            if ((n7lVar.d & 64) != 0) {
                ?? T0 = n7lVar;
                ?? cilVar = 0;
                while (T0 != 0) {
                    if (T0 instanceof v3p) {
                        elsVar.b = ((v3p) T0).r(bvhVar.z, elsVar.b);
                    } else if ((T0.d & 64) != 0 && (T0 instanceof du8)) {
                        n7l n7lVar2 = ((du8) T0).q;
                        int i = 0;
                        T0 = T0;
                        cilVar = cilVar;
                        while (n7lVar2 != null) {
                            if ((n7lVar2.d & 64) != 0) {
                                i++;
                                cilVar = cilVar;
                                if (i == 1) {
                                    T0 = n7lVar2;
                                } else {
                                    if (cilVar == 0) {
                                        cilVar = new cil(new n7l[16]);
                                    }
                                    if (T0 != 0) {
                                        cilVar.c(T0);
                                        T0 = 0;
                                    }
                                    cilVar.c(n7lVar2);
                                }
                            }
                            n7lVar2 = n7lVar2.g;
                            T0 = T0;
                            cilVar = cilVar;
                        }
                        if (i == 1) {
                        }
                    }
                    T0 = ln1.t0(cilVar);
                }
            }
        }
        return elsVar.b;
    }

    public final void r1() {
        this.p.H.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [n7l] */
    /* JADX WARN: Type inference failed for: r7v7, types: [n7l] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [cil] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [cil] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public final void s1() {
        n7l n7lVarI1;
        boolean zG = y4n.g(128);
        n7l n7lVarK1 = k1(zG);
        if (n7lVarK1 == null || (n7lVarK1.b.e & 128) == 0) {
            return;
        }
        wpw wpwVarV = eo1.v();
        Function1 function1E = wpwVarV != null ? wpwVarV.e() : null;
        wpw wpwVarC = eo1.C(wpwVarV);
        try {
            if (!zG) {
                n7lVarI1 = i1().f;
                if (n7lVarI1 == null) {
                }
                Unit unit = Unit.a;
                eo1.H(wpwVarV, wpwVarC, function1E);
            }
            n7lVarI1 = i1();
            for (n7l n7lVarK2 = k1(zG); n7lVarK2 != null && (n7lVarK2.e & 128) != 0; n7lVarK2 = n7lVarK2.g) {
                if ((n7lVarK2.d & 128) != 0) {
                    ?? T0 = n7lVarK2;
                    ?? cilVar = 0;
                    while (T0 != 0) {
                        if (T0 instanceof sok) {
                            ((sok) T0).a(this.d);
                        } else if ((T0.d & 128) != 0 && (T0 instanceof du8)) {
                            n7l n7lVar = ((du8) T0).q;
                            int i = 0;
                            T0 = T0;
                            cilVar = cilVar;
                            while (n7lVar != null) {
                                if ((n7lVar.d & 128) != 0) {
                                    i++;
                                    cilVar = cilVar;
                                    if (i == 1) {
                                        T0 = n7lVar;
                                    } else {
                                        if (cilVar == 0) {
                                            cilVar = new cil(new n7l[16]);
                                        }
                                        if (T0 != 0) {
                                            cilVar.c(T0);
                                            T0 = 0;
                                        }
                                        cilVar.c(n7lVar);
                                    }
                                }
                                n7lVar = n7lVar.g;
                                T0 = T0;
                                cilVar = cilVar;
                            }
                            if (i == 1) {
                            }
                        }
                        T0 = ln1.t0(cilVar);
                    }
                }
                if (n7lVarK2 == n7lVarI1) {
                    break;
                }
            }
            Unit unit2 = Unit.a;
            eo1.H(wpwVarV, wpwVarC, function1E);
        } catch (Throwable th) {
            eo1.H(wpwVarV, wpwVarC, function1E);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [n7l] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [n7l] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [cil] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [cil] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void t1() {
        boolean zG = y4n.g(4194304);
        n7l n7lVarI1 = i1();
        if (!zG && (n7lVarI1 = n7lVarI1.f) == null) {
            return;
        }
        for (n7l n7lVarK1 = k1(zG); n7lVarK1 != null && (n7lVarK1.e & 4194304) != 0; n7lVarK1 = n7lVarK1.g) {
            if ((n7lVarK1.d & 4194304) != 0) {
                ?? T0 = n7lVarK1;
                ?? cilVar = 0;
                while (T0 != 0) {
                    if (T0 instanceof euh) {
                        ((euh) T0).a0(this);
                    } else if ((T0.d & 4194304) != 0 && (T0 instanceof du8)) {
                        n7l n7lVar = ((du8) T0).q;
                        int i = 0;
                        T0 = T0;
                        cilVar = cilVar;
                        while (n7lVar != null) {
                            if ((n7lVar.d & 4194304) != 0) {
                                i++;
                                cilVar = cilVar;
                                if (i == 1) {
                                    T0 = n7lVar;
                                } else {
                                    if (cilVar == 0) {
                                        cilVar = new cil(new n7l[16]);
                                    }
                                    if (T0 != 0) {
                                        cilVar.c(T0);
                                        T0 = 0;
                                    }
                                    cilVar.c(n7lVar);
                                }
                            }
                            n7lVar = n7lVar.g;
                            T0 = T0;
                            cilVar = cilVar;
                        }
                        if (i == 1) {
                        }
                    }
                    T0 = ln1.t0(cilVar);
                }
            }
            if (n7lVarK1 == n7lVarI1) {
                return;
            }
        }
    }

    @Override // defpackage.j39
    public final float u0() {
        return this.p.z.u0();
    }

    public final void u1() {
        this.s = true;
        this.K.invoke();
        A1();
        if (mug.b(this.A, 0L)) {
            return;
        }
        this.p.O(this);
    }

    public final void v1() {
        boolean zG = y4n.g(ByteChannelKt.CHANNEL_MAX_SIZE);
        n7l n7lVarK1 = k1(zG);
        if (n7lVarK1 == null || (n7lVarK1.b.e & ByteChannelKt.CHANNEL_MAX_SIZE) == 0) {
            return;
        }
        n7l n7lVarI1 = i1();
        if (!zG && (n7lVarI1 = n7lVarI1.f) == null) {
            return;
        }
        for (n7l n7lVarK2 = k1(zG); n7lVarK2 != null && (n7lVarK2.e & ByteChannelKt.CHANNEL_MAX_SIZE) != 0; n7lVarK2 = n7lVarK2.g) {
            if ((n7lVarK2.d & ByteChannelKt.CHANNEL_MAX_SIZE) != 0) {
                n7l n7lVarT0 = n7lVarK2;
                cil cilVar = null;
                while (n7lVarT0 != null) {
                    if ((n7lVarT0.d & ByteChannelKt.CHANNEL_MAX_SIZE) != 0 && (n7lVarT0 instanceof du8)) {
                        int i = 0;
                        for (n7l n7lVar = ((du8) n7lVarT0).q; n7lVar != null; n7lVar = n7lVar.g) {
                            if ((n7lVar.d & ByteChannelKt.CHANNEL_MAX_SIZE) != 0) {
                                i++;
                                if (i == 1) {
                                    n7lVarT0 = n7lVar;
                                } else {
                                    if (cilVar == null) {
                                        cilVar = new cil(new n7l[16]);
                                    }
                                    if (n7lVarT0 != null) {
                                        cilVar.c(n7lVarT0);
                                        n7lVarT0 = null;
                                    }
                                    cilVar.c(n7lVar);
                                }
                            }
                        }
                        if (i == 1) {
                        }
                    }
                    n7lVarT0 = ln1.t0(cilVar);
                }
            }
            if (n7lVarK2 == n7lVarI1) {
                return;
            }
        }
    }

    @Override // defpackage.guh
    public final long w(guh guhVar, long j) {
        return y(guhVar, j);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x018c A[PHI: r3
  0x018c: PHI (r3v13 ??) = (r3v1 ??), (r3v1 ??), (r3v15 ??) binds: [B:43:0x0158, B:45:0x015c, B:59:0x0186] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [n7l] */
    /* JADX WARN: Type inference failed for: r2v15, types: [n7l] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v13, types: [cil] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17, types: [cil] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r4v15 */
    public final void w1(n7l n7lVar, s4n s4nVar, long j, bvf bvfVar, int i, boolean z, float f, boolean z2) {
        ?? T0;
        ygl yglVar = bvfVar.b;
        if (n7lVar == null) {
            o1(s4nVar, j, bvfVar, i, z);
            return;
        }
        if (!s4nVar.m(n7lVar)) {
            w1(oo3.O(n7lVar, s4nVar.d()), s4nVar, j, bvfVar, i, z, f, z2);
            return;
        }
        int i2 = i;
        if (i2 == 3 || i2 == 4) {
            ?? r2 = n7lVar;
            ?? cilVar = 0;
            while (r2 != 0) {
                if (r2 instanceof vsq) {
                    long jB0 = ((vsq) r2).b0();
                    int i3 = (int) (j >> 32);
                    float fIntBitsToFloat = Float.intBitsToFloat(i3);
                    bvh bvhVar = this.p;
                    if (fIntBitsToFloat < (-l7z.a(jB0, bvhVar.A))) {
                        break;
                    }
                    if (Float.intBitsToFloat(i3) >= l7z.b(jB0, bvhVar.A) + b0()) {
                        break;
                    }
                    int i4 = (int) (j & 4294967295L);
                    if (Float.intBitsToFloat(i4) < (-l7z.d(jB0))) {
                        break;
                    }
                    if (Float.intBitsToFloat(i4) >= l7z.c(jB0) + a0()) {
                        break;
                    }
                    u4n u4nVar = new u4n(this, n7lVar, s4nVar, j, bvfVar, i2, z, f, z2);
                    pgl pglVar = bvfVar.c;
                    if (bvfVar.d == yglVar.h() - 1) {
                        int i5 = bvfVar.d;
                        bvfVar.f(i5 + 1, yglVar.h());
                        bvfVar.d++;
                        yglVar.a(n7lVar);
                        pglVar.a(j740.i(0.0f, z, true));
                        u4nVar.invoke();
                        bvfVar.d = i5;
                        return;
                    }
                    long jD = bvfVar.d();
                    int i6 = bvfVar.d;
                    if (!pjf.J(jD)) {
                        if (pjf.D(jD) > 0.0f) {
                            int i7 = bvfVar.d;
                            bvfVar.f(i7 + 1, yglVar.h());
                            bvfVar.d++;
                            yglVar.a(n7lVar);
                            pglVar.a(j740.i(0.0f, z, true));
                            u4nVar.invoke();
                            bvfVar.d = i7;
                            return;
                        }
                        return;
                    }
                    int iH = yglVar.h();
                    int i8 = iH - 1;
                    bvfVar.d = i8;
                    bvfVar.f(iH, yglVar.h());
                    bvfVar.d++;
                    yglVar.a(n7lVar);
                    pglVar.a(j740.i(0.0f, z, true));
                    u4nVar.invoke();
                    bvfVar.d = i8;
                    if (pjf.D(bvfVar.d()) < 0.0f) {
                        bvfVar.f(i6 + 1, bvfVar.d + 1);
                    }
                    bvfVar.d = i6;
                    return;
                }
                if ((r2.d & 16) == 0 || !(r2 instanceof du8)) {
                    T0 = ln1.t0(cilVar);
                } else {
                    n7l n7lVar2 = ((du8) r2).q;
                    int i9 = 0;
                    T0 = r2;
                    cilVar = cilVar;
                    while (n7lVar2 != null) {
                        if ((n7lVar2.d & 16) != 0) {
                            i9++;
                            cilVar = cilVar;
                            if (i9 == 1) {
                                T0 = n7lVar2;
                            } else {
                                if (cilVar == 0) {
                                    cilVar = new cil(new n7l[16]);
                                }
                                if (T0 != 0) {
                                    cilVar.c(T0);
                                    T0 = 0;
                                }
                                cilVar.c(n7lVar2);
                            }
                        }
                        n7lVar2 = n7lVar2.g;
                        T0 = T0;
                        cilVar = cilVar;
                    }
                    if (i9 != 1) {
                        T0 = ln1.t0(cilVar);
                    }
                }
                i2 = i;
                r2 = T0;
                cilVar = cilVar;
            }
        }
        if (z2) {
            m1(n7lVar, s4nVar, j, bvfVar, i, z, f);
        } else {
            C1(n7lVar, s4nVar, j, bvfVar, i, z, f);
        }
    }

    @Override // defpackage.guh
    public final long x(long j) {
        if (!i1().o) {
            gmg.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return y(szr.t(this), ((a41) evh.a(this.p)).F(j));
    }

    public void x1(k74 k74Var, m4f m4fVar) {
        bvh bvhVar = this.p;
        Owner ownerA = evh.a(bvhVar);
        cil cilVarZ = bvhVar.z();
        Object[] objArr = cilVarZ.b;
        int i = cilVarZ.d;
        for (int i2 = 0; i2 < i; i2++) {
            bvh bvhVar2 = (bvh) objArr[i2];
            if (bvhVar2.J()) {
                bvhVar2.j(k74Var, m4fVar);
            }
        }
        if (((a41) ownerA).getShowLayoutBounds()) {
            o71 o71Var = smg.V;
            long j = this.d;
            k74Var.s(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, o71Var);
        }
    }

    @Override // defpackage.guh
    public final long y(guh guhVar, long j) {
        if (guhVar instanceof fkj) {
            fkj fkjVar = (fkj) guhVar;
            fkjVar.b.p.r1();
            return fkjVar.y(this, j ^ (-9223372034707292160L)) ^ (-9223372034707292160L);
        }
        w4n w4nVarD1 = D1(guhVar);
        w4nVarD1.r1();
        w4n w4nVarE1 = e1(w4nVarD1);
        while (w4nVarD1 != w4nVarE1) {
            zqo zqoVar = w4nVarD1.M;
            if (zqoVar != null) {
                j = ((p4f) zqoVar).j(j, false);
            }
            j = szr.I(j, w4nVarD1.A);
            w4nVarD1 = w4nVarD1.r;
            w4nVarD1.getClass();
        }
        return Y0(w4nVarE1, j);
    }

    public final void y1(long j, float f, Function1 function1, m4f m4fVar) {
        bvh bvhVar = this.p;
        if (m4fVar != null) {
            if (function1 != null) {
                gmg.a("both ways to create layers shouldn't be used together");
            }
            if (this.N != m4fVar) {
                this.N = null;
                H1(null, false);
                this.N = m4fVar;
            }
            if (this.M == null) {
                Owner ownerA = evh.a(bvhVar);
                t4n t4nVar = this.J;
                if (t4nVar == null) {
                    t4n t4nVar2 = new t4n(this, new dni(this, HttpConstants.CR));
                    this.J = t4nVar2;
                    t4nVar = t4nVar2;
                }
                v91 v91Var = this.K;
                zqo zqoVarH = ((a41) ownerA).h(t4nVar, v91Var, m4fVar);
                p4f p4fVar = (p4f) zqoVarH;
                p4fVar.l(this.d);
                p4fVar.k(j);
                this.M = zqoVarH;
                bvhVar.K = true;
                v91Var.invoke();
            }
        } else {
            if (this.N != null) {
                this.N = null;
                H1(null, false);
            }
            H1(function1, false);
        }
        if (!mug.b(this.A, j)) {
            ((a41) evh.a(bvhVar)).L(-4.0f);
            this.A = j;
            zqo zqoVar = this.M;
            if (zqoVar != null) {
                ((p4f) zqoVar).k(j);
            } else {
                w4n w4nVar = this.r;
                if (w4nVar != null) {
                    w4nVar.p1();
                }
            }
            bvhVar.O(this);
            ckj.U0(this);
            Owner owner = bvhVar.o;
            if (owner != null) {
                ((a41) owner).x(bvhVar);
            }
        }
        this.B = f;
        if (this == ((w4n) bvhVar.G.e)) {
            ((a41) evh.a(bvhVar)).getRectManager().g(bvhVar);
        }
        if (this.l) {
            return;
        }
        A0(Q0());
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0080  */
    public final void z1(mhl mhlVar, boolean z, boolean z2) {
        long jFloatToRawIntBits;
        zqo zqoVar = this.M;
        if (zqoVar != null) {
            if (this.t) {
                if (z2) {
                    long jH1 = h1();
                    float f = mhlVar.a;
                    float f2 = mhlVar.b;
                    if (mhlVar.c >= 0.0f) {
                        long j = this.d;
                        if (f > ((int) (j >> 32)) || mhlVar.d < 0.0f || f2 > ((int) (j & 4294967295L))) {
                            jFloatToRawIntBits = 0;
                        } else {
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (jH1 >> 32));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jH1 & 4294967295L));
                            float f3 = (fIntBitsToFloat - (mhlVar.c - mhlVar.a)) / 2.0f;
                            if (f3 > 0.0f) {
                                f -= f3;
                            } else {
                                float f4 = (-fIntBitsToFloat) / 2.0f;
                                if (f < f4) {
                                    f = f4;
                                }
                            }
                            float f5 = (fIntBitsToFloat2 - (mhlVar.d - mhlVar.b)) / 2.0f;
                            if (f5 > 0.0f) {
                                f2 -= f5;
                            } else {
                                float f6 = (-fIntBitsToFloat2) / 2.0f;
                                if (f2 < f6) {
                                    f2 = f6;
                                }
                            }
                            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
                        }
                    } else {
                        jFloatToRawIntBits = 0;
                    }
                    float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
                    float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
                    long j2 = this.d;
                    float f7 = (int) (j2 >> 32);
                    int i = (int) (jH1 >> 32);
                    float f8 = (int) (j2 & 4294967295L);
                    int i2 = (int) (jH1 & 4294967295L);
                    mhlVar.a(fIntBitsToFloat3, fIntBitsToFloat4, Math.min(Float.intBitsToFloat(i) + f7, Math.max(f7, Float.intBitsToFloat(i) + fIntBitsToFloat3)), Math.min(Float.intBitsToFloat(i2) + f8, Math.max(f8, Float.intBitsToFloat(i2) + fIntBitsToFloat4)));
                } else if (z) {
                    long j3 = this.d;
                    mhlVar.a(0.0f, 0.0f, (int) (j3 >> 32), (int) (j3 & 4294967295L));
                }
                if (mhlVar.b()) {
                    return;
                }
            }
            ((p4f) zqoVar).i(mhlVar, false);
        }
        long j4 = this.A;
        float f9 = (int) (j4 >> 32);
        mhlVar.a += f9;
        mhlVar.c += f9;
        float f10 = (int) (j4 & 4294967295L);
        mhlVar.b += f10;
        mhlVar.d += f10;
    }

    @Override // defpackage.ckj
    public final guh K0() {
        return this;
    }
}
