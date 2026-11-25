package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import ch.qos.logback.core.net.SyslogConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ymz {
    public static final void a(ynz ynzVar, Function0 function0, o7l o7lVar, boolean z, rk5 rk5Var, int i, int i2) {
        boolean z2;
        int i3;
        boolean z3;
        e9g e9gVar = ynzVar.e;
        int i4 = ynzVar.a;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1059025200);
        int i5 = i | (wceVar.h(ynzVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        int i6 = i2 & 8;
        if (i6 != 0) {
            i3 = i5 | 3072;
            z2 = z;
        } else {
            z2 = z;
            i3 = i5 | (wceVar.i(z2) ? 2048 : 1024);
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            boolean z4 = i6 != 0 ? true : z2;
            wceVar.A0(-1964270362, wceVar.b0(wceVar.b0(wceVar.b0(Integer.valueOf(i4), Boolean.valueOf(ynzVar.b)), ynzVar.d), e9gVar));
            zvz.d(new bpy(i4), function0, ynzVar.b, o7lVar, ynzVar.d, e9gVar, z4, false, null, wceVar, (i3 & SyslogConstants.LOG_ALERT) | ((i3 << 3) & 7168) | ((i3 << 9) & 3670016), 384);
            wceVar.w(false);
            z3 = z4;
        } else {
            wceVar.w0();
            z3 = z2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yo5((byte) 2, i, i2, o7lVar, ynzVar, function0, z3);
        }
    }

    public static final void b(vnz vnzVar, Function2 function2, Function1 function1, o7l o7lVar, boolean z, rk5 rk5Var, int i) {
        int i2;
        boolean z2;
        vnzVar.getClass();
        function2.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1380392150);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(vnzVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | (wceVar.j(function2) ? 32 : 16);
        if ((i & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        int i4 = i3 | (wceVar.h(o7lVar) ? 2048 : 1024) | (wceVar.i(z) ? 16384 : 8192);
        if (wceVar.t0(i4 & 1, (i4 & 9363) != 9362)) {
            Unit unit = Unit.a;
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = es6.o;
                wceVar.R0(objO0);
            }
            o7l o7lVarE = phw.e(owx.a(o7lVar, unit, (PointerInputEventHandler) objO0), 1.0f);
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
            l7l l7lVar = l7l.b;
            float f = 1.0f;
            j62.i(phw.e(l7lVar, 1.0f), 0L, 0.0f, wceVar, 6, 14);
            if (vnzVar instanceof unz) {
                wceVar.F0(1013147637);
                o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                zfx.b.getClass();
                e250.c(ut3.G0(o7lVarE2, y29.G, y29.E), null, false, szr.K(-519974638, wceVar, new ml(vnzVar, function2, function1, z)), wceVar, 3072, 6);
                wceVar.w(false);
                z2 = true;
            } else {
                if (!(vnzVar instanceof tnz)) {
                    throw yjx.p(wceVar, -798603029, false);
                }
                wceVar.F0(1017309139);
                o7l o7lVarE3 = phw.e(l7lVar, 1.0f);
                zfx.b.getClass();
                o7l o7lVarG0 = ut3.G0(o7lVarE3, y29.G, y29.E);
                idu iduVarA = hdu.a(new j42(8.0f, true, new e42(jy9.p, (byte) 0)), jy9.m, wceVar, 54);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarG0);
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
                bx9 bx9Var = biw.a;
                jy9 jy9Var = jy9.G;
                if (1.0f <= 0.0d) {
                    emg.a("invalid weight; must be greater than zero");
                }
                jy9Var.F(phw.g(new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 40.0f), 50.0f, false, wceVar, 48, 4);
                if (1.0f <= 0.0d) {
                    emg.a("invalid weight; must be greater than zero");
                }
                if (1.0f > Float.MAX_VALUE) {
                    f = Float.MAX_VALUE;
                }
                z2 = true;
                jy9Var.F(phw.g(new uvh(f, true), 40.0f), 50.0f, false, wceVar, 48, 4);
                wceVar.w(true);
                wceVar.w(false);
            }
            wceVar.w(z2);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mkb(vnzVar, function2, function1, o7lVar, z, i);
        }
    }
}
