package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class y9r {
    public static final long a = uq50.c(4292231237L);

    public static final void a(String str, Function1 function1, rk5 rk5Var, int i, int i2) {
        int i3;
        str.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-987094785);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            if (i4 != 0) {
                function1 = null;
            }
            b(new vd20(12L, 22L, u.j("https://", str, "/wmts/overlay/privateLands/{z}/{x}/{y}?key=", z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs=")), "overlay.privateLands"), null, function1, wceVar, ((i3 << 3) & 896) | 48);
        } else {
            wceVar.w0();
        }
        Function1 function2 = function1;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new i32((byte) 5, i, i2, str, function2);
        }
    }

    public static final void b(vd20 vd20Var, Double d, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-924292906);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(vd20Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(d) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            String str = vd20Var.b;
            ce ceVar = new ce(vd20Var, (byte) 2);
            wceVar.G0(-1894474827);
            ud20 ud20Var = (ud20) al6.K0(new Object[0], ud20.B, null, new ge(str, ceVar, (byte) 19), wceVar, 72, 0);
            wceVar.w(false);
            wceVar.G0(-700871750);
            wceVar.G0(-492369756);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new iyc();
                wceVar.R0(objO0);
            }
            wceVar.w(false);
            iyc iycVar = (iyc) objO0;
            ((nqw) iycVar.F).setValue(new jdx("privateLands"));
            long j = a;
            ((nqw) iycVar.i).setValue(new s05(j));
            ((nqw) iycVar.n).setValue(new rl9((d != null ? d.doubleValue() : 1.0d) * 0.1d));
            Unit unit = Unit.a;
            d0f.g(ud20Var, "overlay.privateLands.fill", iycVar, wceVar, 56);
            wceVar.w(false);
            wceVar.G0(986585308);
            wceVar.G0(-492369756);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new ybi();
                wceVar.R0(objO1);
            }
            wceVar.w(false);
            ybi ybiVar = (ybi) objO1;
            ((nqw) ybiVar.c0).setValue(new jdx("privateLands"));
            ((nqw) ybiVar.r).setValue(new s05(j));
            ((nqw) ybiVar.X).setValue(new rl9(2.0d));
            if (d != null) {
                ((nqw) ybiVar.L).setValue(new rl9(d.doubleValue()));
            }
            yqk.l(ud20Var, "overlay.privateLands.line", ybiVar, wceVar, 56);
            wceVar.w(false);
            if (function1 != null) {
                wceVar.F0(-573635585);
                boolean z = (i2 & 896) == 256;
                Object objO2 = wceVar.o0();
                byte b = 6;
                if (z || objO2 == pk5Var) {
                    objO2 = new s5p(function1, b);
                    wceVar.R0(objO2);
                }
                wv7.h("overlay.privateLands.fill", (Function2) objO2, wceVar, 6);
                wceVar.w(false);
            } else {
                wceVar.F0(-572700532);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j0m((byte) 18, i, (Object) vd20Var, (Object) d, function1);
        }
    }
}
