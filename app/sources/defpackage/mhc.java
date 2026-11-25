package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mhc {
    public static final mhc a = new mhc();
    public static final float b;
    public static final float c;

    static {
        mx8 mx8Var = zfx.a;
        y29 y29Var = zfx.b;
        y29Var.getClass();
        b = y29.E;
        y29Var.getClass();
        y29Var.getClass();
        c = y29.I;
    }

    public final void a(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1106150407);
        if (wceVar.t0(i & 1, (i & 3) != 2)) {
            o7l o7lVarN = phw.n(l7l.b, c);
            owt owtVar = pwt.a;
            o7lVarN.getClass();
            owtVar.getClass();
            o7l o7lVarX = isg.X(o7lVarN, 8.0f, owtVar, false, 28);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN2 = yg8.n(o7lVarX, py8.d.d(wceVar), owtVar);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN2);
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
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            ofjVar.a(fx8.v, a9g.b, null, null, m8g.Medium, l29.d, wceVar, 25008, 8);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r07(this, i, (byte) 19);
        }
    }

    public final void b(i6a i6aVar, Function0 function0, Function0 function1, o7l o7lVar, gh5 gh5Var, rk5 rk5Var, int i) {
        int i2;
        Function0 function2;
        i6aVar.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-198738192);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(i6aVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            function2 = function1;
            i2 |= wceVar.j(function2) ? 256 : 128;
        } else {
            function2 = function1;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.j(gh5Var) ? 16384 : 8192;
        }
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            boolean z = (i2 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new mc5(function0, null, (byte) 3);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, null, (Function2) objO0);
            o7l o7lVarY = kf60.y(o7lVar, i6aVar, wceVar, ((i2 >> 9) & 14) | ((i2 << 3) & SyslogConstants.LOG_ALERT));
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarY);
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
            fos.c(b, null, szr.K(1807910100, wceVar, new ux(gh5Var, (byte) 9)), wceVar, 390, 2);
            a.c(i6aVar, function2, fk3.a.b(l7l.b), wceVar, (i2 & 14) | 3072 | ((i2 >> 3) & SyslogConstants.LOG_ALERT));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yr(this, i6aVar, function0, function1, o7lVar, gh5Var, i, (byte) 7);
        }
    }

    public final void c(i6a i6aVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        wce wceVar;
        i6a i6aVar2 = i6aVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-156653485);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(i6aVar2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            o7lVar2 = o7lVar;
            i2 |= wceVar2.h(o7lVar2) ? 256 : 128;
        } else {
            o7lVar2 = o7lVar;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            o7l o7lVarO = a930.o(o7lVar2);
            zfx.b.getClass();
            o7l o7lVarF0 = ut3.F0(o7lVarO, y29.G);
            ka3 ka3Var = jy9.c;
            mok mokVarC = rj3.c(ka3Var, false);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarF0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar2, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var4);
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            fk3 fk3Var = fk3.a;
            o7l o7lVarA = fk3Var.a(o7lVarE, ka3Var);
            int i3 = i2;
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar2, 54);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, o7lVarA);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            bpy bpyVar = i6aVar2.b;
            l29 l29Var = l29.d;
            vlfVar.y(bpyVar, null, null, l29Var, riy.Size200, null, null, 0, 0, null, wceVar2, 24576, 0, 998);
            wceVar2.F0(634088188);
            h1r h1rVar = i1r.Companion;
            i1r i1rVarZ = chj.Z(((m6a) i6aVar.a()).a);
            h1rVar.getClass();
            h1r.a(i1rVarZ).c(j1r.Small, wceVar2, 6);
            wceVar2.w(false);
            wceVar2.w(true);
            o7l o7lVarA2 = fk3Var.a(phw.e(l7lVar, 1.0f), jy9.g);
            x05 x05VarA = v05.a(new j42(y29.D, true, new b31((byte) 25)), jy9.p, wceVar2, 48);
            int iHashCode3 = Long.hashCode(wceVar2.T);
            q2q q2qVarP3 = wceVar2.p();
            o7l o7lVarF3 = e78.F(wceVar2, o7lVarA2);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA, wa1Var);
            h7z.f(wceVar2, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF3, wa1Var4);
            wceVar2.F0(552471402);
            a.a(wceVar2, 6);
            wceVar2.w(false);
            i6aVar2 = i6aVar;
            vlfVar.y(i6aVar2.c, phw.e(l7lVar, 1.0f), new uhy(3), l29Var, riy.Size300, null, null, 0, 0, null, wceVar2, 24624, 0, 992);
            vlfVar.C(i6aVar2.d, tiy.Size150, phw.e(l7lVar, 1.0f), null, new uhy(3), o29.d, 0, 0, null, wceVar2, 432, 0, 968);
            jy9.r.t(i6aVar2.e, null, function0, null, xp3.SMALL, false, false, null, null, 0, 0, wceVar2, ((i3 << 3) & 896) | 24624, 0, 4072);
            wceVar = wceVar2;
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ee(this, i6aVar2, function0, o7lVar, i, (byte) 20);
        }
    }
}
