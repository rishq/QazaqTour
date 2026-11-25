package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class upr {
    public static final owt a = pwt.a;
    public static final float b = 7.5f;
    public static final float c = 2.5f;
    public static final float d = 10.0f;
    public static final float e = 5.0f;
    public static final float f = 6.0f;
    public static final j210 g = uq50.o0(300, 0, wx9.d, 2);

    public static final void a(ypr yprVar, long j, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-486016981);
        int i2 = i | (wceVar2.j(yprVar) ? 4 : 2) | (wceVar2.g(j) ? 32 : 16);
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            Object obj = objO0;
            if (objO0 == pk5Var) {
                v71 v71VarA = z71.a();
                v71VarA.k(1);
                wceVar2.R0(v71VarA);
                obj = v71VarA;
            }
            v71 v71Var = (v71) obj;
            boolean zH = wceVar2.h(yprVar);
            Object objO1 = wceVar2.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = pqw.b(new tpr(yprVar, (byte) 0));
                wceVar2.R0(objO1);
            }
            w5x w5xVarB = ub1.b(((Number) ((w5x) objO1).getValue()).floatValue(), g, null, wceVar2, 48, 28);
            wce wceVar3 = wceVar2;
            Object objO2 = wceVar3.o0();
            if (objO2 == pk5Var) {
                objO2 = new exq((byte) 25);
                wceVar3.R0(objO2);
            }
            o7lVar2 = o7lVar;
            o7l o7lVarC = yhv.c(o7lVar2, false, (Function1) objO2);
            boolean zJ = wceVar3.j(yprVar) | wceVar3.h(w5xVarB) | ((i2 & SyslogConstants.LOG_ALERT) == 32) | wceVar3.j(v71Var);
            Object objO3 = wceVar3.o0();
            if (zJ || objO3 == pk5Var) {
                rg3 rg3Var = new rg3((Object) yprVar, (Object) w5xVarB, j, (Object) v71Var, (byte) 7);
                wceVar3.R0(rg3Var);
                objO3 = rg3Var;
            }
            o41.a(0, wceVar3, o7lVarC, (Function1) objO3);
            wceVar = wceVar3;
        } else {
            o7lVar2 = o7lVar;
            wce wceVar4 = wceVar2;
            wceVar4.w0();
            wceVar = wceVar4;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d51(yprVar, j, o7lVar2, i, (byte) 2);
        }
    }

    public static final void b(final boolean z, final ypr yprVar, final o7l o7lVar, long j, long j2, rk5 rk5Var, final int i) {
        final long j3;
        final long j4;
        int i2;
        long j5;
        long jB;
        vz4 vz4Var;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(308716636);
        int i3 = i | (wceVar.i(z) ? 4 : 2) | (wceVar.j(yprVar) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128) | 205824;
        if (wceVar.t0(i3 & 1, (74899 & i3) != 74898)) {
            wceVar.y0();
            if ((i & 1) == 0 || wceVar.R()) {
                long jF = ((t05) wceVar.n(u05.a)).f();
                i2 = i3 & (-64513);
                j5 = jF;
                jB = u05.b(jF, wceVar);
            } else {
                wceVar.w0();
                i2 = i3 & (-64513);
                j5 = j;
                jB = j2;
            }
            wceVar.x();
            int i4 = i2 & 14;
            boolean zH = (i4 == 4) | wceVar.h(yprVar);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = pqw.b(new ru5(z, yprVar, (byte) 4));
                wceVar.R0(objO0);
            }
            w5x w5xVar = (w5x) objO0;
            mm8 mm8Var = (mm8) wceVar.n(n2a.a);
            if (mm8Var == null) {
                wceVar.F0(1453038224);
                wceVar.w(false);
                vz4Var = null;
            } else {
                wceVar.F0(323966865);
                long jA = mm8Var.a(j5, f, wceVar, 48);
                wceVar.w(false);
                vz4Var = new vz4(jA);
            }
            long j6 = vz4Var != null ? vz4Var.a : j5;
            o7l o7lVarZ = ln1.Z(yg8.z(phw.n(o7lVar, 40.0f), new exq((byte) 26)), new ucr(yprVar, (byte) 3));
            float f2 = ((Boolean) w5xVar.getValue()).booleanValue() ? f : 0.0f;
            owt owtVar = a;
            o7l o7lVarN = yg8.n(isg.X(o7lVarZ, f2, owtVar, true, 24), j6, owtVar);
            mok mokVarC = rj3.c(jy9.c, false);
            int iQ0 = al6.q0(wceVar);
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
            wa1 wa1Var = ik5.j;
            if (wceVar.S || !Intrinsics.f(wceVar.o0(), Integer.valueOf(iQ0))) {
                u.z(iQ0, wceVar, iQ0, wa1Var);
            }
            h7z.f(wceVar, o7lVarF, ik5.d);
            long j7 = jB;
            keh.f(Boolean.valueOf(z), null, uq50.o0(100, 0, null, 6), null, szr.K(1853731063, wceVar, new wef(j7, yprVar)), wceVar, i4 | 24960, 10);
            wceVar = wceVar;
            wceVar.w(true);
            j4 = j7;
            j3 = j5;
        } else {
            wceVar.w0();
            j3 = j;
            j4 = j2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(z, yprVar, o7lVar, j3, j4, i) { // from class: spr
                public final /* synthetic */ boolean b;
                public final /* synthetic */ ypr c;
                public final /* synthetic */ o7l d;
                public final /* synthetic */ long e;
                public final /* synthetic */ long f;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(65);
                    upr.b(this.b, this.c, this.d, this.e, this.f, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static final void c(yr9 yr9Var, v71 v71Var, zis zisVar, long j, float f2, i62 i62Var) {
        v71Var.j();
        v71Var.g(0.0f, 0.0f);
        float f3 = d;
        float fX0 = yr9Var.x0(f3);
        float f4 = i62Var.c;
        v71Var.f(fX0 * f4, 0.0f);
        v71Var.f((yr9Var.x0(f3) * f4) / 2.0f, yr9Var.x0(e) * f4);
        float fMin = Math.min(zisVar.c - zisVar.a, zisVar.d - zisVar.b) / 2.0f;
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (zisVar.c() >> 32)) + fMin) - ((yr9Var.x0(f3) * f4) / 2.0f);
        float fX1 = (yr9Var.x0(c) / 2.0f) + Float.intBitsToFloat((int) (zisVar.c() & 4294967295L));
        v71Var.l((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fX1)) & 4294967295L));
        v71Var.d();
        float f5 = i62Var.b;
        long jH0 = yr9Var.H0();
        rt60 rt60VarB0 = yr9Var.B0();
        long jO = rt60VarB0.o();
        rt60VarB0.k().q();
        try {
            ((s0f) rt60VarB0.b).z(jH0, f5);
            yr9.L(yr9Var, v71Var, j, f2, null, 56);
        } finally {
            u.D(rt60VarB0, jO);
        }
    }
}
