package defpackage;

import android.os.Build;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.EdgeEffect;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nzu extends yq9 implements ohh, zhv {
    public t51 K;
    public nbd L;
    public final qvm M;
    public final cn8 N;
    public final uzu O;
    public final jzu P;
    public final gnd Q;
    public final rb6 R;
    public sau S;
    public lzu T;
    public bcl U;
    public jfz V;

    public nzu(t51 t51Var, rl3 rl3Var, nbd nbdVar, lgl lglVar, lbo lboVar, ozu ozuVar, boolean z, boolean z2) {
        super(hzu.a, z, lglVar, lboVar);
        this.K = t51Var;
        this.L = nbdVar;
        qvm qvmVar = new qvm();
        this.M = qvmVar;
        cn8 cn8VarE = uhj.E();
        this.N = cn8VarE;
        t51 t51Var2 = this.K;
        nbd nbdVar2 = this.L;
        uzu uzuVar = new uzu(ozuVar, t51Var2, nbdVar2 == null ? cn8VarE : nbdVar2, lboVar, z2, qvmVar, this, new kzu(this, (byte) 0));
        this.O = uzuVar;
        jzu jzuVar = new jzu(uzuVar, z);
        this.P = jzuVar;
        gnd gndVar = new gnd(2, null, 10);
        c1(gndVar);
        this.Q = gndVar;
        rb6 rb6Var = new rb6(lboVar, uzuVar, z2, rl3Var, new kzu(this, (byte) 1));
        c1(rb6Var);
        this.R = rb6Var;
        c1(new vvm(jzuVar, qvmVar));
        ol3 ol3Var = new ol3();
        ol3Var.p = rb6Var;
        c1(ol3Var);
    }

    public final void A1(t51 t51Var, rl3 rl3Var, nbd nbdVar, lgl lglVar, lbo lboVar, ozu ozuVar, boolean z, boolean z2) {
        boolean z3;
        boolean z4 = true;
        boolean z5 = false;
        if (i1() != z) {
            this.P.c = z;
            z3 = true;
        } else {
            z3 = false;
        }
        nbd nbdVar2 = nbdVar == null ? this.N : nbdVar;
        uzu uzuVar = this.O;
        if (!Intrinsics.f(uzuVar.a, ozuVar)) {
            uzuVar.a = ozuVar;
            z5 = true;
        }
        uzuVar.b = t51Var;
        lbo lboVar2 = uzuVar.d;
        if (lboVar2 != lboVar) {
            uzuVar.d = lboVar;
            lboVar2 = lboVar;
            z5 = true;
        }
        if (uzuVar.e != z2) {
            uzuVar.e = z2;
        } else {
            z4 = z5;
        }
        uzuVar.c = nbdVar2;
        uzuVar.f = this.M;
        rb6 rb6Var = this.R;
        rb6Var.p = lboVar;
        rb6Var.r = z2;
        rb6Var.s = rl3Var;
        this.K = t51Var;
        this.L = nbdVar;
        ftu ftuVar = hzu.a;
        lbo lboVar3 = lbo.Vertical;
        if (lboVar2 != lboVar3) {
            lboVar3 = lbo.Horizontal;
        }
        z1(ftuVar, z, lglVar, lboVar3, z4);
        if (z3) {
            this.S = null;
            this.T = null;
            cn3.a0(this);
        }
    }

    @Override // defpackage.n7l
    public final boolean R0() {
        return false;
    }

    @Override // defpackage.zhv
    public final void T(miv mivVar) {
        if (i1() && (this.S == null || this.T == null)) {
            this.S = new sau(this, (byte) 7);
            this.T = new lzu(this, null);
        }
        sau sauVar = this.S;
        if (sauVar != null) {
            dgh[] dghVarArr = jiv.a;
            mivVar.d(vhv.d, new j7(null, sauVar));
        }
        lzu lzuVar = this.T;
        if (lzuVar != null) {
            dgh[] dghVarArr2 = jiv.a;
            mivVar.d(vhv.e, lzuVar);
        }
    }

    @Override // defpackage.n7l
    public final void U0() {
        if (this.o) {
            j39 j39Var = ln1.y0(this).z;
            cn8 cn8Var = this.N;
            cn8Var.getClass();
            cn8Var.b = new ch8(new c6j(j39Var));
        }
        bcl bclVar = this.U;
        if (bclVar != null) {
            bclVar.b(ln1.y0(this).z);
        }
        jfz jfzVar = this.V;
        if (jfzVar != null) {
            jfzVar.b(ln1.y0(this).z);
        }
    }

    @Override // defpackage.ohh
    public final boolean X(KeyEvent keyEvent) {
        return false;
    }

    @Override // defpackage.wt8
    public final void d() {
        m0();
        if (this.o) {
            j39 j39Var = ln1.y0(this).z;
            cn8 cn8Var = this.N;
            cn8Var.getClass();
            cn8Var.b = new ch8(new c6j(j39Var));
        }
        bcl bclVar = this.U;
        if (bclVar != null) {
            bclVar.b(ln1.y0(this).z);
        }
        jfz jfzVar = this.V;
        if (jfzVar != null) {
            jfzVar.b(ln1.y0(this).z);
        }
    }

    @Override // defpackage.yq9
    public final Object g1(s36 s36Var, yz0 yz0Var) {
        uzu uzuVar = this.O;
        Object objF = uzuVar.f(fil.UserInput, new gmq((Object) s36Var, false, (Object) uzuVar, (Continuation) null, (byte) 28), yz0Var);
        return objF == vo6.COROUTINE_SUSPENDED ? objF : Unit.a;
    }

    @Override // defpackage.ohh
    public final boolean i0(KeyEvent keyEvent) {
        long jFloatToRawIntBits;
        if (i1()) {
            long jG = ta20.G(keyEvent);
            int i = xgh.S;
            if ((xgh.a(jG, wq60.C()) || xgh.a(ta20.G(keyEvent), wq60.D())) && pjf.C(ta20.L(keyEvent), 2) && !ta20.R(keyEvent)) {
                boolean z = this.O.d == lbo.Vertical;
                rb6 rb6Var = this.R;
                if (z) {
                    int iD1 = (int) (rb6Var.d1() & 4294967295L);
                    jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(xgh.a(ta20.G(keyEvent), wq60.D()) ? iD1 : -iD1)));
                } else {
                    int iD2 = (int) (rb6Var.d1() >> 32);
                    jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(xgh.a(ta20.G(keyEvent), wq60.D()) ? iD2 : -iD2)) << 32);
                }
                ln1.f0(Q0(), null, null, new lzu(this, jFloatToRawIntBits, null, (byte) 0), 3);
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.yq9
    public final void p1(bq9 bq9Var) {
        ln1.f0(this.M.c(), null, null, new g5t((Object) bq9Var, (Object) this, (Continuation) null, (byte) 20), 3);
    }

    @Override // defpackage.yq9, defpackage.vsq
    public final void s(msq msqVar, nsq nsqVar, long j) {
        int i;
        List list = msqVar.a;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((Boolean) h1().invoke(new ctq(((ssq) list.get(i2)).i))).booleanValue()) {
                super.s(msqVar, nsqVar, j);
                break;
            }
        }
        j1();
        if (i1()) {
            nsq nsqVar2 = nsq.Initial;
            uzu uzuVar = this.O;
            if (nsqVar == nsqVar2 && msqVar.f == 6) {
                bcl bclVar = this.U;
                if (bclVar == null) {
                    bclVar = new bcl(uzuVar, new s0f((Object) ViewConfiguration.get(dl5.K(this).getContext()), (byte) 8), new y61(this, (byte) 18), ln1.y0(this).z);
                    this.U = bclVar;
                }
                bclVar.i(Q0());
            }
            bcl bclVar2 = this.U;
            if (bclVar2 != null) {
                bclVar2.h(msqVar, nsqVar, j);
            }
            if (nsqVar == nsqVar2 && ((i = msqVar.f) == 10 || i == 11 || i == 12)) {
                jfz jfzVar = this.V;
                if (jfzVar == null) {
                    jfzVar = new jfz(uzuVar, new y61(this, (byte) 19), ln1.y0(this).z);
                    this.V = jfzVar;
                }
                jfzVar.g(Q0());
            }
            jfz jfzVar2 = this.V;
            if (jfzVar2 != null) {
                jfzVar2.f(msqVar, nsqVar, j);
            }
        }
    }

    @Override // defpackage.yq9
    public final boolean x1() {
        uzu uzuVar = this.O;
        if (uzuVar.a.b()) {
            return true;
        }
        t51 t51Var = uzuVar.b;
        if (t51Var == null) {
            return false;
        }
        ay9 ay9Var = t51Var.c;
        EdgeEffect edgeEffect = ay9Var.d;
        if (edgeEffect != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? ai1.b(edgeEffect) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect2 = ay9Var.e;
        if (edgeEffect2 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? ai1.b(edgeEffect2) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect3 = ay9Var.f;
        if (edgeEffect3 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? ai1.b(edgeEffect3) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect4 = ay9Var.g;
        if (edgeEffect4 != null) {
            return (Build.VERSION.SDK_INT >= 31 ? ai1.b(edgeEffect4) : 0.0f) != 0.0f;
        }
        return false;
    }

    @Override // defpackage.yq9
    public final void o1(long j) {
    }
}
