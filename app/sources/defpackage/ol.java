package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ol {
    public static final void a(tfg tfgVar, int i, boolean z, boolean z2, ncr ncrVar, pur purVar, Function1 function1, Function0 function0, Function0 function2, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        pur purVar2;
        float fW;
        ncr ncrVar2 = ncrVar;
        tfgVar.getClass();
        ncrVar2.getClass();
        function1.getClass();
        function0.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2002821427);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(tfgVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.f(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.i(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.i(z2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= (32768 & i2) == 0 ? wceVar.h(ncrVar2) : wceVar.j(ncrVar2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            purVar2 = purVar;
            i3 |= wceVar.h(purVar2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            purVar2 = purVar;
        }
        if ((1572864 & i2) == 0) {
            i3 |= wceVar.j(function1) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= wceVar.j(function0) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= wceVar.j(function2) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i3 |= wceVar.h(o7lVar) ? 536870912 : 268435456;
        }
        int i4 = i3;
        if (wceVar.t0(i4 & 1, (i4 & 306783379) != 306783378)) {
            if (z) {
                wceVar.F0(566056725);
                fW = yg8.w(wceVar, R.dimen.space_4);
                wceVar.w(false);
            } else {
                wceVar.F0(566058037);
                wceVar.w(false);
                fW = 0.0f;
            }
            o7l o7lVarX = isg.X(o7lVar, fW, null, false, 30);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarX, py8.d.d(wceVar), bb20.k);
            zfx.b.getClass();
            o7l o7lVarJ0 = ut3.J0(o7lVarN, 0.0f, y29.E, 0.0f, 0.0f, 13);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarJ0);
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
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            ncrVar2 = ncrVar;
            tb20.d(cy3.f(wceVar, o7lVarF, ik5.d, R.string.community_feed_title), z, mcj.d0(purVar2), null, szr.K(-1638711463, wceVar, new ml(z2, function0, ncrVar2, function2)), wceVar, ((i4 >> 3) & SyslogConstants.LOG_ALERT) | 24576, 8);
            if (tfgVar.b.isEmpty()) {
                wceVar.F0(1063543301);
                wceVar.w(false);
            } else {
                wceVar.F0(1063431825);
                b(tfgVar, i, function1, wceVar, (i4 & 126) | ((i4 >> 12) & 896));
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nl(tfgVar, i, z, z2, ncrVar2, purVar, function1, function0, function2, o7lVar, i2);
        }
    }

    public static final void b(tfg tfgVar, int i, Function1 function1, rk5 rk5Var, int i2) {
        int i3;
        int i4;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-621152275);
        int i5 = (i2 & 6) == 0 ? (wceVar.h(tfgVar) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 = i;
            i5 |= wceVar.f(i3) ? 32 : 16;
        } else {
            i3 = i;
        }
        if ((i2 & 384) == 0) {
            i5 |= wceVar.j(function1) ? 256 : 128;
        }
        byte b = 0;
        if (wceVar.t0(i5 & 1, (i5 & 147) != 146)) {
            int i6 = i5 & 14;
            boolean z = i6 == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                for (d3i d3iVar : tfgVar.b) {
                    switch (d3iVar.a) {
                        case 0:
                            i4 = d3iVar.c;
                            break;
                        case 1:
                            i4 = d3iVar.c;
                            break;
                        default:
                            i4 = d3iVar.c;
                            break;
                    }
                    arrayList.add(new c5y(new bpy(i4)));
                }
                objO0 = isg.c0(arrayList);
                wceVar.R0(objO0);
            }
            tfg tfgVar2 = (tfg) objO0;
            a0t a0tVar = a0t.r;
            boolean z2 = (i6 == 4) | ((i5 & 896) == 256);
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new kl(tfgVar, function1, b);
                wceVar.R0(objO1);
            }
            o7l o7lVarV = phw.v(phw.e(l7l.b, 1.0f), 3);
            zfx.b.getClass();
            a0tVar.Y(tfgVar2, i3, (Function1) objO1, ut3.G0(o7lVarV, y29.G, y29.C), null, false, null, wceVar, i5 & SyslogConstants.LOG_ALERT, SyslogConstants.LOG_ALERT);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ll((byte) 0, i, i2, tfgVar, function1);
        }
    }
}
