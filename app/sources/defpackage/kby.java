package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class kby {
    public static final mby a = new mby(new apy("0"), new apy("0"));

    public static final void a(w5x w5xVar, mmm mmmVar, o7l o7lVar, gh5 gh5Var, rk5 rk5Var, int i) {
        o7l o7lVar2;
        w5xVar.getClass();
        mmmVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(968627719);
        int i2 = i | (wceVar.h(w5xVar) ? 4 : 2) | (wceVar.h(mmmVar) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            gh5Var.invoke(wceVar, 6);
            c(w5xVar, mmmVar, wceVar, i2 & 126);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xjr(w5xVar, mmmVar, o7lVar2, gh5Var, i, (byte) 28);
        }
    }

    public static final void b(final tby tbyVar, final long j, final mmm mmmVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        Object jxwVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(321053918);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(tbyVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.g(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.h(mmmVar) ? 256 : 128;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            int iN = ((j39) wceVar2.n(lm5.h)).N(y29.G);
            int i3 = i2 & SyslogConstants.LOG_ALERT;
            boolean z = i3 == 32;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = b.b(0);
                wceVar2.R0(objO0);
            }
            hqw hqwVar = (hqw) objO0;
            boolean zH = wceVar2.h(hqwVar);
            Object objO1 = wceVar2.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new kht(hqwVar, (byte) 7);
                wceVar2.R0(objO1);
            }
            d(tbyVar, (Function1) objO1, wceVar2, i2 & 14);
            boolean zF = (i3 == 32) | wceVar2.f(iN) | wceVar2.f(hqwVar.g());
            Object objO2 = wceVar2.o0();
            if (zF || objO2 == pk5Var) {
                objO2 = new lby(iN, hqwVar.g(), j);
                wceVar2.R0(objO2);
            }
            lby lbyVar = (lby) objO2;
            final tq4 tq4Var = (tq4) wceVar2.n(lm5.f);
            final String strD0 = uq50.d0(wceVar2, R.string.coordinates_label);
            final String strC = tbyVar.b.c(wceVar2, 0);
            boolean z2 = (i2 & 896) == 256;
            Object objO3 = wceVar2.o0();
            if (z2 || objO3 == pk5Var) {
                jxwVar = new jxw(0, mmmVar, mmm.class, "onDismissRequest", "onDismissRequest()V", 0, (byte) 10);
                wceVar2.R0(jxwVar);
            } else {
                jxwVar = objO3;
            }
            fwq fwqVar = new fwq(14, 0);
            gh5 gh5VarK = szr.K(1381190400, wceVar2, new Function2() { // from class: jby
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    rk5 rk5Var2 = (rk5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    wce wceVar3 = (wce) rk5Var2;
                    if (wceVar3.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                        boolean zG = wceVar3.g(j);
                        Object objO4 = wceVar3.o0();
                        if (zG || objO4 == qk5.a) {
                            objO4 = new zhl(Boolean.FALSE);
                            wceVar3.R0(objO4);
                        }
                        zhl zhlVar = (zhl) objO4;
                        zhlVar.q0(Boolean.TRUE);
                        swi.c(zhlVar, szr.K(694984510, wceVar3, new lb((Object) tbyVar, (Object) tq4Var, (Object) strD0, (Object) strC, (Object) mmmVar, (byte) 20)), wceVar3, 48);
                    } else {
                        wceVar3.w0();
                    }
                    return Unit.a;
                }
            });
            wceVar = wceVar2;
            o81.a(lbyVar, (Function0) ((dfh) jxwVar), fwqVar, gh5VarK, wceVar, 3456, 0);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pv1(tbyVar, j, mmmVar, i, (byte) 2);
        }
    }

    public static final void c(w5x w5xVar, mmm mmmVar, rk5 rk5Var, int i) {
        int i2;
        mmm mmmVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(755430909);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(w5xVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(mmmVar) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            x8o x8oVar = (x8o) w5xVar.getValue();
            if (x8oVar == null) {
                wceVar.F0(-586264966);
                wceVar.w(false);
                mmmVar2 = mmmVar;
            } else {
                wceVar.F0(-586264965);
                mmmVar2 = mmmVar;
                b(x8oVar.a, x8oVar.b, mmmVar2, wceVar, (i2 << 3) & 896);
                wceVar.w(false);
            }
        } else {
            mmmVar2 = mmmVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lux(w5xVar, mmmVar2, i, (byte) 4);
        }
    }

    public static final void d(tby tbyVar, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-738392941);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(tbyVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            boolean z = (i2 & 14) == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                pby pbyVar = tbyVar.d;
                if (pbyVar instanceof mby) {
                    objO0 = tbyVar;
                } else {
                    if (!Intrinsics.f(pbyVar, nby.a) && !Intrinsics.f(pbyVar, oby.a)) {
                        k530.a();
                        return;
                    }
                    cpy cpyVar = tbyVar.a;
                    cpy cpyVar2 = tbyVar.b;
                    cpy cpyVar3 = tbyVar.c;
                    tfg tfgVar = tbyVar.e;
                    cpyVar.getClass();
                    cpyVar2.getClass();
                    mby mbyVar = a;
                    mbyVar.getClass();
                    tfgVar.getClass();
                    objO0 = new tby(cpyVar, cpyVar2, cpyVar3, mbyVar, tfgVar);
                }
                wceVar.R0(objO0);
            }
            tby tbyVar2 = (tby) objO0;
            boolean zH = ((i2 & SyslogConstants.LOG_ALERT) == 32) | wceVar.h(tbyVar2);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new e4w(function1, tbyVar2, (byte) 25);
                wceVar.R0(objO1);
            }
            jq6.k(null, (Function2) objO1, wceVar, 0, 1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hby(tbyVar, function1, i, (byte) 1);
        }
    }
}
