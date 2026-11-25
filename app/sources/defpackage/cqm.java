package defpackage;

import androidx.compose.foundation.b;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.shared.tooltips.domain.Tooltip;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class cqm {
    public static final /* synthetic */ int a = 0;

    static {
        isg.H(new wpm("1:10:20", null, "Time", ""), new wpm("10.05", "mi", "Distance", ""), new wpm("1,250", "ft", "Elev. gain", ""), new wpm("14:30", "/mi", "Pace", ""), new wpm("1.5", "mi", "Remaining", ""), new wpm("15.5", "mph", RtspHeaders.Names.SPEED, ""));
    }

    public static final void a(vpm vpmVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1466250896);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(vpmVar) : wceVar.j(vpmVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            String strC = vpmVar.a(wceVar).c(wceVar, 0);
            String strC2 = vpmVar.c();
            k5x j5xVar = strC2 != null ? new j5x(strC, strC2) : new e5x(null, strC);
            riy riyVar = riy.Size400;
            riy riyVar2 = riy.Size100;
            mx8 mx8Var = zfx.a;
            pjf.l(j5xVar, riyVar, riyVar2, l29.d, null, wceVar, 432, 16);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jr(vpmVar, i, (byte) 22);
        }
    }

    public static final void b(vpm vpmVar, vpm vpmVar2, boolean z, boolean z2, Function0 function0, rk5 rk5Var, int i) {
        float fFloatValue;
        vpmVar.getClass();
        vpmVar2.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(261705285);
        int i2 = i | (wceVar.h(vpmVar) ? 4 : 2) | (wceVar.h(vpmVar2) ? 32 : 16) | (wceVar.i(z) ? 256 : 128) | (wceVar.i(z2) ? 2048 : 1024) | (wceVar.j(function0) ? 16384 : 8192);
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            Tooltip.Navigator.KeepScreenOn keepScreenOn = Tooltip.Navigator.KeepScreenOn.INSTANCE;
            if (!z2) {
                keepScreenOn = null;
            }
            List listK = iz4.k(keepScreenOn);
            l7l l7lVar = l7l.b;
            o7l o7lVarO = o41.O(phw.e(l7lVar, 1.0f));
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarO);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            idu iduVarA2 = hdu.a(al6.b, jy9.l, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf.u.y(vpmVar.a(wceVar), null, null, null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            o7l o7lVarR = phw.r(ut3.H0(phw.g(l7lVar, 36.0f), 24.0f, 0.0f, 2), 1.0f);
            mx8 mx8Var = zfx.a;
            rj3.a(yg8.n(o7lVarR, hz8.d.d(wceVar), bb20.k), wceVar, 0);
            a(vpmVar2, wceVar, (i2 >> 3) & 14);
            wceVar.w(true);
            if (z) {
                wceVar.F0(379368082);
                fFloatValue = ((Number) ((nqw) yg8.h(yg8.U(null, wceVar, 1), 0.5f, 1.0f, uq50.M(uq50.o0(1000, 0, null, 6), y2t.Reverse, 4), null, wceVar, 4536, 8).e).getValue()).floatValue();
                wceVar.w(false);
            } else {
                wceVar.F0(379819783);
                wceVar.w(false);
                fFloatValue = 1.0f;
            }
            long jD = wy8.d.d(wceVar);
            o7l o7lVarN = phw.n(l7lVar, 32.0f);
            owt owtVar = pwt.a;
            o7l o7lVarI = hzg.i(o7lVarN, owtVar);
            boolean z3 = (i2 & 57344) == 16384;
            Object objO0 = wceVar.o0();
            if (z3 || objO0 == qk5.a) {
                objO0 = new k6k(function0, (byte) 6);
                wceVar.R0(objO0);
            }
            o7l o7lVarQ = yg8.Q(b.c(o7lVarI, false, null, null, (Function0) objO0, 15), !listK.isEmpty(), new ege(listK, (byte) 1), wceVar, 0);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarQ);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            fk3 fk3Var = fk3.a;
            rj3.a(yg8.n(a930.k(fk3Var.b(l7lVar), fFloatValue), jD, owtVar), wceVar, 0);
            ofj ofjVar = ofj.p;
            o7l o7lVarA = fk3Var.a(phw.n(l7lVar, 16.0f), jy9.g);
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            ofjVar.o(bx8.B, "Expand stats", o7lVarA, null, null, wceVar, 48, 24);
            wceVar = wceVar;
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ga0(vpmVar, vpmVar2, z, z2, function0, i);
        }
    }

    public static final void c(vpm vpmVar, vpm vpmVar2, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        vpmVar.getClass();
        vpmVar2.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1845675311);
        int i2 = i | (wceVar.h(vpmVar) ? 4 : 2) | (wceVar.h(vpmVar2) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            float f = y29.C;
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = androidx.compose.runtime.b.d(Boolean.TRUE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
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
            vlf.u.y(vpmVar.a(wceVar), null, null, null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            wceVar = wceVar;
            e250.c(new uvh(1.0f, true), null, false, szr.K(-164755317, wceVar, new iy6(f, (Object) vpmVar2, (Object) uhlVar, (byte) 2)), wceVar, 3072, 6);
            o7l o7lVarX = phw.x(l7l.b, 3);
            bpy bpyVar = new bpy(R.string.navigator_bottom_sheet_activation_start);
            mx8 mx8Var = mx8.a;
            zvz.d(bpyVar, function0, true, o7lVarX, ex8.k, a9g.b, false, false, null, wceVar, ((i2 >> 3) & SyslogConstants.LOG_ALERT) | 200064, 448);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqf((Object) vpmVar, (Object) vpmVar2, (Object) function0, (Object) o7lVar, i, (byte) 24);
        }
    }

    public static final void d(tfg tfgVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-243393360);
        int i2 = (wceVar.h(tfgVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            gh5 gh5VarK = szr.K(-1600020401, wceVar, new wu1(tfgVar, (byte) 11));
            int iO = u84.O(24.0f, wceVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = androidx.compose.runtime.b.b(0);
                wceVar.R0(objO0);
            }
            hqw hqwVar = (hqw) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = androidx.compose.runtime.b.b(0);
                wceVar.R0(objO1);
            }
            hqw hqwVar2 = (hqw) objO1;
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = androidx.compose.runtime.b.b(0);
                wceVar.R0(objO2);
            }
            hqw hqwVar3 = (hqw) objO2;
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = androidx.compose.runtime.b.b(0);
                wceVar.R0(objO3);
            }
            hqw hqwVar4 = (hqw) objO3;
            boolean zF = wceVar.f(iO);
            Object objO4 = wceVar.o0();
            if (zF || objO4 == pk5Var) {
                bqm bqmVar = new bqm(iO, hqwVar, hqwVar2, hqwVar3, hqwVar4);
                wceVar.R0(bqmVar);
                objO4 = bqmVar;
            }
            mok mokVar = (mok) objO4;
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, l7l.b);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVar, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            hza.i(6, gh5VarK, wceVar, true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wu1(tfgVar, i, (byte) 12);
        }
    }

    public static final void e(vpm vpmVar, rk5 rk5Var, int i) {
        vpmVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1593524969);
        int i2 = i | (wceVar.h(vpmVar) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            gk5 gk5VarB = vpmVar.b(wceVar).b(wceVar);
            l7l l7lVar = l7l.b;
            o7l o7lVarB = u2j.B(phw.i(phw.v(phw.x(l7lVar, 3), 3), 48.0f, 0.0f, 2), new j3h(vpmVar, (byte) 7), wceVar, 6);
            boolean zJ = wceVar.j(gk5VarB);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new qyj(gk5VarB, (byte) 26);
                wceVar.R0(objO0);
            }
            o7l o7lVarB2 = yhv.b(o7lVarB, (Function1) objO0);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarB2);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            cpy cpyVarA = vpmVar.a(wceVar);
            riy riyVar = riy.Size400;
            g0g g0gVar = dz.a;
            vlfVar.y(cpyVarA, new i730(g0gVar), null, null, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
            String strC = vpmVar.c();
            if (strC == null) {
                wceVar.F0(-2089128441);
                wceVar.w(false);
            } else {
                vlfVar.y(jg3.d(wceVar, -2089128440, strC), new i730(g0gVar), null, null, riy.Size100, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
                wceVar.w(false);
            }
            wceVar.w(true);
            apy apyVarF = dpy.f(vpmVar.getLabel());
            tiy tiyVar = tiy.Size100;
            mx8 mx8Var = zfx.a;
            vlfVar.C(apyVarF, tiyVar, null, null, null, o29.d, 0, 0, null, wceVar, 48, 0, 988);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new w5l(vpmVar, i, (byte) 9);
        }
    }
}
