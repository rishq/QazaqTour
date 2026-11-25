package defpackage;

import androidx.compose.ui.node.Owner;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bvh implements sj5, aro, jk5 {
    public static final yvt S = new yvt("Undefined intrinsics block and it is required", 1);
    public static final wuh T = new wuh();
    public static final tp6 U = new tp6(4);
    public huh A;
    public zj20 B;
    public hm5 C;
    public zuh D;
    public zuh E;
    public boolean F;
    public final xs2 G;
    public final fvh H;
    public pvh I;
    public w4n J;
    public boolean K;
    public o7l L;
    public o7l M;
    public ka1 N;
    public la1 O;
    public boolean P;
    public int Q;
    public boolean R;
    public final boolean b;
    public int c;
    public boolean d;
    public long e;
    public boolean f;
    public boolean g;
    public boolean h;
    public bvh i;
    public int j;
    public final s39 k;
    public cil l;
    public boolean m;
    public bvh n;
    public Owner o;
    public ik20 p;
    public int q;
    public boolean r;
    public boolean s;
    public whv t;
    public boolean u;
    public final cil v;
    public boolean w;
    public mok x;
    public k930 y;
    public j39 z;

    public bvh(boolean z, int i) {
        this.b = z;
        this.c = i;
        this.e = 9223372034707292159L;
        this.f = true;
        this.g = true;
        this.k = new s39((Object) new cil(new bvh[16]), (Object) new v91(this, (byte) 11), (byte) 15);
        this.v = new cil(new bvh[16]);
        this.w = true;
        this.x = S;
        this.z = evh.a;
        this.A = huh.Ltr;
        this.B = T;
        hm5.k0.getClass();
        this.C = gm5.b;
        zuh zuhVar = zuh.NotUsed;
        this.D = zuhVar;
        this.E = zuhVar;
        this.G = new xs2(this);
        this.H = new fvh(this);
        this.K = true;
        this.L = l7l.b;
    }

    public static boolean R(bvh bvhVar) {
        return bvhVar.Q(bvhVar.H.p.y0());
    }

    public static void V(bvh bvhVar, boolean z, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = (i & 2) != 0;
        boolean z3 = (i & 4) != 0;
        if (bvhVar.i == null) {
            gmg.b("Lookahead measure cannot be requested on a node that is not a part of the LookaheadScope");
        }
        Owner owner = bvhVar.o;
        if (owner == null || bvhVar.r || bvhVar.b) {
            return;
        }
        ((a41) owner).y(bvhVar, true, z, z2);
        if (z3) {
            jkj jkjVar = bvhVar.H.q;
            jkjVar.getClass();
            jkjVar.K0(z);
        }
    }

    public static void X(bvh bvhVar, boolean z, int i) {
        Owner owner;
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = (i & 2) != 0;
        boolean z3 = (i & 4) != 0;
        if (bvhVar.r || bvhVar.b || (owner = bvhVar.o) == null) {
            return;
        }
        ((a41) owner).y(bvhVar, false, z, z2);
        if (z3) {
            bvhVar.H.p.Q0(z);
        }
    }

    public static void Y(bvh bvhVar) {
        fvh fvhVar = bvhVar.H;
        if (avh.a[fvhVar.d.ordinal()] != 1) {
            bwm.w(fvhVar.d, "Unexpected state ");
            return;
        }
        if (fvhVar.e) {
            V(bvhVar, true, 6);
            return;
        }
        if (fvhVar.f) {
            bvhVar.U(true);
        }
        if (bvhVar.r()) {
            X(bvhVar, true, 6);
        } else if (bvhVar.q()) {
            bvhVar.W(true);
        }
    }

    private final String k(bvh bvhVar) {
        StringBuilder sb = new StringBuilder("Cannot insert ");
        sb.append(bvhVar);
        sb.append(" because it already has a parent or an owner. This tree: ");
        sb.append(h(0));
        sb.append(" Other tree: ");
        bvh bvhVar2 = bvhVar.n;
        sb.append(bvhVar2 != null ? bvhVar2.h(0) : null);
        return sb.toString();
    }

    public final cil A() {
        j0();
        if (this.j == 0) {
            return (cil) this.k.c;
        }
        cil cilVar = this.l;
        cilVar.getClass();
        return cilVar;
    }

    public final void B(long j, bvf bvfVar, int i, boolean z) {
        xs2 xs2Var = this.G;
        w4n w4nVar = (w4n) xs2Var.e;
        rdt rdtVar = w4n.O;
        ((w4n) xs2Var.e).n1(w4n.R, w4nVar.f1(j), bvfVar, i, z);
    }

    public final void C(int i, bvh bvhVar) {
        if (bvhVar.n != null && bvhVar.o != null) {
            gmg.b(k(bvhVar));
        }
        bvhVar.n = this;
        s39 s39Var = this.k;
        ((cil) s39Var.c).b(i, bvhVar);
        ((v91) s39Var.d).invoke();
        P();
        if (bvhVar.b) {
            this.j++;
        }
        H();
        Owner owner = this.o;
        if (owner != null) {
            bvhVar.c(owner);
        }
        if (bvhVar.H.l > 0) {
            fvh fvhVar = this.H;
            fvhVar.c(fvhVar.l + 1);
        }
        if (bvhVar.Q > 0) {
            d0(this.Q + 1);
        }
    }

    public final void D() {
        if (this.K) {
            xs2 xs2Var = this.G;
            w4n w4nVar = (smg) xs2Var.d;
            w4n w4nVar2 = ((w4n) xs2Var.e).r;
            this.J = null;
            while (!Intrinsics.f(w4nVar, w4nVar2)) {
                if ((w4nVar != null ? w4nVar.M : null) != null) {
                    this.J = w4nVar;
                    break;
                }
                w4nVar = w4nVar != null ? w4nVar.r : null;
            }
            this.K = false;
        }
        w4n w4nVar3 = this.J;
        if (w4nVar3 != null && w4nVar3.M == null) {
            throw u.y("layer was not set. This error is usually caused by operating off of the UI thread. Did you call invalidate() instead of postInvalidate()?");
        }
        if (w4nVar3 != null) {
            w4nVar3.p1();
            return;
        }
        bvh bvhVarW = w();
        if (bvhVarW != null) {
            bvhVarW.D();
            return;
        }
        Owner owner = this.o;
        if (owner != null) {
            ((a41) owner).invalidate();
        }
    }

    public final void E() {
        xs2 xs2Var = this.G;
        w4n w4nVar = (w4n) xs2Var.e;
        smg smgVar = (smg) xs2Var.d;
        while (w4nVar != smgVar) {
            w4nVar.getClass();
            uuh uuhVar = (uuh) w4nVar;
            zqo zqoVar = uuhVar.M;
            if (zqoVar != null) {
                ((p4f) zqoVar).f();
            }
            w4nVar = uuhVar.q;
        }
        zqo zqoVar2 = smgVar.M;
        if (zqoVar2 != null) {
            ((p4f) zqoVar2).f();
        }
    }

    public final void F() {
        if (this.b) {
            bvh bvhVarW = w();
            if (bvhVarW != null) {
                bvhVarW.F();
                return;
            }
            return;
        }
        if (this.i != null) {
            V(this, false, 7);
        } else {
            X(this, false, 7);
        }
    }

    public final void G() {
        if (this.u) {
            return;
        }
        if (((q4n) this.G.c).g != null || this.M != null) {
            this.s = true;
            return;
        }
        whv whvVar = this.t;
        this.u = true;
        els elsVar = new els();
        elsVar.b = new whv();
        cro snapshotObserver = ((a41) evh.a(this)).getSnapshotObserver();
        ge geVar = new ge(this, elsVar, (byte) 16);
        snapshotObserver.getClass();
        snapshotObserver.a.d(this, bro.i, geVar);
        this.u = false;
        this.t = (whv) elsVar.b;
        this.s = false;
        a41 a41Var = (a41) evh.a(this);
        ygl yglVar = a41Var.getSemanticsOwner().d;
        Object[] objArr = yglVar.a;
        int i = yglVar.b;
        for (int i2 = 0; i2 < i; i2++) {
            ((x21) objArr[i2]).g(this, whvVar);
        }
        a41Var.A();
    }

    public final void H() {
        bvh bvhVar;
        if (this.j > 0) {
            this.m = true;
        }
        if (!this.b || (bvhVar = this.n) == null) {
            return;
        }
        bvhVar.H();
    }

    public final boolean I() {
        return this.o != null;
    }

    public final boolean J() {
        return this.H.p.S0();
    }

    public final Boolean K() {
        jkj jkjVar = this.H.q;
        if (jkjVar != null) {
            return Boolean.valueOf(jkjVar.N0());
        }
        return null;
    }

    public final void L() {
        if (this.D == zuh.NotUsed) {
            g();
        }
        jkj jkjVar = this.H.q;
        jkjVar.getClass();
        jkjVar.a1();
    }

    public final void M(int i, int i2, int i3) {
        if (i == i2) {
            return;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i > i2 ? i + i4 : i;
            int i6 = i > i2 ? i2 + i4 : (i2 + i3) - 2;
            s39 s39Var = this.k;
            cil cilVar = (cil) s39Var.c;
            v91 v91Var = (v91) s39Var.d;
            Object objN = cilVar.n(i5);
            v91Var.invoke();
            ((cil) s39Var.c).b(i6, (bvh) objN);
            v91Var.invoke();
        }
        P();
        H();
        F();
    }

    public final void N(bvh bvhVar) {
        if (bvhVar.H.l > 0) {
            fvh fvhVar = this.H;
            fvhVar.c(fvhVar.l - 1);
        }
        if (this.o != null) {
            bvhVar.i();
        }
        bvhVar.n = null;
        if (bvhVar.Q > 0) {
            d0(this.Q - 1);
        }
        ((w4n) bvhVar.G.e).r = null;
        if (bvhVar.b) {
            this.j--;
            cil cilVar = (cil) bvhVar.k.c;
            Object[] objArr = cilVar.b;
            int i = cilVar.d;
            for (int i2 = 0; i2 < i; i2++) {
                ((w4n) ((bvh) objArr[i2]).G.e).r = null;
            }
        }
        H();
        P();
    }

    public final void O(w4n w4nVar) {
        Owner owner = this.o;
        bjs rectManager = owner != null ? ((a41) owner).getRectManager() : null;
        fvh fvhVar = this.H;
        boolean z = fvhVar.d != xuh.Idle || r() || q();
        if (this.h && rectManager != null) {
            if (w4nVar == ((w4n) this.G.e)) {
                this.g = true;
                if (!z) {
                    rectManager.g(this);
                }
            } else {
                this.f = true;
                cil cilVarA = A();
                Object[] objArr = cilVarA.b;
                int i = cilVarA.d;
                for (int i2 = 0; i2 < i; i2++) {
                    bvh bvhVar = (bvh) objArr[i2];
                    bvhVar.g = true;
                    if (!z) {
                        rectManager.g(bvhVar);
                    }
                }
                rectManager.e(this);
            }
        }
        fvhVar.p.f1();
    }

    public final void P() {
        if (!this.b) {
            this.w = true;
            return;
        }
        bvh bvhVarW = w();
        if (bvhVarW != null) {
            bvhVarW.P();
        }
    }

    public final boolean Q(b96 b96Var) {
        if (b96Var == null) {
            return false;
        }
        if (this.D == zuh.NotUsed) {
            d();
        }
        return this.H.p.d1(b96Var.a);
    }

    public final void S() {
        s39 s39Var = this.k;
        int i = ((cil) s39Var.c).d;
        while (true) {
            i--;
            cil cilVar = (cil) s39Var.c;
            if (-1 >= i) {
                cilVar.i();
                ((v91) s39Var.d).invoke();
                return;
            }
            N((bvh) cilVar.b[i]);
        }
    }

    public final void T(int i, int i2) {
        if (i2 < 0) {
            gmg.a("count (" + i2 + ") must be greater than 0");
        }
        int i3 = (i2 + i) - 1;
        if (i > i3) {
            return;
        }
        while (true) {
            s39 s39Var = this.k;
            N((bvh) ((cil) s39Var.c).b[i3]);
            Object objN = ((cil) s39Var.c).n(i3);
            ((v91) s39Var.d).invoke();
            if (i3 == i) {
                return;
            } else {
                i3--;
            }
        }
    }

    public final void U(boolean z) {
        Owner owner;
        if (this.b || (owner = this.o) == null) {
            return;
        }
        ((a41) owner).z(this, true, z);
    }

    public final void W(boolean z) {
        Owner owner;
        if (this.b || (owner = this.o) == null) {
            return;
        }
        ((a41) owner).z(this, false, z);
    }

    public final void Z() {
        cil cilVarA = A();
        Object[] objArr = cilVarA.b;
        int i = cilVarA.d;
        for (int i2 = 0; i2 < i; i2++) {
            bvh bvhVar = (bvh) objArr[i2];
            zuh zuhVar = bvhVar.E;
            bvhVar.D = zuhVar;
            if (zuhVar != zuh.NotUsed) {
                bvhVar.Z();
            }
        }
    }

    @Override // defpackage.sj5
    public final void a() {
        x21 x21Var;
        ik20 ik20Var = this.p;
        if (ik20Var != null) {
            ik20Var.a();
        }
        pvh pvhVar = this.I;
        if (pvhVar != null) {
            pvhVar.j(true);
        }
        this.R = true;
        n7l n7lVar = (h9y) this.G.f;
        for (n7l n7lVar2 = n7lVar; n7lVar2 != null; n7lVar2 = n7lVar2.f) {
            if (n7lVar2.o) {
                n7lVar2.X0();
            }
        }
        for (n7l n7lVar3 = n7lVar; n7lVar3 != null; n7lVar3 = n7lVar3.f) {
            if (n7lVar3.o) {
                n7lVar3.Z0();
            }
        }
        while (n7lVar != null) {
            if (n7lVar.o) {
                n7lVar.T0();
            }
            n7lVar = n7lVar.f;
        }
        if (I()) {
            this.t = null;
            this.s = false;
        }
        Owner owner = this.o;
        if (owner == null || (x21Var = ((a41) owner).O) == null) {
            return;
        }
        x21Var.d(this);
    }

    public final void a0(Throwable th) {
        hm5 hm5Var = this.C;
        bx9 bx9VarA = bm5.a();
        q2q q2qVar = (q2q) hm5Var;
        q2qVar.getClass();
        zl5 zl5Var = (zl5) hzg.N(q2qVar, bx9VarA);
        if (zl5Var == null) {
            throw th;
        }
        ((am5) zl5Var).k(this, th);
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v3, types: [n7l, w4n] */
    public final void b(o7l o7lVar) {
        boolean z;
        q4n q4nVar;
        cil cilVar;
        xs2 xs2Var;
        cil cilVar2;
        boolean z2;
        xs2 xs2Var2;
        cil cilVar3;
        boolean z3;
        ?? r7;
        ?? r3;
        y31 y31Var;
        xs2 xs2Var3 = this.G;
        byte b = 16;
        boolean zE = xs2Var3.e(16);
        n7l n7lVar = (h9y) xs2Var3.f;
        boolean zE2 = xs2Var3.e(1024);
        this.L = o7lVar;
        smg smgVar = (smg) xs2Var3.d;
        bvh bvhVar = (bvh) xs2Var3.b;
        n7l n7lVar2 = (n7l) xs2Var3.g;
        q4n q4nVar2 = (q4n) xs2Var3.c;
        if (n7lVar2 == q4nVar2) {
            gmg.b("padChain called on already padded chain");
        }
        n7l n7lVar3 = (n7l) xs2Var3.g;
        n7lVar3.f = q4nVar2;
        q4nVar2.g = n7lVar3;
        cil cilVar4 = (cil) xs2Var3.h;
        int i = cilVar4 != null ? cilVar4.d : 0;
        cil cilVar5 = (cil) xs2Var3.i;
        if (cilVar5 == null) {
            cilVar5 = new cil(new m7l[16]);
        }
        cil cilVar6 = (cil) xs2Var3.j;
        cilVar6.c(o7lVar);
        y31 y31Var2 = null;
        while (true) {
            int i2 = cilVar6.d;
            if (i2 == 0) {
                break;
            }
            o7l o7lVar2 = (o7l) cilVar6.n(i2 - 1);
            if (o7lVar2 instanceof k15) {
                k15 k15Var = (k15) o7lVar2;
                cilVar6.c(k15Var.c);
                cilVar6.c(k15Var.b);
            } else if (o7lVar2 instanceof m7l) {
                cilVar5.c(o7lVar2);
            } else {
                if (y31Var2 == null) {
                    y31Var = new y31(cilVar5, b);
                    y31Var2 = y31Var;
                } else {
                    y31Var = y31Var2;
                }
                o7lVar2.b(y31Var);
            }
        }
        int i3 = cilVar5.d;
        if (i3 == i) {
            n7l n7lVar4 = q4nVar2.g;
            xs2 xs2Var4 = xs2Var3;
            int i4 = 0;
            while (true) {
                if (n7lVar4 == null || i4 >= i) {
                    xs2Var4 = xs2Var4;
                    break;
                }
                if (cilVar4 == null) {
                    throw u.y("expected prior modifier list to be non-empty");
                }
                m7l m7lVar = (m7l) cilVar4.b[i4];
                m7l m7lVar2 = (m7l) cilVar5.b[i4];
                char c = Intrinsics.f(m7lVar, m7lVar2) ? (char) 2 : nie.p(m7lVar, m7lVar2) ? (char) 1 : (char) 0;
                if (c == 0) {
                    n7lVar4 = n7lVar4.f;
                    break;
                }
                if (c == 1) {
                    xs2.j(m7lVar, m7lVar2, n7lVar4);
                }
                n7lVar4 = n7lVar4.g;
                i4++;
                xs2Var4 = xs2Var4;
            }
            if (i4 >= i) {
                xs2Var3 = xs2Var4;
                z2 = false;
                xs2Var2 = xs2Var3;
                cilVar3 = cilVar4;
                q4nVar = q4nVar2;
                cilVar = cilVar5;
                z3 = false;
                r7 = z2;
            } else {
                if (cilVar4 == null) {
                    throw u.y("expected prior modifier list to be non-empty");
                }
                if (n7lVar4 == null) {
                    throw u.y("structuralUpdate requires a non-null tail");
                }
                boolean z4 = bvhVar.M != null;
                cil cilVar7 = cilVar4;
                cilVar = cilVar5;
                z = false;
                n7l n7lVar5 = n7lVar4;
                xs2 xs2Var5 = xs2Var4;
                xs2Var5.h(i4, cilVar7, cilVar, n7lVar5, !z4);
                q4nVar = q4nVar2;
                xs2Var = xs2Var5;
                cilVar2 = cilVar7;
                z3 = true;
                xs2Var2 = xs2Var;
                cilVar3 = cilVar2;
                r7 = z;
            }
        } else {
            z = false;
            z = false;
            z2 = false;
            o7l o7lVar3 = bvhVar.M;
            if (o7lVar3 != null && i == 0) {
                n7l n7lVarC = q4nVar2;
                for (int i5 = 0; i5 < cilVar5.d; i5++) {
                    n7lVarC = xs2.c((m7l) cilVar5.b[i5], n7lVarC);
                }
                int i6 = 0;
                for (n7l n7lVar6 = n7lVar.f; n7lVar6 != null && n7lVar6 != q4nVar2; n7lVar6 = n7lVar6.f) {
                    i6 |= n7lVar6.d;
                    n7lVar6.e = i6;
                }
                xs2Var = xs2Var3;
                cilVar2 = cilVar4;
                q4nVar = q4nVar2;
                cilVar = cilVar5;
            } else if (i3 != 0) {
                if (cilVar4 == null) {
                    cilVar4 = new cil(new m7l[16]);
                }
                cil cilVar8 = cilVar4;
                xs2 xs2Var6 = xs2Var3;
                q4nVar = q4nVar2;
                cilVar = cilVar5;
                xs2Var6.h(0, cilVar8, cilVar, q4nVar, !(o7lVar3 != null));
                xs2Var = xs2Var6;
                cilVar2 = cilVar8;
            } else {
                if (cilVar4 == null) {
                    throw u.y("expected prior modifier list to be non-empty");
                }
                n7l n7lVar7 = q4nVar2.g;
                for (int i7 = 0; n7lVar7 != null && i7 < cilVar4.d; i7++) {
                    n7lVar7 = xs2.d(n7lVar7).g;
                }
                bvh bvhVarW = bvhVar.w();
                smgVar.r = bvhVarW != null ? (smg) bvhVarW.G.d : null;
                xs2Var3.e = smgVar;
                xs2Var2 = xs2Var3;
                cilVar3 = cilVar4;
                q4nVar = q4nVar2;
                cilVar = cilVar5;
                z3 = false;
                r7 = z2;
            }
            z3 = true;
            xs2Var2 = xs2Var;
            cilVar3 = cilVar2;
            r7 = z;
        }
        xs2Var2.h = cilVar;
        if (cilVar3 != null) {
            cilVar3.i();
            r3 = cilVar3;
        } else {
            r3 = r7;
        }
        xs2Var2.i = r3;
        n7l n7lVar8 = q4nVar.g;
        if (n7lVar8 != null) {
            n7lVar = n7lVar8;
        }
        n7lVar.f = r7;
        q4nVar.g = r7;
        q4nVar.e = -1;
        q4nVar.i = r7;
        if (n7lVar == q4nVar) {
            gmg.b("trimChain did not update the head");
        }
        xs2Var2.g = n7lVar;
        if (z3) {
            xs2Var2.i();
        }
        boolean zE3 = xs2Var2.e(16);
        boolean zE4 = xs2Var2.e(1024);
        this.H.i();
        if (this.i == null && xs2Var2.e(512)) {
            f0(this);
        }
        if (zE == zE3 && zE2 == zE4) {
            return;
        }
        ((a41) evh.a(this)).getRectManager().m(this, zE4, zE3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [n7l] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [n7l] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [cil] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [cil] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v5 */
    public final void b0(hm5 hm5Var) {
        this.C = hm5Var;
        bx9 bx9Var = lm5.h;
        q2q q2qVar = (q2q) hm5Var;
        q2qVar.getClass();
        c0((j39) hzg.N(q2qVar, bx9Var));
        q2q q2qVar2 = (q2q) hm5Var;
        huh huhVar = (huh) hzg.N(q2qVar2, lm5.n);
        huh huhVar2 = this.A;
        xs2 xs2Var = this.G;
        if (huhVar2 != huhVar) {
            this.A = huhVar;
            F();
            bvh bvhVarW = w();
            if (bvhVarW != null) {
                bvhVarW.D();
            } else {
                Owner owner = this.o;
                if (owner != null) {
                    ((a41) owner).invalidate();
                }
            }
            E();
            for (n7l n7lVar = (n7l) xs2Var.g; n7lVar != null; n7lVar = n7lVar.g) {
                n7lVar.D();
            }
        }
        i0((zj20) hzg.N(q2qVar2, lm5.t));
        n7l n7lVar2 = (n7l) xs2Var.g;
        if ((n7lVar2.e & 32768) != 0) {
            while (n7lVar2 != null) {
                if ((n7lVar2.d & 32768) != 0) {
                    ?? T0 = n7lVar2;
                    ?? cilVar = 0;
                    while (T0 != 0) {
                        if (T0 instanceof fm5) {
                            n7l n7lVar3 = ((n7l) ((fm5) T0)).b;
                            if (n7lVar3.o) {
                                y4n.c(n7lVar3);
                            } else {
                                n7lVar3.k = true;
                            }
                        } else if ((T0.d & 32768) != 0 && (T0 instanceof du8)) {
                            n7l n7lVar4 = ((du8) T0).q;
                            int i = 0;
                            T0 = T0;
                            cilVar = cilVar;
                            while (n7lVar4 != null) {
                                if ((n7lVar4.d & 32768) != 0) {
                                    i++;
                                    cilVar = cilVar;
                                    if (i == 1) {
                                        T0 = n7lVar4;
                                    } else {
                                        if (cilVar == 0) {
                                            cilVar = new cil(new n7l[16]);
                                        }
                                        if (T0 != 0) {
                                            cilVar.c(T0);
                                            T0 = 0;
                                        }
                                        cilVar.c(n7lVar4);
                                    }
                                }
                                n7lVar4 = n7lVar4.g;
                                T0 = T0;
                                cilVar = cilVar;
                            }
                            if (i == 1) {
                            }
                        }
                        T0 = ln1.t0(cilVar);
                    }
                }
                if ((n7lVar2.e & 32768) == 0) {
                    return;
                } else {
                    n7lVar2 = n7lVar2.g;
                }
            }
        }
    }

    public final void c(Owner owner) {
        bvh bvhVar;
        if (this.o != null) {
            gmg.b("Cannot attach " + this + " as it already is attached.  Tree: " + h(0));
        }
        bvh bvhVar2 = this.n;
        if (bvhVar2 != null && !Intrinsics.f(bvhVar2.o, owner)) {
            StringBuilder sb = new StringBuilder("Attaching to a different owner(");
            sb.append(owner);
            sb.append(") than the parent's owner(");
            bvh bvhVarW = w();
            sb.append(bvhVarW != null ? bvhVarW.o : null);
            sb.append("). This tree: ");
            sb.append(h(0));
            sb.append(" Parent tree: ");
            bvh bvhVar3 = this.n;
            sb.append(bvhVar3 != null ? bvhVar3.h(0) : null);
            gmg.b(sb.toString());
        }
        bvh bvhVarW2 = w();
        fvh fvhVar = this.H;
        if (bvhVarW2 == null) {
            fvhVar.p.i1();
            ((a41) owner).getRectManager().g(this);
            jkj jkjVar = fvhVar.q;
            if (jkjVar != null) {
                jkjVar.T0();
            }
        }
        xs2 xs2Var = this.G;
        ((w4n) xs2Var.e).r = bvhVarW2 != null ? (smg) bvhVarW2.G.d : null;
        this.o = owner;
        this.q = (bvhVarW2 != null ? bvhVarW2.q : -1) + 1;
        o7l o7lVar = this.M;
        if (o7lVar != null) {
            b(o7lVar);
        }
        this.M = null;
        ((a41) owner).m8getLayoutNodes().i(this.c, this);
        bvh bvhVar4 = this.n;
        if (bvhVar4 == null || (bvhVar = bvhVar4.i) == null) {
            bvhVar = this.i;
        }
        f0(bvhVar);
        if (this.i == null && xs2Var.e(512)) {
            f0(this);
        }
        if (!this.R) {
            for (n7l n7lVar = (n7l) xs2Var.g; n7lVar != null; n7lVar = n7lVar.g) {
                n7lVar.S0();
            }
        }
        cil cilVar = (cil) this.k.c;
        Object[] objArr = cilVar.b;
        int i = cilVar.d;
        for (int i2 = 0; i2 < i; i2++) {
            ((bvh) objArr[i2]).c(owner);
        }
        if (!this.R) {
            xs2Var.g();
        }
        F();
        if (bvhVarW2 != null) {
            bvhVarW2.F();
        }
        ka1 ka1Var = this.N;
        if (ka1Var != null) {
            ka1Var.invoke(owner);
        }
        fvhVar.i();
        if (!this.R && xs2Var.e(8)) {
            G();
        }
        x21 x21Var = ((a41) owner).O;
        if (x21Var != null) {
            x21Var.e(this);
        }
    }

    public final void c0(j39 j39Var) {
        if (Intrinsics.f(this.z, j39Var)) {
            return;
        }
        this.z = j39Var;
        F();
        bvh bvhVarW = w();
        if (bvhVarW != null) {
            bvhVarW.D();
        } else {
            Owner owner = this.o;
            if (owner != null) {
                ((a41) owner).invalidate();
            }
        }
        E();
        for (n7l n7lVar = (n7l) this.G.g; n7lVar != null; n7lVar = n7lVar.g) {
            n7lVar.d();
        }
    }

    public final void d() {
        this.E = this.D;
        this.D = zuh.NotUsed;
        cil cilVarA = A();
        Object[] objArr = cilVarA.b;
        int i = cilVarA.d;
        for (int i2 = 0; i2 < i; i2++) {
            bvh bvhVar = (bvh) objArr[i2];
            if (bvhVar.D != zuh.NotUsed) {
                bvhVar.d();
            }
        }
    }

    public final void d0(int i) {
        bvh bvhVarW;
        bvh bvhVarW2;
        int i2 = this.Q;
        if (i2 != i) {
            if (i > 0 && i2 == 0 && (bvhVarW2 = w()) != null) {
                bvhVarW2.d0(bvhVarW2.Q + 1);
            }
            if (i == 0 && this.Q > 0 && (bvhVarW = w()) != null) {
                bvhVarW.d0(bvhVarW.Q - 1);
            }
            this.Q = i;
        }
    }

    @Override // defpackage.sj5
    public final void e() {
        bjs rectManager;
        x21 x21Var;
        bjs rectManager2;
        if (!I()) {
            gmg.a("onReuse is only expected on attached node");
        }
        ik20 ik20Var = this.p;
        if (ik20Var != null) {
            ik20Var.e();
        }
        pvh pvhVar = this.I;
        if (pvhVar != null) {
            pvhVar.j(false);
        }
        this.u = false;
        boolean z = this.R;
        xs2 xs2Var = this.G;
        if (z) {
            this.R = false;
        } else {
            n7l n7lVar = (h9y) xs2Var.f;
            for (n7l n7lVar2 = n7lVar; n7lVar2 != null; n7lVar2 = n7lVar2.f) {
                if (n7lVar2.o) {
                    n7lVar2.X0();
                }
            }
            for (n7l n7lVar3 = n7lVar; n7lVar3 != null; n7lVar3 = n7lVar3.f) {
                if (n7lVar3.o) {
                    n7lVar3.Z0();
                }
            }
            while (n7lVar != null) {
                if (n7lVar.o) {
                    n7lVar.T0();
                }
                n7lVar = n7lVar.f;
            }
        }
        int i = this.c;
        Owner owner = this.o;
        if (owner != null && (rectManager2 = ((a41) owner).getRectManager()) != null) {
            rectManager2.h(this);
        }
        this.c = yhv.a.addAndGet(1);
        Owner owner2 = this.o;
        if (owner2 != null) {
            a41 a41Var = (a41) owner2;
            a41Var.m8getLayoutNodes().g(i);
            a41Var.m8getLayoutNodes().i(this.c, this);
        }
        for (n7l n7lVar4 = (n7l) xs2Var.g; n7lVar4 != null; n7lVar4 = n7lVar4.g) {
            n7lVar4.S0();
        }
        xs2Var.g();
        if (xs2Var.e(8)) {
            G();
        }
        Y(this);
        Owner owner3 = this.o;
        if (owner3 != null && (x21Var = ((a41) owner3).O) != null) {
            x21Var.f(i, this);
        }
        Owner owner4 = this.o;
        if (owner4 == null || (rectManager = ((a41) owner4).getRectManager()) == null) {
            return;
        }
        rectManager.g(this);
    }

    @Override // defpackage.aro
    public final boolean e0() {
        return I();
    }

    @Override // defpackage.sj5
    public final void f() {
        ik20 ik20Var = this.p;
        if (ik20Var != null) {
            ik20Var.f();
        }
        pvh pvhVar = this.I;
        if (pvhVar != null) {
            pvhVar.f();
        }
        xs2 xs2Var = this.G;
        w4n w4nVar = ((smg) xs2Var.d).q;
        for (w4n w4nVar2 = (w4n) xs2Var.e; !Intrinsics.f(w4nVar2, w4nVar) && w4nVar2 != null; w4nVar2 = w4nVar2.q) {
            w4nVar2.u1();
        }
    }

    public final void f0(bvh bvhVar) {
        if (Intrinsics.f(bvhVar, this.i)) {
            return;
        }
        this.i = bvhVar;
        fvh fvhVar = this.H;
        if (bvhVar != null) {
            if (fvhVar.q == null) {
                fvhVar.q = new jkj(fvhVar);
            }
            xs2 xs2Var = this.G;
            w4n w4nVar = ((smg) xs2Var.d).q;
            for (w4n w4nVar2 = (w4n) xs2Var.e; !Intrinsics.f(w4nVar2, w4nVar) && w4nVar2 != null; w4nVar2 = w4nVar2.q) {
                w4nVar2.d1();
            }
        } else {
            fvhVar.q = null;
            fvhVar.f = false;
            fvhVar.e = false;
        }
        F();
    }

    public final void g() {
        this.E = this.D;
        this.D = zuh.NotUsed;
        cil cilVarA = A();
        Object[] objArr = cilVarA.b;
        int i = cilVarA.d;
        for (int i2 = 0; i2 < i; i2++) {
            bvh bvhVar = (bvh) objArr[i2];
            if (bvhVar.D == zuh.InLayoutBlock) {
                bvhVar.g();
            }
        }
    }

    public final void g0(mok mokVar) {
        if (Intrinsics.f(this.x, mokVar)) {
            return;
        }
        this.x = mokVar;
        k930 k930Var = this.y;
        if (k930Var != null) {
            ((nqw) ((uhl) k930Var.d)).setValue(mokVar);
        }
        F();
    }

    public final String h(int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        cil cilVarA = A();
        Object[] objArr = cilVarA.b;
        int i3 = cilVarA.d;
        for (int i4 = 0; i4 < i3; i4++) {
            sb.append(((bvh) objArr[i4]).h(i + 1));
        }
        String string = sb.toString();
        return i == 0 ? d6e.g(1, 0, string) : string;
    }

    public final void h0(o7l o7lVar) {
        if (this.b && this.L != l7l.b) {
            gmg.a("Modifiers are not supported on virtual LayoutNodes");
        }
        if (this.R) {
            gmg.a("modifier is updated when deactivated");
        }
        if (!I()) {
            this.M = o7lVar;
            return;
        }
        b(o7lVar);
        if (this.s) {
            G();
        }
    }

    public final void i() {
        fz fzVarA;
        Owner owner = this.o;
        if (owner == null) {
            StringBuilder sb = new StringBuilder("Cannot detach node that is already detached!  Tree: ");
            bvh bvhVarW = w();
            sb.append(bvhVarW != null ? bvhVarW.h(0) : null);
            gmg.c(sb.toString());
            lr6.f();
            return;
        }
        bvh bvhVarW2 = w();
        fvh fvhVar = this.H;
        if (bvhVarW2 != null) {
            bvhVarW2.D();
            bvhVarW2.F();
            lok lokVar = fvhVar.p;
            zuh zuhVar = zuh.NotUsed;
            lokVar.h1(zuhVar);
            jkj jkjVar = fvhVar.q;
            if (jkjVar != null) {
                jkjVar.c1(zuhVar);
            }
        }
        fz fzVarA2 = fvhVar.p.a();
        fzVarA2.b = true;
        fzVarA2.c = false;
        fzVarA2.e = false;
        fzVarA2.d = false;
        fzVarA2.f = false;
        fzVarA2.g = false;
        fzVarA2.h = null;
        jkj jkjVar2 = fvhVar.q;
        if (jkjVar2 != null && (fzVarA = jkjVar2.a()) != null) {
            fzVarA.b = true;
            fzVarA.c = false;
            fzVarA.e = false;
            fzVarA.d = false;
            fzVarA.f = false;
            fzVarA.g = false;
            fzVarA.h = null;
        }
        xs2 xs2Var = this.G;
        n7l n7lVar = (h9y) xs2Var.f;
        w4n w4nVar = ((smg) xs2Var.d).q;
        for (w4n w4nVar2 = (w4n) xs2Var.e; !Intrinsics.f(w4nVar2, w4nVar) && w4nVar2 != null; w4nVar2 = w4nVar2.q) {
            w4nVar2.A1();
            if (w4nVar2.p.J()) {
                w4nVar2.v1();
            }
        }
        la1 la1Var = this.O;
        if (la1Var != null) {
            la1Var.invoke(owner);
        }
        for (n7l n7lVar2 = n7lVar; n7lVar2 != null; n7lVar2 = n7lVar2.f) {
            if (n7lVar2.o) {
                n7lVar2.Z0();
            }
        }
        this.r = true;
        cil cilVar = (cil) this.k.c;
        Object[] objArr = cilVar.b;
        int i = cilVar.d;
        for (int i2 = 0; i2 < i; i2++) {
            ((bvh) objArr[i2]).i();
        }
        Unit unit = Unit.a;
        this.r = false;
        while (n7lVar != null) {
            if (n7lVar.o) {
                n7lVar.T0();
            }
            n7lVar = n7lVar.f;
        }
        a41 a41Var = (a41) owner;
        a41Var.m8getLayoutNodes().g(this.c);
        c78 c78Var = a41Var.i1;
        rt60 rt60Var = (rt60) c78Var.e;
        ((un8) rt60Var.b).M(this);
        ((un8) rt60Var.c).M(this);
        ((un8) rt60Var.d).M(this);
        ((cil) ((fzq) c78Var.f).c).l(this);
        a41Var.P = true;
        x21 x21Var = a41Var.O;
        if (x21Var != null) {
            x21Var.b(this);
        }
        a41Var.getRectManager().h(this);
        this.o = null;
        f0(null);
        this.q = 0;
        fvhVar.p.Z0();
        jkj jkjVar3 = fvhVar.q;
        if (jkjVar3 != null) {
            jkjVar3.V0();
        }
        if (xs2Var.e(8)) {
            whv whvVar = this.t;
            this.t = null;
            this.s = false;
            ygl yglVar = a41Var.getSemanticsOwner().d;
            Object[] objArr2 = yglVar.a;
            int i3 = yglVar.b;
            for (int i4 = 0; i4 < i3; i4++) {
                ((x21) objArr2[i4]).g(this, whvVar);
            }
            a41Var.A();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [n7l] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [n7l] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [cil] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [cil] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v4 */
    public final void i0(zj20 zj20Var) {
        if (Intrinsics.f(this.B, zj20Var)) {
            return;
        }
        this.B = zj20Var;
        n7l n7lVar = (n7l) this.G.g;
        if ((n7lVar.e & 16) != 0) {
            while (n7lVar != null) {
                if ((n7lVar.d & 16) != 0) {
                    ?? T0 = n7lVar;
                    ?? cilVar = 0;
                    while (T0 != 0) {
                        if (T0 instanceof vsq) {
                            ((vsq) T0).M0();
                        } else if ((T0.d & 16) != 0 && (T0 instanceof du8)) {
                            n7l n7lVar2 = ((du8) T0).q;
                            int i = 0;
                            T0 = T0;
                            cilVar = cilVar;
                            while (n7lVar2 != null) {
                                if ((n7lVar2.d & 16) != 0) {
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
                if ((n7lVar.e & 16) == 0) {
                    return;
                } else {
                    n7lVar = n7lVar.g;
                }
            }
        }
    }

    public final void j(k74 k74Var, m4f m4fVar) {
        try {
            ((w4n) this.G.e).b1(k74Var, m4fVar);
            Unit unit = Unit.a;
        } catch (Throwable th) {
            a0(th);
            throw null;
        }
    }

    public final void j0() {
        if (this.j <= 0 || !this.m) {
            return;
        }
        this.m = false;
        cil cilVar = this.l;
        if (cilVar == null) {
            cilVar = new cil(new bvh[16]);
            this.l = cilVar;
        }
        cilVar.i();
        cil cilVar2 = (cil) this.k.c;
        Object[] objArr = cilVar2.b;
        int i = cilVar2.d;
        for (int i2 = 0; i2 < i; i2++) {
            bvh bvhVar = (bvh) objArr[i2];
            if (bvhVar.b) {
                cilVar.d(cilVar.d, bvhVar.A());
            } else {
                cilVar.c(bvhVar);
            }
        }
        fvh fvhVar = this.H;
        fvhVar.p.g1();
        jkj jkjVar = fvhVar.q;
        if (jkjVar != null) {
            jkjVar.b1();
        }
    }

    public final void l() {
        if (this.i != null) {
            V(this, false, 5);
        } else {
            X(this, false, 5);
        }
        b96 b96VarY0 = this.H.p.y0();
        Owner owner = this.o;
        if (b96VarY0 == null) {
            if (owner != null) {
                ((a41) owner).t(true);
            }
        } else if (owner != null) {
            ((a41) owner).u(this, b96VarY0.a);
        }
    }

    public final List m() {
        jkj jkjVar = this.H.q;
        jkjVar.getClass();
        return jkjVar.s0();
    }

    public final List n() {
        return this.H.p.v0();
    }

    public final List o() {
        return A().h();
    }

    public final List p() {
        return ((cil) this.k.c).h();
    }

    public final boolean q() {
        return this.H.p.F0();
    }

    public final boolean r() {
        return this.H.p.K0();
    }

    public final zuh s() {
        return this.H.p.M0();
    }

    public final zuh t() {
        zuh zuhVarA0;
        jkj jkjVar = this.H.q;
        return (jkjVar == null || (zuhVarA0 = jkjVar.A0()) == null) ? zuh.NotUsed : zuhVarA0;
    }

    public final String toString() {
        return doj.N(this) + " children: " + ((ail) o()).b.d + " measurePolicy: " + this.x + " deactivated: " + this.R;
    }

    public final List u() {
        xs2 xs2Var = this.G;
        cil cilVar = (cil) xs2Var.h;
        if (cilVar == null) {
            return y9a.b;
        }
        cil cilVar2 = new cil(new t7l[cilVar.d]);
        n7l n7lVar = (n7l) xs2Var.g;
        int i = 0;
        while (n7lVar != null) {
            h9y h9yVar = (h9y) xs2Var.f;
            if (n7lVar == h9yVar) {
                break;
            }
            w4n w4nVar = n7lVar.i;
            zqo zqoVar = null;
            if (w4nVar == null) {
                k530.l("getModifierInfo called on node with no coordinator");
                return null;
            }
            zqo zqoVar2 = w4nVar.M;
            zqo zqoVar3 = ((smg) xs2Var.d).M;
            n7l n7lVar2 = n7lVar.g;
            if (n7lVar2 == h9yVar && w4nVar != n7lVar2.i) {
                zqoVar = zqoVar3;
            }
            if (zqoVar2 == null) {
                zqoVar2 = zqoVar;
            }
            cilVar2.c(new t7l((o7l) cilVar.b[i], w4nVar, zqoVar2));
            n7lVar = n7lVar.g;
            i++;
        }
        return cilVar2.h();
    }

    public final k930 v() {
        k930 k930Var = this.y;
        if (k930Var != null) {
            return k930Var;
        }
        k930 k930Var2 = new k930(this, this.x);
        this.y = k930Var2;
        return k930Var2;
    }

    public final bvh w() {
        bvh bvhVar = this.n;
        while (bvhVar != null && bvhVar.b) {
            bvhVar = bvhVar.n;
        }
        return bvhVar;
    }

    public final int x() {
        return this.H.p.J();
    }

    public final whv y() {
        if (I() && !this.R && this.G.e(8)) {
            return this.t;
        }
        return null;
    }

    public final cil z() {
        boolean z = this.w;
        cil cilVar = this.v;
        if (z) {
            cilVar.i();
            cilVar.d(cilVar.d, A());
            Arrays.sort(cilVar.b, 0, cilVar.d, U);
            this.w = false;
        }
        return cilVar;
    }

    public bvh(int i) {
        this((i & 1) == 0, yhv.a.addAndGet(1));
    }
}
