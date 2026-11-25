package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.core.net.SyslogConstants;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class i3z {
    public static final owt a = pwt.b(8.0f);
    public static final float b = 1.0f;

    public static final void a(ua4 ua4Var, boolean z, boolean z2, rk5 rk5Var, int i) {
        int i2;
        boolean z3;
        boolean z4;
        ufx ufxVar;
        vlf vlfVar = vlf.u;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(591202323);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(ua4Var) : wceVar.j(ua4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.i(z2) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            zfx.b.getClass();
            idu iduVarA = hdu.a(new j42(y29.A, true, new b31((byte) 25)), jy9.l, wceVar, 0);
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
            if (z) {
                wceVar.F0(-2054352655);
                z3 = false;
                z4 = true;
                vlfVar.J(new apy(z2 ? "▾" : "▸"), null, null, o29.d, null, 0, 0, null, null, null, wceVar, 0, 1014);
                wceVar.w(false);
            } else {
                z3 = false;
                z4 = true;
                wceVar.F0(-2054143157);
                wceVar.w(false);
            }
            uvh uvhVar = new uvh(1.0f, z4);
            apy apyVarF = dpy.f(ua4Var.a);
            int i3 = h3z.a[ua4Var.e.ordinal()];
            if (i3 == z4) {
                ufxVar = q29.d;
            } else if (i3 == 2) {
                ufxVar = z19.d;
            } else {
                if (i3 != 3) {
                    k530.a();
                    return;
                }
                ufxVar = d29.d;
            }
            vlfVar.J(apyVarF, uvhVar, null, ufxVar, null, 0, 0, null, null, null, wceVar, 0, 1012);
            String str = ua4Var.c;
            if (str == null) {
                wceVar.F0(-2053934466);
                wceVar.w(z3);
            } else {
                vlfVar.J(jg3.d(wceVar, -2053934465, str), null, null, d29.d, null, 0, 0, null, null, null, wceVar, 0, 1014);
                wceVar.w(z3);
            }
            wceVar.w(z4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new meb(ua4Var, z, z2, i);
        }
    }

    public static final void b(j89 j89Var, rk5 rk5Var, int i) {
        j89 j89Var2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1863463416);
        int i2 = i | (wceVar.h(j89Var) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            mx8 mx8Var = zfx.a;
            long jD = hz8.d.d(wceVar);
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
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
            vlf vlfVar = vlf.u;
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            uvh uvhVar = new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            ejs ejsVar = bb20.k;
            float f = b;
            o7l o7lVarM = uq50.m(uvhVar, f, jD, ejsVar);
            zfx.b.getClass();
            float f2 = y29.A;
            vlfVar.I(dpy.f(j89Var.a), ut3.F0(o7lVarM, f2), null, o29.d, null, 0, 0, null, null, null, wceVar, 0, 0, 1012);
            if (1.6f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            j89Var2 = j89Var;
            vlfVar.I(dpy.f(j89Var2.b), ut3.F0(uq50.m(new uvh(1.6f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.6f, true), f, jD, ejsVar), f2), null, zfj.H(j89Var2.c), null, 0, 0, null, null, null, wceVar, 0, 0, 1012);
            wceVar.w(true);
        } else {
            j89Var2 = j89Var;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r1x(j89Var2, i, (byte) 22);
        }
    }

    public static final void c(List list, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1678981713);
        int i2 = (wceVar.h(list) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            wceVar.F0(-1685982540);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                b((j89) it.next(), wceVar, 0);
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d01(list, i, (byte) 9);
        }
    }

    public static final void d(ua4 ua4Var, Function0 function0, boolean z, rk5 rk5Var, int i) {
        ua4 ua4Var2;
        ua4Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1632255275);
        int i2 = i | (wceVar.h(ua4Var) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.i(z) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            String str = ua4Var.a;
            tfg tfgVar = ua4Var.g;
            tfg tfgVar2 = ua4Var.d;
            String str2 = ua4Var.b;
            boolean zH = wceVar.h(str) | wceVar.h(str2);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            w1z w1zVarV = rzi.V(wceVar);
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarE, ry8.d.d(wceVar), a);
            boolean zH2 = wceVar.h(uhlVar);
            Object objO1 = wceVar.o0();
            if (zH2 || objO1 == pk5Var) {
                objO1 = new kmt(uhlVar, (byte) 25);
                wceVar.R0(objO1);
            }
            Function0 function1 = (Function0) objO1;
            if (z) {
                o7lVarN = androidx.compose.foundation.b.e(o7lVarN, "Expand or collapse", function0 == null ? null : "Copy card details", function0, function1);
            } else if (function0 != null) {
                o7lVarN = androidx.compose.foundation.b.e(o7lVarN, "Copy card details", "Copy card details", function0, function0);
            }
            zfx.b.getClass();
            o7l o7lVarF0 = ut3.F0(o7lVarN, y29.C);
            x05 x05VarA = v05.a(new j42(y29.A, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarF0);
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
            int i3 = i2 & 14;
            a(ua4Var, z, ((Boolean) uhlVar.getValue()).booleanValue(), wceVar, ((i2 >> 3) & SyslogConstants.LOG_ALERT) | i3);
            vlf.u.I(dpy.f(str2), null, null, o29.d, null, 0, 0, null, null, null, wceVar, 0, 0, 1014);
            if (!z || ((Boolean) uhlVar.getValue()).booleanValue()) {
                wceVar.F0(-1027077010);
                c(tfgVar2, wceVar, 0);
                wceVar.w(false);
            } else {
                wceVar.F0(-1027075495);
                zfj.u(tfgVar2.b.size() + " details — tap to expand", wceVar, 0);
                wceVar.w(false);
            }
            if (tfgVar.b.isEmpty()) {
                ua4Var2 = ua4Var;
                wceVar.F0(-1774136883);
                wceVar.w(false);
            } else {
                wceVar.F0(-1774403390);
                jy9 jy9Var = jy9.r;
                o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                apy apyVar = new apy(d6e.h(tfgVar.b.size(), "Copy names (", ")"));
                boolean zJ = wceVar.j(w1zVarV) | (i3 == 4);
                Object objO2 = wceVar.o0();
                if (zJ || objO2 == pk5Var) {
                    ua4Var2 = ua4Var;
                    objO2 = new hny((Object) w1zVarV, (Object) ua4Var2, (byte) 2);
                    wceVar.R0(objO2);
                } else {
                    ua4Var2 = ua4Var;
                }
                jy9Var.E(apyVar, null, (Function0) objO2, o7lVarE2, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                wceVar = wceVar;
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            ua4Var2 = ua4Var;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new q1r(ua4Var2, function0, z, i);
        }
    }
}
