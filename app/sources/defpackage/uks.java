package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.core.net.SyslogConstants;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class uks {
    public static final float a;

    static {
        float f = v6w.a;
        a = v6w.a + 4.0f + v6w.b;
    }

    public static final void a(h4k h4kVar, o5f o5fVar, a2k a2kVar, u1o u1oVar, Function1 function1, o7l o7lVar, Function2 function2, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        boolean z;
        h4kVar.getClass();
        o5fVar.getClass();
        tfg tfgVar = o5fVar.a;
        a2kVar.getClass();
        u1oVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1115206314);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar2.h(h4kVar) : wceVar2.j(h4kVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(o5fVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? wceVar2.h(a2kVar) : wceVar2.j(a2kVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.j(u1oVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.j(function1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar2.j(function2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if (wceVar2.t0(i2 & 1, (599187 & i2) != 599186)) {
            ks ksVarL = doj.L(f7w.MidExpanded, wceVar2, 0);
            Object[] objArr = new Object[0];
            boolean z2 = (i2 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new w8r(o5fVar, (byte) 6);
                wceVar2.R0(objO0);
            }
            hqw hqwVar = (hqw) al6.M0(objArr, (Function0) objO0, wceVar2, 0);
            n5f n5fVar = (n5f) CollectionsKt.W(hqwVar.g(), tfgVar);
            if (n5fVar == null) {
                n5fVar = (n5f) CollectionsKt.firstOrNull(tfgVar);
            }
            f6f f6fVarB = yqk.B(wceVar2, hqwVar.g());
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = b.d(Boolean.FALSE, vlf.t);
                wceVar2.R0(objO1);
            }
            uhl uhlVar = (uhl) objO1;
            Unit unit = Unit.a;
            n5f n5fVar2 = n5fVar;
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                z = true;
                objO2 = new fph(uhlVar, null, (byte) 1);
                wceVar2.R0(objO2);
            } else {
                z = true;
            }
            isg.k(wceVar2, unit, (Function2) objO2);
            boolean zH = wceVar2.h(ksVarL) | (((i2 & 896) == 256 || ((i2 & 512) != 0 && wceVar2.j(a2kVar))) ? z : false);
            Object objO3 = wceVar2.o0();
            if (zH || objO3 == pk5Var) {
                objO3 = new ngr(a2kVar, ksVarL, (byte) 4);
                wceVar2.R0(objO3);
            }
            Function0 function0 = (Function0) objO3;
            yg8.b(0, 0, wceVar2, function0, h4kVar.f);
            wceVar = wceVar2;
            e250.c(phw.d(o7lVar, 1.0f), null, false, szr.K(791878316, wceVar2, new rks(h4kVar, ksVarL, function0, a2kVar, uhlVar, o5fVar, n5fVar2, hqwVar, u1oVar, function1, f6fVarB, function2)), wceVar, 3072, 6);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iq3((p73) h4kVar, (Object) o5fVar, (Object) a2kVar, (Object) u1oVar, (Object) function1, o7lVar, (Object) function2, i, (byte) 10);
        }
    }
}
