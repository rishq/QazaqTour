package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class awz {
    static {
        w5u w5uVar = yvz.f;
        yvz.i.getClass();
    }

    public static final void a(uvz uvzVar, Function1 function1, o7l o7lVar, float f, rk5 rk5Var, int i) {
        int i2;
        Function1 function2;
        uvz uvzVar2;
        l7l l7lVar;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(3150873);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(uvzVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.e(24.0f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.e(f) ? 16384 : 8192;
        }
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            int iB = (int) (((i2i) ((e430) wceVar.n(lm5.u))).b() & 4294967295L);
            float fX0 = ((j39) wceVar.n(lm5.h)).x0(f);
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarM = yg8.m(o7lVarE, ofj.M(iz4.j(new vz4(py8.d.d(wceVar)), new vz4(ay8.d.d(wceVar))), 0.0f, 0.0f, 14), null, 0.0f, 6);
            zfx.b.getClass();
            float f2 = y29.G;
            o7l o7lVarH0 = ut3.H0(o7lVarM, 0.0f, f2, 1);
            ia3 ia3Var = jy9.p;
            g42 g42Var = al6.d;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            int i3 = i2;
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
            l7l l7lVar2 = l7l.b;
            o7l o7lVarH1 = ut3.H0(l7lVar2, 24.0f, 0.0f, 2);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarH1);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new kbx(uhlVar, (byte) 10);
                wceVar.R0(objO1);
            }
            rzi.y(zBooleanValue, eo1.F(l7lVar2, new ugr((Function1) objO1, iB, fX0)), 0, 0, 0, wceVar, 0, 28);
            uvzVar2 = uvzVar;
            c5w c5wVar = uvzVar2.h;
            if (c5wVar == null) {
                wceVar.F0(1830422054);
                wceVar.w(false);
            } else {
                wceVar.F0(1830422055);
                r2j.u(c5wVar, ut3.J0(l7lVar2, 0.0f, f2, 0.0f, 0.0f, 13), wceVar, 0, 0);
                Unit unit = Unit.a;
                wceVar.w(false);
            }
            vlf vlfVar = vlf.u;
            vlfVar.y(uvzVar2.a, ut3.J0(l7lVar2, 0.0f, f2, 0.0f, 0.0f, 13), new uhy(3), null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1000);
            o7l o7lVarJ0 = ut3.J0(l7lVar2, 0.0f, y29.C, 0.0f, 0.0f, 13);
            vlfVar.I(uvzVar2.b, o7lVarJ0, new uhy(3), o29.d, uiy.Size150, 0, 0, null, null, null, wceVar, 24576, 0, 992);
            wce wceVar2 = wceVar;
            cpy cpyVar = uvzVar2.e;
            if (cpyVar == null) {
                wceVar2.F0(1831266246);
                wceVar2.w(false);
            } else {
                wceVar2.F0(1831266247);
                vlfVar.I(cpyVar, ut3.J0(l7lVar2, 0.0f, f2, 0.0f, 0.0f, 13), new uhy(3), null, uiy.Size200, 0, 0, null, null, null, wceVar2, 24576, 0, 1000);
                wceVar2 = wceVar2;
                Unit unit2 = Unit.a;
                wceVar2.w(false);
            }
            f5w f5wVar = uvzVar2.g;
            if (f5wVar == null) {
                wceVar2.F0(1831603836);
                wceVar2.w(false);
                l7lVar = l7lVar2;
            } else {
                wceVar2.F0(1831603837);
                l7lVar = l7lVar2;
                qri.t(f5wVar, ut3.J0(l7lVar, 0.0f, f2, 0.0f, 0.0f, 13), wceVar2, 0, 0);
                Unit unit3 = Unit.a;
                wceVar2.w(false);
            }
            jy9 jy9Var = jy9.r;
            o7l o7lVarJ1 = ut3.J0(l7lVar, 0.0f, f2, 0.0f, 0.0f, 13);
            l7l l7lVar3 = l7lVar;
            cpy cpyVar2 = uvzVar2.c;
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            boolean z = i4 == 32;
            Object objO2 = wceVar2.o0();
            if (z || objO2 == pk5Var) {
                objO2 = new itz(function1, (byte) 5);
                wceVar2.R0(objO2);
            }
            wce wceVar3 = wceVar2;
            jy9Var.t(cpyVar2, cpyVar2, (Function0) objO2, o7lVarJ1, null, false, false, null, null, 0, 0, wceVar3, 0, 0, 4080);
            wceVar = wceVar3;
            if (uvzVar2.f) {
                wceVar.F0(1832195565);
                vlfVar.I(new bpy(R.string.mod_upsell_sticky_subtitle_default), ut3.J0(l7lVar3, 0.0f, y29.E, 0.0f, 0.0f, 13), new uhy(3), null, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 1000);
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                wceVar.F0(1832501597);
                wceVar.w(false);
            }
            wceVar.w(true);
            if (uvzVar2.d.b.isEmpty()) {
                function2 = function1;
                wceVar.F0(547542931);
                wceVar.w(false);
            } else {
                wceVar.F0(546860621);
                tfg tfgVar = uvzVar2.d;
                o7l o7lVarJ2 = ut3.J0(l7lVar3, 0.0f, y29.H, 0.0f, 0.0f, 13);
                boolean z2 = i4 == 32;
                Object objO3 = wceVar.o0();
                if (z2 || objO3 == pk5Var) {
                    function2 = function1;
                    objO3 = new chy(function2, (byte) 9);
                    wceVar.R0(objO3);
                } else {
                    function2 = function1;
                }
                Function1 function3 = (Function1) objO3;
                boolean z3 = i4 == 32;
                Object objO4 = wceVar.o0();
                if (z3 || objO4 == pk5Var) {
                    objO4 = new s5p(function2, (byte) 18);
                    wceVar.R0(objO4);
                }
                cl10.a(tfgVar, o7lVarJ2, function3, (Function2) objO4, wceVar, (i3 >> 3) & SyslogConstants.LOG_ALERT);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            function2 = function1;
            uvzVar2 = uvzVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ov1(uvzVar2, function2, o7lVar, f, i, (byte) 9);
        }
    }
}
