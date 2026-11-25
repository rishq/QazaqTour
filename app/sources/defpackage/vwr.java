package defpackage;

import io.netty.channel.AdaptiveRecvByteBufAllocator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class vwr {
    public static final float a = 20.0f / 2.0f;

    public static final void a(boolean z, o7l o7lVar, boolean z2, lgl lglVar, hpk hpkVar, rk5 rk5Var, int i) {
        int i2;
        long j;
        w5x w5xVarN0;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1314435585);
        if ((i & 6) == 0) {
            i2 = (wceVar.i(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(null) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.i(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.h(lglVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.h(hpkVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar.t0(i2 & 1, (74899 & i2) != 74898)) {
            wceVar.y0();
            if ((i & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
            }
            wceVar.x();
            w5x w5xVarA = ub1.a(z ? 6.0f : 0.0f, uq50.o0(100, 0, null, 6), null, wceVar, 48, 12);
            wceVar.F0(-306960007);
            twr twrVar = (twr) hpkVar.c;
            if (z2) {
                j = !z ? twrVar.b : twrVar.a;
            } else {
                j = twrVar.c;
            }
            if (z2) {
                wceVar.F0(415906417);
                w5xVarN0 = qgw.a(j, uq50.o0(100, 0, null, 6), null, wceVar, 48, 12);
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                wceVar.F0(416017056);
                w5xVarN0 = al6.N0(new vz4(j), wceVar);
                wceVar.w(false);
            }
            wceVar.w(false);
            l7l l7lVar = l7l.b;
            o7l o7lVarK = phw.k(ut3.F0(phw.w(o7lVar.d(l7lVar).d(l7lVar), 2), 2.0f), 20.0f);
            boolean zH = wceVar.h(w5xVarN0) | wceVar.h(w5xVarA);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new q2p(w5xVarN0, w5xVarA, (byte) 1);
                wceVar.R0(objO0);
            }
            o41.a(0, wceVar, o7lVarK, (Function1) objO0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ja4(z, o7lVar, z2, lglVar, hpkVar, i);
        }
    }
}
