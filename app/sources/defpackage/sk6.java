package defpackage;

import androidx.compose.runtime.b;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class sk6 {
    public static final List a = iz4.j(new vz4(uq50.c(4294901760L)), new vz4(uq50.c(4294934272L)), new vz4(uq50.c(4294967040L)), new vz4(uq50.c(4278255360L)), new vz4(uq50.c(4278190335L)), new vz4(uq50.c(4283105410L)), new vz4(uq50.c(4287561983L)));

    public static final void a(pk6 pk6Var, Function0 function0, rk5 rk5Var, int i) {
        int i2;
        Function0 function1;
        byte b;
        hqw hqwVar;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1435236863);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.f(pk6Var == null ? -1 : pk6Var.ordinal()) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            f7w f7wVar = f7w.Collapsed;
            ks ksVarL = doj.L(f7wVar, wceVar, 0);
            ks ksVarL2 = doj.L(f7wVar, wceVar, 0);
            ks ksVarL3 = doj.L(f7w.MidExpanded, wceVar, 0);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.b(0);
                wceVar.R0(objO0);
            }
            hqw hqwVar2 = (hqw) objO0;
            chg chgVar = chg.d;
            boolean z = pk6Var == pk6.Base;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new r36((byte) 17);
                wceVar.R0(objO1);
            }
            function1 = function0;
            chgVar.d(z, ksVarL, function1, null, null, null, null, null, (Function1) objO1, wceVar, 100663680, 248);
            boolean z2 = pk6Var == pk6.NavAdapter;
            Integer numValueOf = Integer.valueOf(hqwVar2.g());
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                hqwVar = hqwVar2;
                objO2 = new bp5((Object) function1, (Object) hqwVar, (byte) 8);
                wceVar.R0(objO2);
            } else {
                hqwVar = hqwVar2;
            }
            chgVar.k(z2, ksVarL2, numValueOf, (Function0) objO2, null, null, null, null, null, null, null, szr.K(-358362050, wceVar, new zf(hqwVar, (byte) 3)), wceVar, 0, 2032);
            boolean z3 = pk6Var == pk6.RainbowScrim;
            gh5 gh5Var = z0v.d;
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = new r36((byte) 18);
                wceVar.R0(objO3);
            }
            b = 2;
            chgVar.d(z3, ksVarL3, function1, null, gh5Var, null, null, null, (Function1) objO3, wceVar, 100688256, 232);
        } else {
            function1 = function0;
            b = 2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia4(pk6Var, function1, i, b);
        }
    }

    public static final void b(int i, rk5 rk5Var, o7l o7lVar, Function1 function1) {
        byte b;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1170646006);
        int i2 = i | (wceVar.h(o7lVar) ? 32 : 16);
        boolean z = false;
        boolean z2 = true;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            j42 j42Var = new j42(y29.D, true, new b31((byte) 25));
            o7l o7lVarH0 = ut3.H0(o7lVar, y29.G, 0.0f, 2);
            x05 x05VarA = v05.a(j42Var, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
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
            wceVar.F0(-1549734290);
            for (pk6 pk6Var : pk6.getEntries()) {
                jy9 jy9Var = jy9.r;
                apy apyVarF = dpy.f(pk6Var.getLabel());
                apy apyVarF2 = dpy.f(pk6Var.getLabel());
                boolean zF = wceVar.f(pk6Var.ordinal());
                Object objO0 = wceVar.o0();
                if (zF || objO0 == qk5.a) {
                    objO0 = new bp5((byte) 9, (Object) pk6Var, function1);
                    wceVar.R0(objO0);
                }
                jy9Var.t(apyVarF, apyVarF2, (Function0) objO0, null, null, false, false, null, null, 0, 0, wceVar, 0, 0, 4088);
                z = z;
                z2 = true;
            }
            wceVar.w(z);
            b = 1;
            wceVar.w(true);
        } else {
            b = 1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new br(function1, o7lVar, i, b);
        }
    }

    public static final void c(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-656396103);
        if (wceVar.t0(i & 1, i != 0)) {
            ekg ekgVarH = yg8.h(yg8.U("RainbowScrim", wceVar, 0), 0.0f, 1.0f, uq50.M(uq50.o0(4000, 0, wx9.d, 2), null, 6), "RainbowScrimShift", wceVar, 29112, 0);
            o7l o7lVarD = phw.d(l7l.b, 1.0f);
            boolean zH = wceVar.h(ekgVarH);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new u03(ekgVarH, (byte) 3);
                wceVar.R0(objO0);
            }
            rj3.a(yg8.x(o7lVarD, (Function1) objO0), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qi5(i);
        }
    }
}
