package defpackage;

import android.view.KeyEvent;
import androidx.compose.foundation.b;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class v1 extends du8 implements vsq, ohh, zhv, fr00, fm5, ozn, jjg, ike {
    public static final fb20 L = new fb20(22);
    public nke A;
    public wt8 B;
    public c4r C;
    public q1g D;
    public final qgl E = ajj.a();
    public long F = 0;
    public c4r G;
    public lgl H;
    public boolean I;
    public y1x J;
    public final fb20 K;
    public lgl r;
    public xig s;
    public boolean t;
    public String u;
    public put v;
    public boolean w;
    public Function0 x;
    public final mnd y;
    public xig z;

    public v1(lgl lglVar, xig xigVar, boolean z, boolean z2, String str, put putVar, Function0 function0) {
        this.r = lglVar;
        this.s = xigVar;
        this.t = z;
        this.u = str;
        this.v = putVar;
        this.w = z2;
        this.x = function0;
        this.y = new mnd(lglVar, 0, new z0(this));
        lgl lglVar2 = this.r;
        this.H = lglVar2;
        this.I = lglVar2 == null;
        this.K = L;
    }

    @Override // defpackage.ozn
    public final void M() {
        if (this.t) {
            isg.N(this, new n1(this, (byte) 0));
        }
    }

    @Override // defpackage.zhv
    public final boolean N0() {
        return true;
    }

    @Override // defpackage.n7l
    public final boolean R0() {
        return false;
    }

    @Override // defpackage.zhv
    public final void T(miv mivVar) {
        put putVar = this.v;
        if (putVar != null) {
            jiv.k(mivVar, putVar.a);
        }
        jiv.c(mivVar, this.u, new n1(this, (byte) 1));
        if (this.w) {
            this.y.T(mivVar);
        } else {
            mivVar.d(hiv.j, Unit.a);
        }
        f1(mivVar);
    }

    @Override // defpackage.n7l
    public final void U0() {
        M();
        if (!this.I) {
            m1();
        }
        if (this.w) {
            c1(this.y);
        }
    }

    @Override // defpackage.n7l
    public final void V0() {
        g1();
        if (this.H == null) {
            this.r = null;
        }
        wt8 wt8Var = this.B;
        if (wt8Var != null) {
            d1(wt8Var);
        }
        this.B = null;
        nke nkeVar = this.A;
        if (nkeVar != null) {
            d1(nkeVar);
        }
        this.A = null;
    }

    @Override // defpackage.ohh
    public final boolean X(KeyEvent keyEvent) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0073 A[LOOP:0: B:16:0x0037->B:26:0x0073, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0076 A[EDGE_INSN: B:30:0x0076->B:27:0x0076 BREAK  A[LOOP:0: B:16:0x0037->B:26:0x0073], SYNTHETIC] */
    public final void g1() {
        lgl lglVar = this.r;
        qgl qglVar = this.E;
        if (lglVar != null) {
            c4r c4rVar = this.C;
            if (c4rVar != null) {
                lglVar.b(new b4r(c4rVar));
            }
            c4r c4rVar2 = this.G;
            if (c4rVar2 != null) {
                lglVar.b(new b4r(c4rVar2));
            }
            q1g q1gVar = this.D;
            if (q1gVar != null) {
                lglVar.b(new r1g(q1gVar));
            }
            Object[] objArr = qglVar.c;
            long[] jArr = qglVar.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i != length) {
                            break;
                            break;
                        }
                        i++;
                    } else {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                lglVar.b(new b4r((c4r) objArr[(i << 3) + i3]));
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        } else if (i != length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
        }
        this.C = null;
        this.G = null;
        this.D = null;
        qglVar.a();
    }

    public final long h1(long j) {
        long jL0 = ln1.y0(this).z.L0(((zj20) yg8.u(this, lm5.t)).e());
        float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (jL0 >> 32)) - ((int) (j >> 32))) / 2.0f;
        return (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jL0 & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32);
    }

    @Override // defpackage.fr00
    public final Object i() {
        return this.K;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x007f A[RETURN] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.ohh
    public final boolean i0(KeyEvent keyEvent) {
        boolean z;
        m1();
        long jG = ta20.G(keyEvent);
        boolean z2 = this.w;
        byte b = 3;
        Continuation continuation = null;
        qgl qglVar = this.E;
        if (z2) {
            byte b2 = 2;
            if (pjf.C(ta20.L(keyEvent), 2) && b.f(keyEvent)) {
                if (qglVar.b(jG)) {
                    z = false;
                } else {
                    c4r c4rVar = new c4r(this.F);
                    qglVar.h(jG, c4rVar);
                    if (this.r != null) {
                        ln1.f0(Q0(), null, null, new t1(this, c4rVar, continuation, b2), 3);
                    }
                    z = true;
                }
                if (o1(keyEvent) || z) {
                    return true;
                }
                return false;
            }
        }
        if (this.w && pjf.C(ta20.L(keyEvent), 1) && b.f(keyEvent)) {
            c4r c4rVar2 = (c4r) qglVar.g(jG);
            if (c4rVar2 != null) {
                if (this.r != null) {
                    ln1.f0(Q0(), null, null, new t1(this, c4rVar2, continuation, b), 3);
                }
                p1(keyEvent);
            }
            if (c4rVar2 != null) {
                return true;
            }
        }
        return false;
    }

    public final void i1(boolean z) {
        lgl lglVar = this.r;
        if (lglVar != null) {
            y1x y1xVar = this.J;
            Continuation continuation = null;
            if (y1xVar == null || !y1xVar.isActive()) {
                c4r c4rVar = z ? this.G : this.C;
                if (c4rVar != null) {
                    b4r b4rVar = new b4r(c4rVar);
                    m7h m7hVar = (m7h) ((mj6) Q0()).b.get(hct.j);
                    ln1.f0(Q0(), null, null, new p1((Object) lglVar, (Object) b4rVar, (Object) (m7hVar != null ? m7hVar.m(new o1(lglVar, b4rVar, (byte) 0)) : null), continuation, (byte) 0), 3);
                }
            } else {
                y1x y1xVar2 = this.J;
                if (y1xVar2 != null) {
                    y1xVar2.a(null);
                }
            }
            if (z) {
                this.G = null;
            } else {
                this.C = null;
            }
        }
    }

    public final void j1(long j, boolean z) {
        lgl lglVar = this.r;
        if (lglVar != null) {
            y1x y1xVar = this.J;
            if (y1xVar == null || !y1xVar.isActive()) {
                c4r c4rVar = z ? this.G : this.C;
                if (c4rVar != null) {
                    ln1.f0(Q0(), null, null, new r1(c4rVar, lglVar, null), 3);
                }
            } else {
                y1xVar.a(null);
                ln1.f0(Q0(), null, null, new q1((Object) y1xVar, j, (Object) lglVar, (Continuation) null, (byte) 0), 3);
            }
            if (z) {
                this.G = null;
            } else {
                this.C = null;
            }
        }
    }

    public final void k1(cjg cjgVar) {
        lgl lglVar = this.r;
        if (lglVar != null) {
            c4r c4rVar = new c4r(cjgVar.b());
            zks zksVar = new zks();
            byte b = 1;
            e250.T(this, new nb4(cjgVar, zksVar, b));
            Continuation continuation = null;
            if (zksVar.b || dq4.a(this)) {
                this.J = ln1.f0(Q0(), null, null, new s1(lglVar, c4rVar, this, continuation, (byte) 0), 3);
            } else {
                this.G = c4rVar;
                ln1.f0(Q0(), null, null, new r1(lglVar, c4rVar, continuation, b), 3);
            }
        }
    }

    public final void l1(ssq ssqVar) {
        lgl lglVar = this.r;
        if (lglVar != null) {
            c4r c4rVar = new c4r(ssqVar.c);
            zks zksVar = new zks();
            byte b = 2;
            e250.T(this, new nb4(ssqVar, zksVar, b));
            Continuation continuation = null;
            if (zksVar.b || dq4.a(this)) {
                this.J = ln1.f0(Q0(), null, null, new s1(lglVar, c4rVar, this, continuation, (byte) 1), 3);
            } else {
                this.C = c4rVar;
                ln1.f0(Q0(), null, null, new r1(lglVar, c4rVar, continuation, b), 3);
            }
        }
    }

    public void m0() {
        q1g q1gVar;
        lgl lglVar = this.r;
        if (lglVar != null && (q1gVar = this.D) != null) {
            lglVar.b(new r1g(q1gVar));
        }
        this.D = null;
    }

    public final void m1() {
        if (this.B != null) {
            return;
        }
        xig xigVar = this.t ? this.z : this.s;
        if (xigVar != null) {
            lgl lglVar = this.r;
            if (lglVar == null) {
                lglVar = new lgl();
                this.r = lglVar;
            }
            this.y.g1(lglVar);
            lgl lglVar2 = this.r;
            lglVar2.getClass();
            wt8 wt8VarA = xigVar.a(lglVar2);
            c1(wt8VarA);
            this.B = wt8VarA;
        }
    }

    public boolean o1(KeyEvent keyEvent) {
        return false;
    }

    public void p1(KeyEvent keyEvent) {
        this.x.invoke();
    }

    public final void q1(lgl lglVar, xig xigVar, boolean z, boolean z2, String str, put putVar, Function0 function0) {
        boolean z3;
        boolean z4;
        wt8 wt8Var;
        boolean z5 = true;
        if (Intrinsics.f(this.H, lglVar)) {
            z3 = false;
        } else {
            g1();
            this.H = lglVar;
            this.r = lglVar;
            z3 = true;
        }
        if (!Intrinsics.f(this.s, xigVar)) {
            this.s = xigVar;
            z3 = true;
        }
        if (this.t != z) {
            this.t = z;
            if (z) {
                M();
            }
            z3 = true;
        }
        boolean z6 = this.w;
        mnd mndVar = this.y;
        if (z6 != z2) {
            if (z2) {
                c1(mndVar);
            } else {
                d1(mndVar);
                g1();
            }
            cn3.a0(this);
            this.w = z2;
        }
        if (!Intrinsics.f(this.u, str)) {
            this.u = str;
            cn3.a0(this);
        }
        if (!Intrinsics.f(this.v, putVar)) {
            this.v = putVar;
            cn3.a0(this);
        }
        this.x = function0;
        boolean z7 = this.I;
        lgl lglVar2 = this.H;
        if (z7 == (lglVar2 == null)) {
            z5 = z3;
            z4 = z7;
        } else {
            z4 = lglVar2 == null;
            this.I = z4;
            if (z4 || this.B != null) {
                z7 = z4;
                z5 = z3;
                z4 = z7;
            }
        }
        if (z5 && ((wt8Var = this.B) != null || !z4)) {
            if (wt8Var != null) {
                d1(wt8Var);
            }
            this.B = null;
            m1();
        }
        mndVar.g1(this.r);
    }

    public void s(msq msqVar, nsq nsqVar, long j) {
        long j2 = (((j << 32) >> 33) & 4294967295L) | ((j >> 33) << 32);
        this.F = (((long) Float.floatToRawIntBits((int) (j2 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (j2 >> 32)) << 32);
        m1();
        if (this.w) {
            if (this.A == null) {
                nke nkeVarK = e250.K(this);
                c1(nkeVarK);
                this.A = nkeVarK;
            }
            if (nsqVar == nsq.Main) {
                int i = msqVar.f;
                Continuation continuation = null;
                if (i == 4) {
                    ln1.f0(Q0(), null, null, new u1(this, continuation, (byte) 0), 3);
                } else if (i == 5) {
                    ln1.f0(Q0(), null, null, new u1(this, continuation, (byte) 1), 3);
                }
            }
        }
    }

    public void n1() {
    }

    public void f1(miv mivVar) {
    }
}
