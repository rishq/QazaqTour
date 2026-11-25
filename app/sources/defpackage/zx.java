package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zx {
    public static final o7l a;
    public static final o7l b;
    public static final long c;
    public static final long d;
    public static final long e;

    static {
        l7l l7lVar = l7l.b;
        a = ut3.J0(l7lVar, 24.0f, 0.0f, 24.0f, 0.0f, 10);
        b = ut3.J0(l7lVar, 24.0f, 0.0f, 24.0f, 28.0f, 2);
        c = roy.g(40);
        d = roy.g(36);
        e = roy.g(38);
    }

    public static final void a(Function2 function2, Function2 function3, rk5 rk5Var, int i) {
        boolean z;
        boolean z2;
        ka3 ka3Var = jy9.c;
        ia3 ia3Var = jy9.o;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1213983107);
        int i2 = i | (wceVar.j(function2) ? 32 : 16) | (wceVar.j(function3) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            uvh uvhVar = new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = xx.b;
                wceVar.R0(objO0);
            }
            mok mokVar = (mok) objO0;
            int iQ0 = al6.q0(wceVar);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, uvhVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, mokVar, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            wa1 wa1Var3 = ik5.j;
            if (wceVar.S || !Intrinsics.f(wceVar.o0(), Integer.valueOf(iQ0))) {
                u.z(iQ0, wceVar, iQ0, wa1Var3);
            }
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            if (function2 == null) {
                wceVar.F0(1809237538);
                wceVar.w(false);
                z = false;
            } else {
                wceVar.F0(1809237539);
                o7l o7lVarD = hzg.H(a, LinkHeader.Parameters.Title).d(new e0g(ia3Var));
                mok mokVarC = rj3.c(ka3Var, false);
                int iQ1 = al6.q0(wceVar);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarD);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC, wa1Var);
                h7z.f(wceVar, q2qVarP2, wa1Var2);
                if (wceVar.S || !Intrinsics.f(wceVar.o0(), Integer.valueOf(iQ1))) {
                    u.z(iQ1, wceVar, iQ1, wa1Var3);
                }
                h7z.f(wceVar, o7lVarF2, wa1Var4);
                function2.invoke(wceVar, 0);
                wceVar.w(true);
                z = false;
                wceVar.w(false);
            }
            if (function3 == null) {
                wceVar.F0(1809370342);
                wceVar.w(z);
                z2 = true;
            } else {
                wceVar.F0(1809370343);
                o7l o7lVarD2 = hzg.H(b, ContentType.Text.TYPE).d(new e0g(ia3Var));
                mok mokVarC2 = rj3.c(ka3Var, z);
                int iQ2 = al6.q0(wceVar);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, o7lVarD2);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC2, wa1Var);
                h7z.f(wceVar, q2qVarP3, wa1Var2);
                if (wceVar.S || !Intrinsics.f(wceVar.o0(), Integer.valueOf(iQ2))) {
                    u.z(iQ2, wceVar, iQ2, wa1Var3);
                }
                h7z.f(wceVar, o7lVarF3, wa1Var4);
                function3.invoke(wceVar, 0);
                z2 = true;
                wceVar.w(true);
                wceVar.w(false);
            }
            wceVar.w(z2);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vc(function2, function3, i, (byte) 6);
        }
    }

    public static final void b(final gh5 gh5Var, final o7l o7lVar, final Function2 function2, final Function2 function3, final rwv rwvVar, final long j, final long j2, rk5 rk5Var, final int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1945098332);
        int i2 = i | (wceVar.j(gh5Var) ? 4 : 2) | (wceVar.h(o7lVar) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128) | (wceVar.j(function3) ? 2048 : 1024) | (wceVar.h(rwvVar) ? 16384 : 8192) | (wceVar.g(j) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.g(j2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        if (wceVar.t0(i2 & 1, (599187 & i2) != 599186)) {
            wceVar.y0();
            if ((i & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
            }
            wceVar.x();
            int i3 = ((i2 >> 3) & 14) | 1572864;
            int i4 = i2 >> 9;
            eo1.h(o7lVar, rwvVar, j, j2, null, 0.0f, szr.K(802957984, wceVar, new me((Object) function2, (Object) function3, (Object) gh5Var, (byte) 6)), wceVar, i3 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168), 48);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(o7lVar, function2, function3, rwvVar, j, j2, i) { // from class: tx
                public final /* synthetic */ o7l c;
                public final /* synthetic */ Function2 d;
                public final /* synthetic */ Function2 e;
                public final /* synthetic */ rwv f;
                public final /* synthetic */ long g;
                public final /* synthetic */ long h;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1);
                    zx.b(this.b, this.c, this.d, this.e, this.f, this.g, this.h, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static final void c(gh5 gh5Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1271829505);
        byte b2 = 0;
        if (wceVar.t0(i & 1, (i & 147) != 146)) {
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new xx((byte) 12);
                wceVar.R0(objO0);
            }
            mok mokVar = (mok) objO0;
            int iQ0 = al6.q0(wceVar);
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
            wa1 wa1Var = ik5.j;
            if (wceVar.S || !Intrinsics.f(wceVar.o0(), Integer.valueOf(iQ0))) {
                u.z(iQ0, wceVar, iQ0, wa1Var);
            }
            h7z.f(wceVar, o7lVarF, ik5.d);
            hza.i(6, gh5Var, wceVar, true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ux(gh5Var, i, b2);
        }
    }
}
