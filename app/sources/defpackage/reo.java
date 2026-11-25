package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class reo {
    public static final /* synthetic */ int a = 0;

    static {
        roy.g(8);
    }

    public static final void a(final vly vlyVar, final Function1 function1, final o7l o7lVar, final boolean z, final ioy ioyVar, final Function2 function2, final Function2 function3, final boolean z2, final np20 np20Var, final fih fihVar, final dih dihVar, final boolean z3, final int i, final int i2, final rwv rwvVar, final mr8 mr8Var, rk5 rk5Var, final int i3, final int i4) {
        final vly vlyVar2;
        int i5;
        int i6;
        wce wceVar;
        long j;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-365650761);
        if ((i3 & 6) == 0) {
            vlyVar2 = vlyVar;
            i5 = (wceVar2.h(vlyVar2) ? 4 : 2) | i3;
        } else {
            vlyVar2 = vlyVar;
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= wceVar2.j(function1) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= wceVar2.i(z) ? 2048 : 1024;
        }
        int i7 = i5 | 24576;
        int i8 = i3 & 196608;
        int i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        if (i8 == 0) {
            i7 |= wceVar2.h(ioyVar) ? 131072 : 65536;
        }
        int i10 = i7 | 1572864;
        if ((i3 & 12582912) == 0) {
            i10 |= wceVar2.j(function2) ? 8388608 : 4194304;
        }
        int i11 = i10 | 100663296;
        if ((i3 & 805306368) == 0) {
            i11 |= wceVar2.j(function3) ? 536870912 : 268435456;
        }
        int i12 = i11;
        if ((i4 & 6) == 0) {
            i6 = (wceVar2.i(z2) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= wceVar2.h(np20Var) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= wceVar2.h(fihVar) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= wceVar2.h(dihVar) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 |= wceVar2.i(z3) ? 16384 : 8192;
        }
        if ((i4 & 196608) == 0) {
            if (wceVar2.f(i)) {
                i9 = 131072;
            }
            i6 |= i9;
        }
        if ((i4 & 1572864) == 0) {
            i6 |= wceVar2.f(i2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        int i13 = i6 | 12582912;
        if ((i4 & 100663296) == 0) {
            i13 |= wceVar2.h(rwvVar) ? 67108864 : 33554432;
        }
        if ((i4 & 805306368) == 0) {
            i13 |= wceVar2.h(mr8Var) ? 536870912 : 268435456;
        }
        int i14 = i13;
        if (wceVar2.t0(i12 & 1, ((i12 & 306783379) == 306783378 && (i14 & 306783379) == 306783378) ? false : true)) {
            wceVar2.y0();
            if ((i3 & 1) != 0 && !wceVar2.R()) {
                wceVar2.w0();
            }
            wceVar2.x();
            wceVar2.F0(-1063705564);
            Object objO0 = wceVar2.o0();
            if (objO0 == qk5.a) {
                objO0 = u.d(wceVar2);
            }
            final lgl lglVar = (lgl) objO0;
            wceVar2.C();
            wceVar2.F0(796976005);
            long jB = ioyVar.b();
            if (jB != 16) {
                j = jB;
            } else {
                wceVar2.F0(9804418);
                uhl uhlVarN0 = al6.N0(new vz4(z ? mr8Var.a : mr8Var.b), wceVar2);
                wceVar2.C();
                j = ((vz4) uhlVarN0.getValue()).a;
            }
            wceVar2.C();
            ioy ioyVarD = ioyVar.d(new ioy(j, 0L, null, null, null, 0L, null, 0, 0L, null, null, 0, 16777214));
            wceVar2.F0(-1062848941);
            wceVar2.C();
            o7l o7lVarD = o7lVar.d(l7l.b);
            String strG = o41.G(wceVar2, 3);
            if (z2) {
                o7lVarD = yhv.c(o7lVarD, false, new to4(strG, (byte) 2));
            }
            o7l o7lVarA = phw.a(o7lVarD, 280.0f, 56.0f);
            wceVar2.F0(-1446422485);
            uhl uhlVarN1 = al6.N0(new vz4(z2 ? mr8Var.d : mr8Var.c), wceVar2);
            wceVar2.C();
            int i15 = i14 << 12;
            wceVar = wceVar2;
            r83.a(vlyVar, function1, o7lVarA, z, ioyVarD, fihVar, dihVar, z3, i, i2, np20Var, null, lglVar, new wrw(((vz4) uhlVarN1.getValue()).a), szr.K(-1881867558, wceVar2, new y3e() { // from class: oeo
                @Override // defpackage.y3e
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Function2 function4 = (Function2) obj;
                    rk5 rk5Var2 = (rk5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((wce) rk5Var2).j(function4) ? 4 : 2;
                    }
                    wce wceVar3 = (wce) rk5Var2;
                    if (wceVar3.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                        ofj ofjVar = ofj.y;
                        String str = vlyVar2.a.c;
                        boolean z4 = z;
                        boolean z5 = z2;
                        lgl lglVar2 = lglVar;
                        mr8 mr8Var2 = mr8Var;
                        rwv rwvVar2 = rwvVar;
                        ofjVar.q(str, function4, z4, z3, np20Var, lglVar2, z5, function2, function3, rwvVar2, mr8Var2, null, szr.K(-185364670, wceVar3, new ga0(z4, z5, lglVar2, mr8Var2, rwvVar2)), wceVar3, (iIntValue << 3) & SyslogConstants.LOG_ALERT);
                    } else {
                        wceVar3.w0();
                    }
                    return Unit.a;
                }
            }), wceVar, (i12 & 64638) | (3670016 & i15) | (29360128 & i15) | (234881024 & i15) | (i15 & 1879048192), ((i14 >> 18) & 14) | 196608 | (i14 & SyslogConstants.LOG_ALERT));
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: peo
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i3 | 1);
                    int iI1 = p45.i0(i4);
                    reo.a(vlyVar, function1, o7lVar, z, ioyVar, function2, function3, z2, np20Var, fihVar, dihVar, z3, i, i2, rwvVar, mr8Var, (rk5) obj, iI0, iI1);
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(final o7l o7lVar, Function2 function2, y3e y3eVar, Function2 function3, final Function2 function4, final Function2 function5, final boolean z, final float f, final Function1 function1, final gh5 gh5Var, final aso asoVar, rk5 rk5Var, final int i) {
        int i2;
        Function2 function6;
        y3e y3eVar2;
        final Function2 function7;
        y3e y3eVar3;
        Function2 function8;
        Function2 function9 = function3;
        ka3 ka3Var = jy9.g;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(36320288);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(y3eVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function9) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.j(function4) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.j(function5) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar.i(z) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= wceVar.e(f) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= wceVar.j(function1) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= wceVar.j(gh5Var) ? 536870912 : 268435456;
        }
        int i3 = i2;
        char c = wceVar.h(asoVar) ? (char) 4 : (char) 2;
        if (wceVar.t0(i3 & 1, ((i2 & 306783379) == 306783378 && (c & 3) == 2) ? false : true)) {
            boolean z2 = ((i3 & 234881024) == 67108864) | ((i3 & 3670016) == 1048576) | ((i3 & 29360128) == 8388608) | ((c & 14) == 4);
            Object objO0 = wceVar.o0();
            if (z2 || objO0 == qk5.a) {
                objO0 = new teo(function1, z, f, asoVar);
                wceVar.R0(objO0);
            }
            teo teoVar = (teo) objO0;
            huh huhVar = (huh) wceVar.n(lm5.n);
            int iQ0 = al6.q0(wceVar);
            q2q q2qVarP = wceVar.P();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.U()) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, teoVar, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            wa1 wa1Var3 = ik5.j;
            if (wceVar.U() || !Intrinsics.f(wceVar.o0(), Integer.valueOf(iQ0))) {
                u.z(iQ0, wceVar, iQ0, wa1Var3);
            }
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            gh5Var.invoke(wceVar, Integer.valueOf((i3 >> 27) & 14));
            l7l l7lVar = l7l.b;
            if (function4 != null) {
                wceVar.F0(1336978507);
                o7l o7lVarH = hzg.H(l7lVar, "Leading");
                bx9 bx9Var = lvg.a;
                o7l o7lVarD = o7lVarH.d(q4l.c);
                mok mokVarC = rj3.c(ka3Var, false);
                int iQ1 = al6.q0(wceVar);
                q2q q2qVarP2 = wceVar.P();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarD);
                wceVar.J0();
                if (wceVar.U()) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC, wa1Var);
                h7z.f(wceVar, q2qVarP2, wa1Var2);
                if (wceVar.U() || !Intrinsics.f(wceVar.o0(), Integer.valueOf(iQ1))) {
                    u.z(iQ1, wceVar, iQ1, wa1Var3);
                }
                h7z.f(wceVar, o7lVarF2, wa1Var4);
                function4.invoke(wceVar, Integer.valueOf((i3 >> 12) & 14));
                wceVar.z();
                wceVar.C();
            } else {
                wceVar.F0(1337224523);
                wceVar.C();
            }
            if (function5 != null) {
                wceVar.F0(1337267241);
                o7l o7lVarH2 = hzg.H(l7lVar, "Trailing");
                bx9 bx9Var2 = lvg.a;
                o7l o7lVarD2 = o7lVarH2.d(q4l.c);
                mok mokVarC2 = rj3.c(ka3Var, false);
                int iQ2 = al6.q0(wceVar);
                q2q q2qVarP3 = wceVar.P();
                o7l o7lVarF3 = e78.F(wceVar, o7lVarD2);
                wceVar.J0();
                if (wceVar.U()) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC2, wa1Var);
                h7z.f(wceVar, q2qVarP3, wa1Var2);
                if (wceVar.U() || !Intrinsics.f(wceVar.o0(), Integer.valueOf(iQ2))) {
                    u.z(iQ2, wceVar, iQ2, wa1Var3);
                }
                h7z.f(wceVar, o7lVarF3, wa1Var4);
                function5.invoke(wceVar, Integer.valueOf((i3 >> 15) & 14));
                wceVar.z();
                wceVar.C();
            } else {
                wceVar.F0(1337515179);
                wceVar.C();
            }
            float fZ = ut3.Z(asoVar, huhVar);
            float fY = ut3.Y(asoVar, huhVar);
            if (function4 != null) {
                fZ -= 12.0f;
                if (fZ < 0.0f) {
                    fZ = 0.0f;
                }
            }
            float f2 = fZ;
            if (function5 != null) {
                fY -= 12.0f;
                if (fY < 0.0f) {
                    fY = 0.0f;
                }
            }
            o7l o7lVarJ0 = ut3.J0(l7lVar, f2, 0.0f, fY, 0.0f, 10);
            if (y3eVar != null) {
                wceVar.F0(1338367152);
                y3e y3eVar4 = y3eVar;
                y3eVar4.invoke(hzg.H(l7lVar, "Hint").d(o7lVarJ0), wceVar, Integer.valueOf((i3 >> 3) & SyslogConstants.LOG_ALERT));
                wceVar.C();
                y3eVar3 = y3eVar4;
            } else {
                y3eVar3 = y3eVar;
                wceVar.F0(1338454603);
                wceVar.C();
            }
            o7l o7lVarD3 = hzg.H(l7lVar, "TextField").d(o7lVarJ0);
            ka3 ka3Var2 = jy9.c;
            mok mokVarC3 = rj3.c(ka3Var2, true);
            int iQ3 = al6.q0(wceVar);
            q2q q2qVarP4 = wceVar.P();
            o7l o7lVarF4 = e78.F(wceVar, o7lVarD3);
            wceVar.J0();
            if (wceVar.U()) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC3, wa1Var);
            h7z.f(wceVar, q2qVarP4, wa1Var2);
            if (wceVar.U() || !Intrinsics.f(wceVar.o0(), Integer.valueOf(iQ3))) {
                u.z(iQ3, wceVar, iQ3, wa1Var3);
            }
            h7z.f(wceVar, o7lVarF4, wa1Var4);
            Function2 function10 = function2;
            function10.invoke(wceVar, Integer.valueOf((i3 >> 3) & 14));
            wceVar.z();
            if (function3 != null) {
                wceVar.F0(1338685429);
                o7l o7lVarH3 = hzg.H(l7lVar, "Label");
                mok mokVarC4 = rj3.c(ka3Var2, false);
                int iQ4 = al6.q0(wceVar);
                q2q q2qVarP5 = wceVar.P();
                o7l o7lVarF5 = e78.F(wceVar, o7lVarH3);
                wceVar.J0();
                if (wceVar.U()) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC4, wa1Var);
                h7z.f(wceVar, q2qVarP5, wa1Var2);
                if (wceVar.U() || !Intrinsics.f(wceVar.o0(), Integer.valueOf(iQ4))) {
                    u.z(iQ4, wceVar, iQ4, wa1Var3);
                }
                h7z.f(wceVar, o7lVarF5, wa1Var4);
                Function2 function11 = function3;
                function11.invoke(wceVar, Integer.valueOf((i3 >> 9) & 14));
                wceVar.z();
                wceVar.C();
                function8 = function11;
            } else {
                function8 = function3;
                wceVar.F0(1338768075);
                wceVar.C();
            }
            wceVar.z();
            function7 = function8;
            function6 = function10;
            y3eVar2 = y3eVar3;
        } else {
            function6 = function2;
            y3eVar2 = y3eVar;
            wceVar.w0();
            function7 = function9;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final Function2 function12 = function6;
            final y3e y3eVar5 = y3eVar2;
            f6sVarE.d = new Function2() { // from class: neo
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    reo.b(o7lVar, function12, y3eVar5, function7, function4, function5, z, f, function1, gh5Var, asoVar, (rk5) obj, p45.i0(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final int c(int i, int i2, int i3, int i4, int i5, float f, long j, float f2, aso asoVar) {
        int iMax = Math.max(i3, Math.max(i5, p45.W(i4, f, 0)));
        float fD = asoVar.d() * f2;
        return e96.f(Math.max(i, Math.max(i2, gmk.b(p45.V(fD, Math.max(fD, i4 / 2.0f), f) + iMax + (asoVar.a() * f2)))), j);
    }

    public static final int d(int i, int i2, int i3, int i4, int i5, float f, long j, float f2, aso asoVar) {
        int iMax = Math.max(i3, Math.max(p45.W(i4, f, 0), i5)) + i + i2;
        huh huhVar = huh.Ltr;
        return e96.g(Math.max(iMax, gmk.b((i4 + ((asoVar.c(huhVar) + asoVar.b(huhVar)) * f2)) * f)), j);
    }
}
