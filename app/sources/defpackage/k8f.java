package defpackage;

import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k8f extends vb3 {
    public final kg6 e;
    public final l8i f;
    public final m45 g;
    public final c6x h;
    public final c6x i;
    public final c6x j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k8f(kg6 kg6Var, l8i l8iVar, m45 m45Var, c6x c6xVar, c6x c6xVar2, c6x c6xVar3, int i) {
        super(kg6Var.a);
        c6xVar = (i & 8) != 0 ? null : c6xVar;
        c6xVar2 = (i & 16) != 0 ? null : c6xVar2;
        c6xVar3 = (i & 32) != 0 ? null : c6xVar3;
        kg6Var.getClass();
        this.e = kg6Var;
        this.f = l8iVar;
        this.g = m45Var;
        this.h = c6xVar;
        this.i = c6xVar2;
        this.j = c6xVar3;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        ((eie) dj20Var).getClass();
    }

    @Override // defpackage.ub3
    /* JADX INFO: renamed from: e */
    public final o8f d(View view) {
        view.getClass();
        o8f o8fVar = new o8f(l(view));
        ComposeView composeView = ((eie) o8fVar.b).s;
        composeView.setViewCompositionStrategy(new fe20(this.f));
        composeView.setContent(new gh5(true, 1328038227, new h8f(this, (byte) 0)));
        return o8fVar;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.generic_compose_view_container;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        return (ub3Var instanceof k8f) && Intrinsics.f(((k8f) ub3Var).e, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = eie.t;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        eie eieVar = (eie) ek20.c(null, view, R.layout.generic_compose_view_container);
        s7j.U(eieVar, this.f);
        return eieVar;
    }

    @Override // defpackage.ub3
    public final boolean m(ub3 ub3Var) {
        ub3Var.getClass();
        return ub3Var instanceof k8f;
    }

    public final void q(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1830834290);
        byte b = 4;
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            c8j.y(szr.K(-2070334611, wceVar, new h8f(this, b)), wceVar, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new h8f(this, i, (byte) 5);
        }
    }

    public final void r(rk5 rk5Var, int i) {
        uhl uhlVarU;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2092799023);
        byte b = 4;
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        byte b2 = 1;
        byte b3 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            c6x c6xVar = this.h;
            if (c6xVar == null) {
                wceVar.F0(-830345197);
                wceVar.w(false);
                uhlVarU = null;
            } else {
                wceVar.F0(-1135163986);
                uhlVarU = hvo.u(c6xVar, wceVar, 0);
                wceVar.w(false);
            }
            ral ralVar = uhlVarU != null ? (ral) uhlVarU.getValue() : null;
            if (ralVar instanceof pal) {
                wceVar.F0(-1135160499);
                pal palVar = (pal) ralVar;
                boolean zJ = wceVar.j(this);
                Object objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (zJ || objO0 == pk5Var) {
                    objO0 = new j8f(this, b);
                    wceVar.R0(objO0);
                }
                Function0 function0 = (Function0) objO0;
                boolean zJ2 = wceVar.j(this);
                Object objO1 = wceVar.o0();
                if (zJ2 || objO1 == pk5Var) {
                    objO1 = new i8f(this, b3);
                    wceVar.R0(objO1);
                }
                Function1 function1 = (Function1) objO1;
                boolean zJ3 = wceVar.j(this);
                Object objO2 = wceVar.o0();
                if (zJ3 || objO2 == pk5Var) {
                    objO2 = new j8f(this, b3);
                    wceVar.R0(objO2);
                }
                zfx.b.getClass();
                float f = y29.G;
                b3j.c(palVar, function0, function1, (Function0) objO2, ut3.J0(l7l.b, f, y29.C, f, 0.0f, 8), wceVar, 0);
                wceVar.w(false);
            } else {
                if (!Intrinsics.f(ralVar, qal.a) && ralVar != null) {
                    throw yjx.p(wceVar, -1135164674, false);
                }
                wceVar.F0(-1135135947);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new h8f(this, i, b2);
        }
    }

    public final void s(ig6 ig6Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2031923126);
        byte b = 2;
        int i2 = (wceVar.j(ig6Var) ? 4 : 2) | i | (wceVar.j(this) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            czg czgVar = czg.Min;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(ut3.u0(l7lVar, czgVar), 1.0f);
            zfx.b.getClass();
            idu iduVarA = hdu.a(new j42(y29.C, true, new b31((byte) 25)), jy9.l, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            cpy cpyVar = ig6Var.b;
            cpy cpyVar2 = ig6Var.c;
            cpy cpyVar3 = ig6Var.d;
            cpy cpyVar4 = ig6Var.e;
            cpy cpyVar5 = ig6Var.f;
            boolean zJ = wceVar.j(this);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new j8f(this, b);
                wceVar.R0(objO0);
            }
            Function0 function0 = (Function0) objO0;
            float f = y29.G;
            o7l o7lVarI0 = ut3.I0(l7lVar, f, f, 0.0f, 0.0f);
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            iaj.N(cpyVar, cpyVar2, cpyVar3, cpyVar4, cpyVar5, function0, o7lVarI0.d(new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true)), wceVar, 0);
            wceVar = wceVar;
            boolean zJ2 = wceVar.j(this);
            Object objO1 = wceVar.o0();
            if (zJ2 || objO1 == pk5Var) {
                objO1 = new j8f(this, (byte) 3);
                wceVar.R0(objO1);
            }
            Function0 function1 = (Function0) objO1;
            List list = ig6Var.g;
            o7l o7lVarJ0 = ut3.J0(phw.c(l7lVar, 1.0f), 0.0f, f, f, 0.0f, 1);
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            j0x.c(function1, list, o7lVarJ0.d(new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true)), 0, null, wceVar, 0, 24);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ydc(this, ig6Var, i, HttpConstants.CR);
        }
    }

    public final void t(rk5 rk5Var, int i) {
        uhl uhlVarU;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1751148434);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            c6x c6xVar = this.j;
            if (c6xVar == null) {
                wceVar.F0(-1790123946);
                wceVar.w(false);
                uhlVarU = null;
            } else {
                wceVar.F0(773538059);
                uhlVarU = hvo.u(c6xVar, wceVar, 0);
                wceVar.w(false);
            }
            lc30 lc30Var = uhlVarU != null ? (lc30) uhlVarU.getValue() : null;
            if (lc30Var instanceof kc30) {
                wceVar.F0(773541444);
                kc30 kc30Var = (kc30) lc30Var;
                boolean zJ = wceVar.j(this);
                Object objO0 = wceVar.o0();
                if (zJ || objO0 == qk5.a) {
                    objO0 = new j8f(this, b);
                    wceVar.R0(objO0);
                }
                zfx.b.getClass();
                float f = y29.G;
                hc30.a(kc30Var, (Function0) objO0, ut3.J0(l7l.b, f, f, f, 0.0f, 8), wceVar, 0);
                wceVar.w(false);
            } else {
                if (!Intrinsics.f(lc30Var, jc30.a) && lc30Var != null) {
                    throw yjx.p(wceVar, 773536776, false);
                }
                wceVar.F0(773554994);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new h8f(this, i, (byte) 3);
        }
    }
}
