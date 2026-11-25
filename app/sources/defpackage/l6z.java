package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class l6z {
    public static final void a(zgb zgbVar, Function0 function0, q5z q5zVar, ybb ybbVar, z7b z7bVar, z7b z7bVar2, z7b z7bVar3, o7l o7lVar, xq1 xq1Var, rk5 rk5Var, int i) {
        int i2;
        z7b z7bVar4;
        z7b z7bVar5;
        z7b z7bVar6;
        o7l o7lVar2;
        xq1 xq1Var2;
        wce wceVar;
        zgbVar.getClass();
        function0.getClass();
        q5zVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(306933248);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(zgbVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? wceVar2.h(q5zVar) : wceVar2.j(q5zVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.j(ybbVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            z7bVar4 = z7bVar;
            i2 |= wceVar2.j(z7bVar4) ? 16384 : 8192;
        } else {
            z7bVar4 = z7bVar;
        }
        if ((196608 & i) == 0) {
            z7bVar5 = z7bVar2;
            i2 |= wceVar2.j(z7bVar5) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            z7bVar5 = z7bVar2;
        }
        if ((1572864 & i) == 0) {
            z7bVar6 = z7bVar3;
            i2 |= wceVar2.j(z7bVar6) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        } else {
            z7bVar6 = z7bVar3;
        }
        if ((12582912 & i) == 0) {
            o7lVar2 = o7lVar;
            i2 |= wceVar2.h(o7lVar2) ? 8388608 : 4194304;
        } else {
            o7lVar2 = o7lVar;
        }
        if ((100663296 & i) == 0) {
            xq1Var2 = xq1Var;
            i2 |= wceVar2.h(xq1Var2) ? 67108864 : 33554432;
        } else {
            xq1Var2 = xq1Var;
        }
        int i3 = i2;
        if (wceVar2.t0(i3 & 1, (38347923 & i3) != 38347922)) {
            int i4 = i3 >> 3;
            int i5 = q5z.q;
            int i6 = (i4 & 458752) | (i4 & 14) | 64 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4);
            boolean z = (((i6 & 14) ^ 6) > 4 && wceVar2.h(function0)) || (i6 & 6) == 4;
            Object objO0 = wceVar2.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new kxs(z7bVar4, z7bVar5, z7bVar6, q5zVar, function0, ybbVar);
                wceVar2.R0(objO0);
            }
            int i7 = i3 >> 15;
            wceVar = wceVar2;
            rgb.d(zgbVar, (kxs) objO0, o7lVar2, xq1Var2, wceVar, (i3 & 14) | (i7 & 896) | (i7 & 7168));
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pgr(zgbVar, function0, q5zVar, ybbVar, z7bVar, z7bVar2, z7bVar3, o7lVar, xq1Var, i);
        }
    }
}
