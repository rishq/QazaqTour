package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class xvy {
    public static final float a;

    static {
        y29 y29Var = y29.a;
        a = y29.I;
    }

    public static final void a(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(714251185);
        int i2 = (wceVar.j(function0) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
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
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), true, null, szr.K(-1440350945, wceVar, new fgp(function0, (byte) 23)), wceVar, 3120, 4);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pcv(function0, o7lVar, i, (byte) 3);
        }
    }

    public static final void b(kl10 kl10Var, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1341455818);
        int i2 = (wceVar.h(kl10Var) ? 4 : 2) | i | (wceVar.j(function0) ? 32 : 16) | 384;
        if (!wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            wceVar.w0();
            o7lVar2 = o7lVar;
        } else {
            if (kl10Var == null || !(kl10Var instanceof kl10)) {
                throw yjx.p(wceVar, -648848050, false);
            }
            wceVar.F0(-648846746);
            l7l l7lVar = l7l.b;
            p2j.C(kl10Var, null, phw.e(l7lVar, 1.0f), ofj.i, function0, null, wceVar, (i2 & 14) | 3120 | ((i2 << 9) & 57344), 32);
            wceVar.w(false);
            o7lVar2 = l7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zgy(kl10Var, function0, o7lVar2, i, (byte) 3);
        }
    }

    public static final void c(um10 um10Var, Function1 function1, rk5 rk5Var, int i) {
        um10Var.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(797995228);
        int i2 = (wceVar.h(um10Var) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            float f = a;
            x05 x05VarA = v05.a(new j42(-f, true, new b31((byte) 25)), jy9.o, wceVar, 6);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            cpk.b(null, null, 0.0f, 0.0f, szr.K(-698208816, wceVar, new zt1(function1, (byte) 9)), szr.K(-1684485126, wceVar, new wvy(um10Var, function1)), wceVar, 221184, 15);
            bti.w(um10Var, ut3.H0(phw.i(phw.e(l7lVar, 1.0f), f, 0.0f, 2), y29.G, 0.0f, 2), wceVar, i2 & 14);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wvy(um10Var, function1, i);
        }
    }
}
