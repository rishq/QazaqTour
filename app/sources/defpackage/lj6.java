package defpackage;

import androidx.compose.foundation.b;
import ch.qos.logback.core.net.SyslogConstants;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class lj6 {
    public static final ij6 a;

    static {
        pav pavVar = pav.Inherit;
        bx9 bx9Var = o81.a;
        pav pavVar2 = pav.Inherit;
        pav pavVar3 = pav.Inherit;
        long j = vz4.e;
        long j2 = vz4.b;
        a = new ij6(j, j2, j2, vz4.c(j2, 0.38f), vz4.c(j2, 0.38f));
    }

    public static final void a(ij6 ij6Var, o7l o7lVar, gh5 gh5Var, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-527864079);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(ij6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(gh5Var) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            ja3 ja3Var = kj6.a;
            o7l o7lVarV = szr.V(ut3.H0(ut3.V0(yg8.n(isg.X(o7lVar, 3.0f, pwt.b(4.0f), false, 28), ij6Var.a, bb20.k), czg.Max), 0.0f, kj6.d, 1), szr.L(wceVar), 14);
            int i3 = (i2 << 3) & 7168;
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarV);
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
            h7z.f(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            gh5Var.invoke(y05.a, wceVar, Integer.valueOf(((i3 >> 6) & SyslogConstants.LOG_ALERT) | 6));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe((Object) ij6Var, (Object) o7lVar, (Object) gh5Var, i, (byte) 18);
        }
    }

    public static final void b(o7l o7lVar, ij6 ij6Var, Function1 function1, rk5 rk5Var, int i, int i2) {
        int i3;
        int i4;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-625529233);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
        } else {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i4 = i3 | 48;
        } else {
            i4 = i3 | (wceVar.h(ij6Var) ? 32 : 16);
        }
        int i7 = i4 | (wceVar.j(function1) ? 256 : 128);
        if (wceVar.t0(i7 & 1, (i7 & 147) != 146)) {
            if (i5 != 0) {
                o7lVar = l7l.b;
            }
            if (i6 != 0) {
                ij6Var = a;
            }
            a(ij6Var, o7lVar, szr.K(-250345048, wceVar, new vr(function1, ij6Var, (byte) 10)), wceVar, ((i7 << 3) & SyslogConstants.LOG_ALERT) | ((i7 >> 3) & 14) | 384);
        } else {
            wceVar.w0();
        }
        o7l o7lVar2 = o7lVar;
        ij6 ij6Var2 = ij6Var;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xq(o7lVar2, ij6Var2, function1, i, i2);
        }
    }

    public static final void c(String str, boolean z, ij6 ij6Var, o7l o7lVar, y3e y3eVar, Function0 function0, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-2001167027);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.h(ij6Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.j(y3eVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar2.j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i3 = i2;
        if (wceVar2.t0(i3 & 1, (74899 & i3) != 74898)) {
            ja3 ja3Var = kj6.a;
            float f = kj6.c;
            j42 j42Var = new j42(f, true, new b31((byte) 25));
            boolean z2 = ((i3 & SyslogConstants.LOG_ALERT) == 32) | ((458752 & i3) == 131072);
            Object objO0 = wceVar2.o0();
            if (z2 || objO0 == qk5.a) {
                objO0 = new qu5(z, function0, (byte) 1);
                wceVar2.R0(objO0);
            }
            o7l o7lVarH0 = ut3.H0(phw.p(phw.e(b.c(o7lVar, z, str, null, (Function0) objO0, 12), 1.0f), 112.0f, 48.0f, 280.0f, 48.0f), f, 0.0f, 2);
            idu iduVarA = hdu.a(j42Var, ja3Var, wceVar2, 54);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarH0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar2, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.f(wceVar2, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var4);
            if (y3eVar == null) {
                wceVar2.F0(-1597947094);
                wceVar2.w(false);
            } else {
                wceVar2.F0(-1597947093);
                float f2 = kj6.e;
                o7l o7lVarM = phw.m(l7l.b, f2, 0.0f, f2, f2, 2);
                mok mokVarC = rj3.c(jy9.c, false);
                int iHashCode2 = Long.hashCode(wceVar2.T);
                q2q q2qVarP2 = wceVar2.p();
                o7l o7lVarF2 = e78.F(wceVar2, o7lVarM);
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, mokVarC, wa1Var);
                h7z.f(wceVar2, q2qVarP2, wa1Var2);
                h7z.f(wceVar2, Integer.valueOf(iHashCode2), wa1Var3);
                h7z.e(wceVar2, qa0Var);
                h7z.f(wceVar2, o7lVarF2, wa1Var4);
                y3eVar.invoke(new vz4(z ? ij6Var.c : ij6Var.e), wceVar2, 0);
                wceVar2.w(true);
                wceVar2.w(false);
            }
            long j = z ? ij6Var.b : ij6Var.d;
            bb20.b(str, new uvh(1.0f, true), new ioy(j, kj6.h, kj6.i, null, null, kj6.k, null, kj6.b, kj6.j, null, null, 0, 16613240), null, 0, false, 1, 0, null, wceVar2, (i3 & 14) | 1572864, 952);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vq(str, z, ij6Var, o7lVar, y3eVar, function0, i);
        }
    }
}
