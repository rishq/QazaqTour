package defpackage;

import androidx.compose.foundation.b;
import ch.qos.logback.core.net.SyslogConstants;
import java.util.WeakHashMap;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class tqi {
    public static final owt a;

    static {
        float f = y29.n;
        a = pwt.d(f, f, 0.0f, 0.0f, 12);
    }

    public static final void a(z110 z110Var, Function0 function0, rk5 rk5Var, int i) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1011030430);
        int i2 = (wceVar2.h(z110Var) ? 4 : 2) | i | (wceVar2.j(function0) ? 32 : 16);
        if (wceVar2.t0(i2 & 1, (i2 & 19) != 18)) {
            ja3 ja3Var = jy9.m;
            float f = y29.E;
            j42 j42Var = new j42(f, true, new b31((byte) 25));
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            mx8 mx8Var = zfx.a;
            long jD = vy8.d.d(wceVar2);
            owt owtVar = a;
            o7l o7lVarG0 = ut3.G0(b.c(hzg.i(yg8.n(o7lVarE, jD, owtVar), owtVar), false, null, null, function0, 15), y29.G, f);
            idu iduVarA = hdu.a(j42Var, ja3Var, wceVar2, 48);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarG0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            wceVar = wceVar2;
            coj.c(kdu.a, z110Var, null, 0.0f, 0, wceVar, 6 | ((i2 << 3) & SyslogConstants.LOG_ALERT), 14);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new voh(z110Var, function0, i, (byte) 10);
        }
    }

    public static final void b(z110 z110Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-84598577);
        int i2 = (wceVar.h(z110Var) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarE, py8.d.d(wceVar), bb20.k);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            ja3 ja3Var = jy9.m;
            j42 j42Var = new j42(y29.E, true, new b31((byte) 25));
            o7l o7lVarG0 = ut3.G0(phw.e(l7lVar, 1.0f), y29.G, y29.D);
            idu iduVarA = hdu.a(j42Var, ja3Var, wceVar, 48);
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
            coj.c(kdu.a, z110Var, o29.d, 0.7f, 0, wceVar, 3078 | ((i2 << 3) & SyslogConstants.LOG_ALERT), 8);
            wceVar.w(true);
            doj.e(0, 1, wceVar, null);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pbf(z110Var, i, (byte) 17);
        }
    }

    /* JADX WARN: Type inference failed for: r3v22, types: [g4v, j210, u2d] */
    public static final void c(tfg tfgVar, boolean z, Function0 function0, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        Continuation continuation;
        boolean z2;
        e1i e1iVar;
        tfgVar.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1920784749);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(tfgVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.j(function1) ? 2048 : 1024;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 1171) != 1170)) {
            Boolean boolValueOf = Boolean.valueOf(z);
            int i3 = i2 & 14;
            boolean z3 = i3 == 4;
            int i4 = i2 & SyslogConstants.LOG_ALERT;
            int i5 = i2 & 896;
            boolean z4 = z3 | (i4 == 32) | (i5 == 256);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z4 || objO0 == pk5Var) {
                objO0 = new lki(tfgVar, z, function0, (Continuation) null);
                wceVar2.R0(objO0);
            }
            isg.m(tfgVar, boolValueOf, (Function2) objO0, wceVar2);
            Boolean boolValueOf2 = Boolean.valueOf(z);
            int i6 = i2 & 7168;
            boolean z5 = (i3 == 4) | (i4 == 32) | (i6 == 2048);
            Object objO1 = wceVar2.o0();
            if (z5 || objO1 == pk5Var) {
                objO1 = new lki(z, tfgVar, function1, (Continuation) null);
                wceVar2.R0(objO1);
            }
            isg.k(wceVar2, boolValueOf2, (Function2) objO1);
            boolean z6 = (i6 == 2048) | (i5 == 256);
            Object objO2 = wceVar2.o0();
            if (z6 || objO2 == pk5Var) {
                objO2 = new p07(function1, function0, (byte) 4);
                wceVar2.R0(objO2);
            }
            Function0 function2 = (Function0) objO2;
            boolean zH = (i6 == 2048) | wceVar2.h(function2);
            Object objO3 = wceVar2.o0();
            if (zH || objO3 == pk5Var) {
                objO3 = new p07(function1, function2, (byte) 5);
                wceVar2.R0(objO3);
            }
            Function0 function3 = (Function0) objO3;
            e1i e1iVarA = h1i.a(0, 0, wceVar2, 3);
            Boolean boolValueOf3 = Boolean.valueOf(z);
            boolean zH2 = (i6 == 2048) | (i4 == 32) | wceVar2.h(e1iVarA);
            Object objO4 = wceVar2.o0();
            if (zH2 || objO4 == pk5Var) {
                continuation = null;
                z2 = false;
                q93 q93Var = new q93(z, (Object) function1, (Object) e1iVarA, continuation, (byte) 8);
                e1iVar = e1iVarA;
                wceVar2.R0(q93Var);
                objO4 = q93Var;
            } else {
                e1iVar = e1iVarA;
                continuation = null;
                z2 = false;
            }
            isg.k(wceVar2, boolValueOf3, (Function2) objO4);
            WeakHashMap weakHashMap = p530.x;
            float fA = uq50.j(wsy.a(wceVar2).e, wceVar2).a();
            if (z && !tfgVar.b.isEmpty()) {
                z2 = true;
            }
            int iO = u84.O(y29.E, wceVar2) * 2;
            int iB = (int) (((i2i) ((e430) wceVar2.n(lm5.u))).b() >> 32);
            float f = iB - iO;
            if (iB < 1) {
                iB = 1;
            }
            float f2 = f / iB;
            if (z2) {
                f2 = 1.0f;
            }
            ?? r3 = continuation;
            w5x w5xVarB = ub1.b(f2, null, null, wceVar2, 0, 30);
            ipa ipaVarA = bpa.e(r3, r3, 13).a(bpa.f(r3, 3));
            w1b w1bVarA = bpa.l(r3, r3, 13).a(bpa.g(r3, 3));
            boolean zH3 = wceVar2.h(w5xVarB);
            Object objO5 = wceVar2.o0();
            if (zH3 || objO5 == pk5Var) {
                objO5 = new u03(w5xVarB, (byte) 14);
                wceVar2.R0(objO5);
            }
            wceVar = wceVar2;
            j740.g(z2, ln1.Z(l7l.b, (Function1) objO5), ipaVarA, w1bVarA, null, szr.K(726902341, wceVar2, new dc4(function2, tfgVar, fA, e1iVar, function3)), wceVar, 200064, 16);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ae1((Object) tfgVar, z, (Object) function0, (b4e) function1, i, (byte) 12);
        }
    }
}
