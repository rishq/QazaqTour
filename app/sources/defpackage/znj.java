package defpackage;

import android.view.View;
import android.widget.Magnifier;
import androidx.compose.runtime.b;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class znj extends n7l implements w0f, xr9, zhv, ozn {
    public c6j A;
    public k49 C;
    public uug E;
    public sm3 F;
    public Function1 p;
    public Function1 q;
    public hfq x;
    public View y;
    public j39 z;
    public float r = Float.NaN;
    public boolean s = true;
    public long t = 9205357640488583168L;
    public float u = Float.NaN;
    public float v = Float.NaN;
    public boolean w = true;
    public final uhl B = b.d(null, jy9.B);
    public long D = 9205357640488583168L;

    public znj(Function1 function1, Function1 function2, hfq hfqVar) {
        this.p = function1;
        this.q = function2;
        this.x = hfqVar;
    }

    @Override // defpackage.w0f
    public final void J(w4n w4nVar) {
        ((nqw) this.B).setValue(w4nVar);
    }

    @Override // defpackage.ozn
    public final void M() {
        isg.N(this, new ynj(this, (byte) 0));
    }

    @Override // defpackage.zhv
    public final void T(miv mivVar) {
        mivVar.d(aoj.a, new ynj(this, (byte) 1));
    }

    @Override // defpackage.n7l
    public final void U0() {
        M();
        this.F = ut3.I(0, null, null, 7);
        ln1.f0(Q0(), null, yo6.UNDISPATCHED, new ea(this, null, HttpConstants.CR), 1);
    }

    @Override // defpackage.n7l
    public final void V0() {
        c6j c6jVar = this.A;
        if (c6jVar != null) {
            ((Magnifier) c6jVar.c).dismiss();
        }
        this.A = null;
    }

    public final long c1() {
        k49 k49VarB = this.C;
        if (k49VarB == null) {
            k49VarB = pqw.b(new ynj(this, (byte) 2));
            this.C = k49VarB;
        }
        return ((z1o) k49VarB.getValue()).a;
    }

    public final void d1() {
        c6j c6jVar = this.A;
        if (c6jVar != null) {
            ((Magnifier) c6jVar.c).dismiss();
        }
        View viewK = this.y;
        if (viewK == null) {
            viewK = dl5.K(this);
        }
        View view = viewK;
        this.y = view;
        j39 j39Var = this.z;
        if (j39Var == null) {
            j39Var = ln1.y0(this).z;
        }
        j39 j39Var2 = j39Var;
        this.z = j39Var2;
        this.A = this.x.c(view, this.s, this.t, this.u, this.v, this.w, j39Var2, this.r);
        f1();
    }

    public final void e1() {
        j39 j39Var = this.z;
        if (j39Var == null) {
            j39Var = ln1.y0(this).z;
            this.z = j39Var;
        }
        long j = ((z1o) this.p.invoke(j39Var)).a;
        if ((j & 9223372034707292159L) == 9205357640488583168L || (9223372034707292159L & c1()) == 9205357640488583168L) {
            this.D = 9205357640488583168L;
            c6j c6jVar = this.A;
            if (c6jVar != null) {
                ((Magnifier) c6jVar.c).dismiss();
                return;
            }
            return;
        }
        this.D = z1o.i(c1(), j);
        if (this.A == null) {
            d1();
        }
        c6j c6jVar2 = this.A;
        if (c6jVar2 != null) {
            c6jVar2.H(this.r, this.D, 9205357640488583168L);
        }
        f1();
    }

    @Override // defpackage.xr9
    public final void f(dvh dvhVar) {
        dvhVar.a();
        sm3 sm3Var = this.F;
        if (sm3Var != null) {
            sm3Var.mo44trySendJP2dKIU(Unit.a);
        }
    }

    public final void f1() {
        j39 j39Var;
        c6j c6jVar = this.A;
        if (c6jVar == null || (j39Var = this.z) == null) {
            return;
        }
        long jU = c6jVar.u();
        uug uugVar = this.E;
        if (uugVar != null && jU == uugVar.a) {
            return;
        }
        Function1 function1 = this.q;
        if (function1 != null) {
            function1.invoke(new ip9(j39Var.p(bb20.K0(c6jVar.u()))));
        }
        this.E = new uug(c6jVar.u());
    }
}
