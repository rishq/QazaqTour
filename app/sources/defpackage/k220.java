package defpackage;

import androidx.compose.foundation.b;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class k220 {
    public static final float a = m8g.ExtraSmall.mo568getMeasurementD9Ej5fM();
    public static final float b = 54.0f;
    public static final float c = 6.0f;
    public static final float d = 3.0f;
    public static final float e = 11.0f;

    public static final void a(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(319531640);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            float f = a;
            l7l l7lVar = l7l.b;
            o7l o7lVarN = phw.n(l7lVar, f);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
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
            o7l o7lVarI = hzg.i(phw.n(l7lVar, e), pwt.a);
            mx8 mx8Var = zfx.a;
            rj3.a(yg8.n(o7lVarI, l29.d.d(wceVar), bb20.k), wceVar, 0);
            ofj ofjVar = ofj.p;
            m8g m8gVar = m8g.ExtraSmall;
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            ofjVar.h(bx8.s, null, null, m8gVar, jz8.d, wceVar, 3120, 4);
            wceVar.w(true);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cxt(o7lVar, i, (byte) 21);
        }
    }

    public static final void b(float f, int i, rk5 rk5Var, o7l o7lVar) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-407754919);
        int i2 = (wceVar.e(f) ? 4 : 2) | i | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            mx8 mx8Var = zfx.a;
            long jD = o09.d.d(wceVar);
            long jD2 = jz8.d.d(wceVar);
            float f2 = a;
            o7lVar2 = l7l.b;
            o7l o7lVarN = phw.n(o7lVar2, f2);
            boolean zG = wceVar.g(jD) | ((i2 & 14) == 4) | wceVar.g(jD2);
            Object objO0 = wceVar.o0();
            if (zG || objO0 == qk5.a) {
                nk4 nk4Var = new nk4(jD, f, jD2, (byte) 4);
                wceVar.R0(nk4Var);
                objO0 = nk4Var;
            }
            o41.a(0, wceVar, o7lVarN, (Function1) objO0);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new h90(f, o7lVar2, i, (byte) 5);
        }
    }

    public static final void c(int i, int i2, Function0 function0, o7l o7lVar, rk5 rk5Var, int i3) {
        o7l o7lVar2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1023589044);
        int i4 = i3 | (wceVar.f(i) ? 4 : 2) | (wceVar.f(i2) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | 3072;
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            boolean z = ((i4 & SyslogConstants.LOG_ALERT) == 32) | ((i4 & 14) == 4);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = Float.valueOf(ixr.c(i2 > 0 ? i / i2 : 0.0f, 0.0f, 1.0f));
                wceVar.R0(objO0);
            }
            float fFloatValue = ((Number) objO0).floatValue();
            boolean z2 = 1 <= i2 && i2 <= i;
            float f = y29.t;
            l7l l7lVar = l7l.b;
            o7l o7lVarT = phw.t(phw.i(l7lVar, f, 0.0f, 2), b, 0.0f, 2);
            owt owtVar = pwt.a;
            o7l o7lVarI = hzg.i(o7lVarT, owtVar);
            mx8 mx8Var = zfx.a;
            o7l o7lVarC = b.c(uq50.m(yg8.n(o7lVarI, fy8.d.d(wceVar), bb20.k), 1.0f, gz8.d.d(wceVar), owtVar), false, uq50.d0(wceVar, R.string.saved_list_progress_show_on_click_label), new put(0), function0, 9);
            zfx.b.getClass();
            float f2 = y29.D;
            float f3 = y29.E;
            float f4 = y29.C;
            o7l o7lVarI0 = ut3.I0(o7lVarC, f2, f4, f3, f4);
            idu iduVarA = hdu.a(new j42(c, true, new b31((byte) 25)), jy9.m, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarI0);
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
            if (z2) {
                wceVar.F0(1602494751);
                a(null, wceVar, 0);
                wceVar.w(false);
            } else if (i == 0) {
                wceVar.F0(1602496418);
                d(null, wceVar, 0);
                wceVar.w(false);
            } else {
                wceVar.F0(1602497691);
                b(fFloatValue, 0, wceVar, null);
                wceVar.w(false);
            }
            vlf.u.J(dpy.i(R.plurals.saved_list_progress_button_completed, i, dpy.f(String.valueOf(i))), null, null, null, viy.Size100, 2, 1, null, null, null, wceVar, 1794048, 910);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ct9(i, i2, function0, o7lVar2, i3);
        }
    }

    public static final void d(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2022431048);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            ofj ofjVar = ofj.p;
            m8g m8gVar = m8g.ExtraSmall;
            w8g w8gVar = new w8g(R.drawable.ic_denali_check_circle_fade);
            mx8 mx8Var = zfx.a;
            l29 l29Var = l29.d;
            l7l l7lVar = l7l.b;
            ofjVar.o(w8gVar, null, l7lVar, m8gVar, l29Var, wceVar, 3504, 0);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cxt(o7lVar, i, (byte) 22);
        }
    }
}
