package defpackage;

import android.util.Log;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ws10 {
    public final m930 a;

    public ws10(m930 m930Var) {
        this.a = m930Var;
    }

    public final String a() {
        ct10 ct10VarI = this.a.i();
        if (ct10VarI != null) {
            return ct10VarI.F();
        }
        return null;
    }

    public final String b() {
        String strG;
        ct10 ct10VarI = this.a.i();
        return (ct10VarI == null || (strG = ct10VarI.G()) == null) ? "UNKNOWN" : strG;
    }

    public final List c() {
        awg awgVarT;
        ct10 ct10VarI = this.a.i();
        return (ct10VarI == null || (awgVarT = ct10VarI.T()) == null) ? y9a.b : awgVarT;
    }

    public final String d() {
        ct10 ct10VarI = this.a.i();
        if (ct10VarI != null) {
            return ct10VarI.X();
        }
        return null;
    }

    public final long e() {
        ct10 ct10VarI = this.a.i();
        if (ct10VarI != null) {
            return ct10VarI.Y();
        }
        return 0L;
    }

    public final String f() {
        String strJ0;
        ct10 ct10VarI = this.a.i();
        if (ct10VarI == null || (strJ0 = ct10VarI.j0()) == null || strJ0.length() <= 0) {
            return null;
        }
        return strJ0;
    }

    public final ess g() {
        ct10 ct10VarI = this.a.i();
        if (ct10VarI != null) {
            long jN0 = ct10VarI.n0();
            Long lValueOf = Long.valueOf(jN0);
            if (jN0 == 0) {
                lValueOf = null;
            }
            if (lValueOf != null) {
                return ess.a(lValueOf.longValue());
            }
        }
        return null;
    }

    public final List h() {
        awg awgVarQ0;
        ct10 ct10VarI = this.a.i();
        return (ct10VarI == null || (awgVarQ0 = ct10VarI.q0()) == null) ? y9a.b : awgVarQ0;
    }

    public final vs10 i() {
        onx onxVarA;
        m930 m930Var = this.a;
        ct10 ct10VarI = m930Var.i();
        String strS0 = ct10VarI != null ? ct10VarI.s0() : null;
        if (mbj.h0(strS0)) {
            inx inxVar = onx.Companion;
            boolean z = !s();
            inxVar.getClass();
            onxVarA = inx.a(strS0, z);
        } else {
            onxVarA = !s() ? mnx.INSTANCE : jnx.INSTANCE;
        }
        ct10 ct10VarI2 = m930Var.i();
        boolean zC0 = ct10VarI2 != null ? ct10VarI2.c0() : false;
        ct10 ct10VarI3 = m930Var.i();
        boolean zA0 = ct10VarI3 != null ? ct10VarI3.a0() : false;
        ct10 ct10VarI4 = m930Var.i();
        return new vs10(onxVarA, zC0, zA0, ct10VarI4 != null ? ct10VarI4.H() : false);
    }

    public final String j() {
        ct10 ct10VarI = this.a.i();
        if (ct10VarI != null) {
            return ct10VarI.J();
        }
        return null;
    }

    public final String k() {
        ct10 ct10VarI = this.a.i();
        if (ct10VarI != null) {
            return ct10VarI.L();
        }
        return null;
    }

    public final String l() {
        ct10 ct10VarI = this.a.i();
        if (ct10VarI != null) {
            return ct10VarI.Q();
        }
        return null;
    }

    public final String m() {
        ct10 ct10VarI = this.a.i();
        if (ct10VarI != null) {
            return ct10VarI.U();
        }
        return null;
    }

    public final long n() {
        ct10 ct10VarI = this.a.i();
        if (ct10VarI != null) {
            return ct10VarI.u0();
        }
        return -1L;
    }

    public final String o() {
        ct10 ct10VarI = this.a.i();
        if (ct10VarI != null) {
            return ct10VarI.l0();
        }
        return null;
    }

    public final long p() {
        ct10 ct10VarI = this.a.i();
        if (ct10VarI != null) {
            return ct10VarI.v0();
        }
        return -1L;
    }

    public final mb20 q() {
        y30 y30Var = z30.Companion;
        ct10 ct10VarI = this.a.i();
        String strW0 = ct10VarI != null ? ct10VarI.w0() : null;
        y30Var.getClass();
        return y30.a(strW0);
    }

    public final boolean r(long j) {
        return j == p();
    }

    public final boolean s() {
        ct10 ct10VarI = this.a.i();
        return !(ct10VarI != null ? ct10VarI.b0() : false);
    }

    public final boolean t() {
        nm2 nm2VarA;
        String strG;
        m930 m930Var = this.a;
        if (m930Var.i() == null) {
            return false;
        }
        ct10 ct10VarI = m930Var.i();
        if (ct10VarI == null || (strG = ct10VarI.G()) == null) {
            nm2VarA = null;
        } else {
            nm2.Companion.getClass();
            nm2VarA = im2.a(strG);
        }
        if (nm2VarA != null) {
            return true;
        }
        ct10 ct10VarI2 = m930Var.i();
        Log.e("UDDP", "Auth type not recognized: '" + (ct10VarI2 != null ? ct10VarI2.G() : null) + "'");
        return false;
    }

    public final boolean u() {
        ct10 ct10VarI = this.a.i();
        if (ct10VarI != null) {
            return ct10VarI.i0();
        }
        return false;
    }
}
