package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bs {
    public final sqw a = new sqw();

    public final void a(q9v q9vVar, Function2 function2, oav oavVar, oav oavVar2, gh5 gh5Var, rk5 rk5Var, int i, int i2) {
        int i3;
        q9v q9vVar2;
        oav oavVar3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(372304172);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (wceVar.h(q9vVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i3 | 48;
        int i6 = i2 & 4;
        if (i6 != 0) {
            i5 = i3 | 432;
        } else if ((i & 384) == 0) {
            i5 |= wceVar.j(function2) ? 256 : 128;
        }
        int i7 = 224256 | i5;
        if ((1572864 & i) == 0) {
            i7 |= wceVar.j(gh5Var) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            i7 |= wceVar.h(this) ? 8388608 : 4194304;
        }
        if (wceVar.t0(i7 & 1, (4793491 & i7) != 4793490)) {
            if (i4 != 0) {
                q9vVar = o9v.a;
            }
            q9vVar2 = q9vVar;
            if (i6 != 0) {
                function2 = null;
            }
            int i8 = i7;
            int i9 = i8 << 3;
            int i10 = i8 >> 9;
            hpk hpkVarE = e(f8v.Collapsed, q9vVar2, null, gh5Var, wceVar, (i9 & 896) | (i9 & SyslogConstants.LOG_ALERT) | 6 | (i10 & 7168) | (i10 & 57344));
            oav oavVar4 = mav.a;
            if (function2 != null) {
                hpkVarE.K(f8v.MidExpanded, function2, oavVar4);
            }
            oavVar2 = oavVar4;
            oavVar3 = oavVar2;
        } else {
            wceVar.w0();
            q9vVar2 = q9vVar;
            oavVar3 = oavVar;
        }
        Function2 function3 = function2;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zr(this, q9vVar2, function3, oavVar3, oavVar2, gh5Var, i, i2);
        }
    }

    public final void b(q9v q9vVar, gh5 gh5Var, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1622821588);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(q9vVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i & 384) == 0) {
            i3 |= wceVar.j(gh5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar.h(this) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            int i4 = i3 << 3;
            e(f8v.Expanded, q9vVar, null, gh5Var, wceVar, (i4 & SyslogConstants.LOG_ALERT) | 6 | (i4 & 896) | (i4 & 7168) | (i4 & 57344));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe((Object) this, (Object) q9vVar, (Object) gh5Var, i, (byte) 3);
        }
    }

    public final void c(q9v q9vVar, oav oavVar, oav oavVar2, oav oavVar3, gh5 gh5Var, rk5 rk5Var, int i) {
        q9v q9vVar2;
        oav oavVar4;
        oav oavVar5;
        oav oavVar6;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-709455446);
        int i2 = i | 14380470;
        if ((i & 100663296) == 0) {
            i2 |= wceVar.j(gh5Var) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= wceVar.h(this) ? 536870912 : 268435456;
        }
        if (wceVar.t0(i2 & 1, (306783379 & i2) != 306783378)) {
            f8v f8vVar = f8v.Hidden;
            int i3 = i2 << 3;
            int i4 = i2 >> 15;
            int i5 = (i3 & 896) | (i3 & SyslogConstants.LOG_ALERT) | 6 | (i4 & 7168) | (i4 & 57344);
            q9v q9vVar3 = l9v.a;
            e(f8vVar, q9vVar3, null, gh5Var, wceVar, i5);
            oavVar4 = mav.a;
            oavVar5 = oavVar4;
            oavVar6 = oavVar5;
            q9vVar2 = q9vVar3;
        } else {
            wceVar.w0();
            q9vVar2 = q9vVar;
            oavVar4 = oavVar;
            oavVar5 = oavVar2;
            oavVar6 = oavVar3;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yr((Object) this, (Object) q9vVar2, (Object) oavVar4, (Object) oavVar5, (Object) oavVar6, (Object) gh5Var, i, (byte) 0);
        }
    }

    public final void d(q9v q9vVar, fp9 fp9Var, Function2 function2, oav oavVar, gh5 gh5Var, rk5 rk5Var, int i, int i2) {
        int i3;
        gh5 gh5Var2;
        q9v q9vVar2;
        fp9 fp9Var2;
        Function2 function3;
        oav oavVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(110705941);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (wceVar.h(q9vVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= wceVar.h(fp9Var) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= wceVar.j(function2) ? 256 : 128;
        }
        int i7 = i3 | 3072;
        if ((i & 24576) == 0) {
            gh5Var2 = gh5Var;
            i7 |= wceVar.j(gh5Var2) ? 16384 : 8192;
        } else {
            gh5Var2 = gh5Var;
        }
        if ((196608 & i) == 0) {
            i7 |= wceVar.h(this) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar.t0(i7 & 1, (74899 & i7) != 74898)) {
            if (i4 != 0) {
                q9vVar = o9v.a;
            }
            fp9Var2 = i5 != 0 ? null : fp9Var;
            Function2 function4 = i6 != 0 ? null : function2;
            int i8 = i7;
            f8v f8vVar = f8v.MidExpanded;
            int i9 = i8 << 3;
            int i10 = i8 >> 3;
            int i11 = (i9 & 896) | (i9 & SyslogConstants.LOG_ALERT) | 6 | (i10 & 7168) | (i10 & 57344);
            q9vVar2 = q9vVar;
            hpk hpkVarE = e(f8vVar, q9vVar2, fp9Var2, gh5Var2, wceVar, i11);
            oav oavVar3 = mav.a;
            if (function4 != null) {
                hpkVarE.K(f8v.Expanded, function4, oavVar3);
            }
            function3 = function4;
            oavVar2 = oavVar3;
        } else {
            wceVar.w0();
            q9vVar2 = q9vVar;
            fp9Var2 = fp9Var;
            function3 = function2;
            oavVar2 = oavVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zr(this, q9vVar2, fp9Var2, function3, oavVar2, gh5Var, i, i2, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0053  */
    public final hpk e(f8v f8vVar, q9v q9vVar, fp9 fp9Var, gh5 gh5Var, rk5 rk5Var, int i) {
        boolean z;
        if (fp9Var != null && fp9Var.b <= 0.0f) {
            bwm.s(fp9Var, "section maxHeight must be positive, was ");
            return null;
        }
        c8v c8vVar = new c8v(f8vVar, q9vVar, fp9Var, gh5Var);
        this.a.put(f8vVar, c8vVar);
        uhl uhlVarN0 = al6.N0(c8vVar, rk5Var);
        boolean z2 = (((57344 & i) ^ 24576) > 16384 && ((wce) rk5Var).h(this)) || (i & 24576) == 16384;
        if (((i & 14) ^ 6) > 4) {
            if (!((wce) rk5Var).f(f8vVar.ordinal())) {
                z = (i & 6) == 4;
            }
        } else if ((i & 6) == 4) {
        }
        wce wceVar = (wce) rk5Var;
        boolean zH = z2 | z | wceVar.h(uhlVarN0);
        Object objO0 = wceVar.o0();
        if (zH || objO0 == qk5.a) {
            objO0 = new lr((Object) this, (Object) f8vVar, (Object) uhlVarN0, (byte) 2);
            wceVar.R0(objO0);
        }
        isg.f(f8vVar, (Function1) objO0, wceVar);
        return new hpk(c8vVar, (byte) 11);
    }
}
