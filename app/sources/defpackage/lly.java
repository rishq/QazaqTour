package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.classic.Level;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lly {
    public final dyg A;
    public boolean B;
    public final qa10 a;
    public e2o b = vb20.a;
    public Function1 c = new ftu(23);
    public x5i d;
    public final uhl e;
    public np20 f;
    public Function0 g;
    public tq4 h;
    public to6 i;
    public pfq j;
    public kif k;
    public vmd l;
    public final uhl m;
    public final uhl n;
    public long o;
    public tny p;
    public long q;
    public final uhl r;
    public final uhl s;
    public int t;
    public vly u;
    public egw v;
    public tny w;
    public final uhl x;
    public final zxm y;
    public final jly z;

    public lly(qa10 qa10Var) {
        this.a = qa10Var;
        vly vlyVar = new vly(7, 0L, (String) null);
        vlf vlfVar = vlf.t;
        this.e = b.d(vlyVar, vlfVar);
        this.f = ofj.A;
        Boolean bool = Boolean.TRUE;
        this.m = b.d(bool, vlfVar);
        this.n = b.d(bool, vlfVar);
        this.o = 0L;
        this.q = 0L;
        this.r = b.d(null, vlfVar);
        this.s = b.d(null, vlfVar);
        this.t = -1;
        this.u = new vly(7, 0L, (String) null);
        this.x = b.d(Boolean.FALSE, vlfVar);
        this.y = new zxm((byte) 27);
        this.z = new jly(this);
        this.A = new dyg(this);
    }

    public static vly b(vf1 vf1Var, long j) {
        return new vly(vf1Var, j, (tny) null);
    }

    public final y1x a(boolean z) {
        to6 to6Var = this.i;
        Continuation continuation = null;
        if (to6Var != null) {
            return ln1.f0(to6Var, null, yo6.UNDISPATCHED, new a10((Object) this, z, continuation, (byte) 19), 1);
        }
        return null;
    }

    public final void c() {
        to6 to6Var = this.i;
        if (to6Var != null) {
            ln1.f0(to6Var, null, yo6.UNDISPATCHED, new egt(this, null, (byte) 28), 1);
        }
    }

    public final void d(z1o z1oVar) {
        if (!tny.c(l().b)) {
            x5i x5iVar = this.d;
            fny fnyVarH = x5iVar != null ? x5iVar.h() : null;
            int iE = (z1oVar == null || fnyVarH == null) ? tny.e(l().b) : this.b.d(fnyVarH.b(z1oVar.a, true));
            vly vlyVarA = vly.a(l(), null, uny.a(iE, iE), 5);
            this.c.invoke(vlyVarA);
            this.w = new tny(vlyVarA.b);
        }
        r((z1oVar == null || l().a.c.length() <= 0) ? rhf.None : rhf.Cursor);
        u(false);
    }

    public final void e(boolean z) {
        vmd vmdVar;
        x5i x5iVar = this.d;
        if (x5iVar != null && !x5iVar.c() && (vmdVar = this.l) != null) {
            vmd.a(vmdVar);
        }
        this.u = l();
        u(z);
        r(rhf.Selection);
    }

    public final Pair f() {
        String str;
        tny tnyVar;
        vf1 vf1VarK = k();
        if (vf1VarK == null || (str = vf1VarK.c) == null || (tnyVar = this.w) == null) {
            return null;
        }
        long j = tnyVar.a;
        return new Pair(str, new tny(uny.a(this.b.e((int) (j >> 32)), this.b.e((int) (j & 4294967295L)))));
    }

    public final z1o g() {
        return (z1o) ((nqw) this.s).getValue();
    }

    public final boolean h() {
        return ((Boolean) ((nqw) this.m).getValue()).booleanValue();
    }

    public final boolean i() {
        return ((Boolean) ((nqw) this.n).getValue()).booleanValue();
    }

    public final long j(boolean z) {
        fny fnyVarH;
        long j;
        x5i x5iVar = this.d;
        if (x5iVar == null || (fnyVarH = x5iVar.h()) == null) {
            return 9205357640488583168L;
        }
        eny enyVar = fnyVarH.a;
        vf1 vf1VarK = k();
        if (vf1VarK == null) {
            return 9205357640488583168L;
        }
        if (!Intrinsics.f(vf1VarK.c, enyVar.a.a.c)) {
            return 9205357640488583168L;
        }
        vly vlyVarL = l();
        if (z) {
            long j2 = vlyVarL.b;
            int i = tny.c;
            j = j2 >> 32;
        } else {
            long j3 = vlyVarL.b;
            int i2 = tny.c;
            j = j3 & 4294967295L;
        }
        return s9j.C(enyVar, this.b.e((int) j), z, tny.g(l().b));
    }

    public final vf1 k() {
        x5i x5iVar = this.d;
        if (x5iVar != null) {
            return x5iVar.q().a;
        }
        return null;
    }

    public final vly l() {
        return (vly) ((nqw) this.e).getValue();
    }

    public final void m() {
        this.y.F();
    }

    public final void n(tny tnyVar) {
        vf1 vf1VarK;
        String str;
        to6 to6Var;
        if (tnyVar == null) {
            return;
        }
        long j = tnyVar.a;
        pfq pfqVar = this.j;
        if (pfqVar == null || (vf1VarK = k()) == null || (str = vf1VarK.c) == null) {
            return;
        }
        e2o e2oVar = this.b;
        long jA = uny.a(e2oVar.e((int) (j >> 32)), e2oVar.e((int) (j & 4294967295L)));
        if (str.length() <= 0 || tny.c(jA) || (to6Var = this.i) == null) {
            return;
        }
        ln1.f0(to6Var, null, null, new pb6(pfqVar, str, jA, tnyVar, this, e2oVar, null), 3);
    }

    public final void o() {
        to6 to6Var = this.i;
        if (to6Var != null) {
            ln1.f0(to6Var, null, yo6.UNDISPATCHED, new gly(this, null, (byte) 1), 1);
        }
    }

    public final void p(z1o z1oVar) {
        ((nqw) this.s).setValue(z1oVar);
    }

    public final void q(ehf ehfVar) {
        ((nqw) this.r).setValue(ehfVar);
    }

    public final void r(rhf rhfVar) {
        x5i x5iVar = this.d;
        if (x5iVar != null) {
            if (x5iVar.b() == rhfVar) {
                x5iVar = null;
            }
            if (x5iVar != null) {
                x5iVar.v(rhfVar);
            }
        }
    }

    public final void s() {
        x5i x5iVar;
        wpw wpwVarV = eo1.v();
        Function1 function1E = wpwVarV != null ? wpwVarV.e() : null;
        wpw wpwVarC = eo1.C(wpwVarV);
        try {
            if (i() && ((x5iVar = this.d) == null || x5iVar.s())) {
                Unit unit = Unit.a;
                eo1.H(wpwVarV, wpwVarC, function1E);
                this.y.R();
                return;
            }
            eo1.H(wpwVarV, wpwVarC, function1E);
        } catch (Throwable th) {
            eo1.H(wpwVarV, wpwVarC, function1E);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(yk6 yk6Var) {
        kly klyVar;
        if (yk6Var instanceof kly) {
            klyVar = (kly) yk6Var;
            int i = klyVar.k;
            if ((i & Level.ALL_INT) != 0) {
                klyVar.k = i - Level.ALL_INT;
            } else {
                klyVar = new kly(this, yk6Var);
            }
        } else {
            klyVar = new kly(this, yk6Var);
        }
        Object objValueOf = klyVar.i;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = klyVar.k;
        if (i2 == 0) {
            hzg.W(objValueOf);
            tq4 tq4Var = this.h;
            if (tq4Var != null) {
                klyVar.h = this;
                klyVar.k = 1;
                objValueOf = Boolean.valueOf(uwm.C(tq4Var));
                if (objValueOf == obj) {
                    return obj;
                }
            }
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = klyVar.h;
        hzg.W(objValueOf);
        Boolean bool = (Boolean) objValueOf;
        bool.getClass();
        ((nqw) this.x).setValue(bool);
        return Unit.a;
    }

    public final void u(boolean z) {
        x5i x5iVar = this.d;
        if (x5iVar != null) {
            x5iVar.A(z);
        }
        if (z) {
            s();
        } else {
            m();
        }
    }

    public final long v(vly vlyVar, long j, boolean z, boolean z2, mfv mfvVar, boolean z3, lif lifVar) {
        fny fnyVarH;
        char c;
        kif kifVar;
        x5i x5iVar = this.d;
        if (x5iVar == null || (fnyVarH = x5iVar.h()) == null) {
            return tny.b;
        }
        e2o e2oVar = this.b;
        long j2 = vlyVar.b;
        vf1 vf1Var = vlyVar.a;
        int i = tny.c;
        long jA = uny.a(e2oVar.e((int) (j2 >> 32)), this.b.e((int) (j2 & 4294967295L)));
        boolean z4 = false;
        int iB = fnyVarH.b(j, false);
        int i2 = (z2 || z) ? iB : (int) (jA >> 32);
        int i3 = (!z2 || z) ? iB : (int) (jA & 4294967295L);
        egw egwVar = this.v;
        int i4 = -1;
        if (z || egwVar == null) {
            c = ' ';
        } else {
            c = ' ';
            int i5 = this.t;
            if (i5 != -1) {
                i4 = i5;
            }
        }
        egw egwVarP = shj.P(fnyVarH.a, i2, i3, i4, jA, z, z2);
        if (egwVarP.k(egwVar)) {
            this.v = egwVarP;
            this.t = iB;
            lfv lfvVarA = mfvVar.a(egwVarP);
            long jA2 = uny.a(this.b.d(lfvVarA.d().a()), this.b.d(lfvVarA.b().a()));
            if (!tny.b(jA2, j2)) {
                boolean z5 = tny.g(jA2) != tny.g(j2) && tny.b(uny.a((int) (4294967295L & jA2), (int) (jA2 >> c)), j2);
                boolean z6 = tny.c(jA2) && tny.c(j2);
                if (z3 && vf1Var.c.length() > 0 && !z5 && !z6 && lifVar != null && (kifVar = this.k) != null) {
                    ((dfq) kifVar).a(lifVar.c());
                }
                this.c.invoke(b(vf1Var, jA2));
                this.w = new tny(jA2);
                if (!z3) {
                    u(!tny.c(jA2));
                }
                x5i x5iVar2 = this.d;
                if (x5iVar2 != null) {
                    x5iVar2.w(z3);
                }
                x5i x5iVar3 = this.d;
                if (x5iVar3 != null) {
                    x5iVar3.C(!tny.c(jA2) && ga20.g(this, true));
                }
                x5i x5iVar4 = this.d;
                if (x5iVar4 != null) {
                    x5iVar4.B(!tny.c(jA2) && ga20.g(this, false));
                }
                x5i x5iVar5 = this.d;
                if (x5iVar5 != null) {
                    if (tny.c(jA2) && ga20.g(this, true)) {
                        z4 = true;
                    }
                    x5iVar5.z(z4);
                }
                return jA2;
            }
        }
        return j2;
    }
}
