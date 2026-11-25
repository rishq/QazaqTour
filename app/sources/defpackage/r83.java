package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.core.net.SyslogConstants;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class r83 {
    static {
        isg.i(40.0f, 40.0f);
    }

    public static final void a(final vly vlyVar, final Function1 function1, final o7l o7lVar, final boolean z, final ioy ioyVar, final fih fihVar, final dih dihVar, final boolean z2, final int i, final int i2, final np20 np20Var, Function1 function2, final lgl lglVar, final wrw wrwVar, final gh5 gh5Var, rk5 rk5Var, final int i3, final int i4) {
        int i5;
        boolean z3;
        int i6;
        final Function1 function3;
        Function1 function4;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-971111025);
        if ((i3 & 6) == 0) {
            i5 = (wceVar.h(vlyVar) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            z3 = z;
            i5 |= wceVar.i(z3) ? 2048 : 1024;
        } else {
            z3 = z;
        }
        if ((i3 & 24576) == 0) {
            i5 |= wceVar.i(false) ? 16384 : 8192;
        }
        int i7 = i3 & 196608;
        int i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        if (i7 == 0) {
            i5 |= wceVar.h(ioyVar) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= wceVar.h(fihVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= wceVar.h(dihVar) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i5 |= wceVar.i(z2) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i5 |= wceVar.f(i) ? 536870912 : 268435456;
        }
        if ((i4 & 6) == 0) {
            i6 = i4 | (wceVar.f(i2) ? 4 : 2);
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= wceVar.h(np20Var) ? 32 : 16;
        }
        int i9 = i6 | 384;
        if ((i4 & 3072) == 0) {
            i9 |= wceVar.h(lglVar) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i9 |= wceVar.h(wrwVar) ? 16384 : 8192;
        }
        if ((i4 & 196608) == 0) {
            if (wceVar.j(gh5Var)) {
                i8 = 131072;
            }
            i9 |= i8;
        }
        if (wceVar.t0(i5 & 1, ((i5 & 306783379) == 306783378 && (74899 & i9) == 74898) ? false : true)) {
            wceVar.y0();
            int i10 = i3 & 1;
            pk5 pk5Var = qk5.a;
            if (i10 == 0 || wceVar.R()) {
                Object objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = new ij((byte) 10);
                    wceVar.R0(objO0);
                }
                function4 = (Function1) objO0;
            } else {
                wceVar.w0();
                function4 = function2;
            }
            wceVar.x();
            yeg yegVarA = fihVar.a(z2);
            int i11 = i9;
            boolean z4 = !z2;
            int i12 = z2 ? 1 : i2;
            int i13 = z2 ? 1 : i;
            boolean z5 = ((i5 & 14) == 4) | ((i5 & SyslogConstants.LOG_ALERT) == 32);
            Object objO1 = wceVar.o0();
            if (z5 || objO1 == pk5Var) {
                objO1 = new um2(vlyVar, function1, (byte) 2);
                wceVar.R0(objO1);
            }
            int i14 = i11 << 9;
            Function1 function5 = function4;
            cn3.e(vlyVar, (Function1) objO1, o7lVar, ioyVar, np20Var, function5, lglVar, wrwVar, z4, i13, i12, yegVarA, dihVar, z3, gh5Var, wceVar, (i5 & 910) | ((i5 >> 6) & 7168) | (i14 & 57344) | (i14 & 458752) | (i14 & 3670016) | (i14 & 29360128), (i5 & 7168) | ((i5 >> 15) & 896) | (i5 & 57344) | (i11 & 458752));
            function3 = function5;
        } else {
            wceVar.w0();
            function3 = function2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: q83
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i3 | 1);
                    int iI1 = p45.i0(i4);
                    r83.a(vlyVar, function1, o7lVar, z, ioyVar, fihVar, dihVar, z2, i, i2, np20Var, function3, lglVar, wrwVar, gh5Var, (rk5) obj, iI0, iI1);
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(final String str, final Function1 function1, final o7l o7lVar, boolean z, final ioy ioyVar, fih fihVar, dih dihVar, int i, int i2, np20 np20Var, Function1 function2, final wrw wrwVar, final gh5 gh5Var, rk5 rk5Var, final int i3) {
        int i4;
        o7l o7lVar2;
        ioy ioyVar2;
        wce wceVar;
        final boolean z2;
        final dih dihVar2;
        final int i5;
        final int i6;
        final np20 np20Var2;
        final Function1 function3;
        int i7;
        np20 np20Var3;
        Function1 function4;
        int i8;
        dih dihVar3;
        int i9;
        boolean z3;
        final fih fihVar2 = fihVar;
        vlf vlfVar = vlf.t;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(2026950908);
        if ((i3 & 6) == 0) {
            i4 = (wceVar2.h(str) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= wceVar2.j(function1) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            o7lVar2 = o7lVar;
            i4 |= wceVar2.h(o7lVar2) ? 256 : 128;
        } else {
            o7lVar2 = o7lVar;
        }
        int i10 = i4 | 27648;
        if ((i3 & 196608) == 0) {
            ioyVar2 = ioyVar;
            i10 |= wceVar2.h(ioyVar2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            ioyVar2 = ioyVar;
        }
        if ((1572864 & i3) == 0) {
            i10 |= wceVar2.h(fihVar2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        int i11 = 113246208 | i10;
        if ((805306368 & i3) == 0) {
            i11 = 381681664 | i10;
        }
        int i12 = (wceVar2.h(wrwVar) ? 16384 : 8192) | 200118;
        if (wceVar2.t0(i11 & 1, ((306783379 & i11) == 306783378 && (74899 & i12) == 74898) ? false : true)) {
            wceVar2.y0();
            int i13 = i3 & 1;
            pk5 pk5Var = qk5.a;
            if (i13 == 0 || wceVar2.R()) {
                dih dihVar4 = dih.e;
                i7 = i11 & (-1879048193);
                np20Var3 = ofj.A;
                Object objO0 = wceVar2.o0();
                if (objO0 == pk5Var) {
                    objO0 = new y92((byte) 12);
                    wceVar2.R0(objO0);
                }
                function4 = (Function1) objO0;
                i8 = Integer.MAX_VALUE;
                dihVar3 = dihVar4;
                i9 = 1;
                z3 = true;
            } else {
                wceVar2.w0();
                i7 = i11 & (-1879048193);
                z3 = z;
                dihVar3 = dihVar;
                i8 = i;
                i9 = i2;
                np20Var3 = np20Var;
                function4 = function2;
            }
            wceVar2.x();
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = b.d(new vly(6, 0L, str), vlfVar);
                wceVar2.R0(objO1);
            }
            uhl uhlVar = (uhl) objO1;
            vly vlyVarB = vly.b((vly) uhlVar.getValue(), str, 0L, 6);
            boolean zH = wceVar2.h(vlyVarB);
            Object objO2 = wceVar2.o0();
            if (zH || objO2 == pk5Var) {
                objO2 = new pb(vlyVarB, uhlVar, (byte) 20);
                wceVar2.R0(objO2);
            }
            wceVar2.l0((Function0) objO2);
            boolean z4 = (i7 & 14) == 4;
            Object objO3 = wceVar2.o0();
            if (z4 || objO3 == pk5Var) {
                objO3 = b.d(str, vlfVar);
                wceVar2.R0(objO3);
            }
            uhl uhlVar2 = (uhl) objO3;
            fihVar2 = fihVar;
            yeg yegVarA = fihVar2.a(false);
            boolean zH2 = wceVar2.h(uhlVar2) | ((i7 & SyslogConstants.LOG_ALERT) == 32);
            Object objO4 = wceVar2.o0();
            if (zH2 || objO4 == pk5Var) {
                objO4 = new o83(function1, uhlVar, uhlVar2, (byte) 0);
                wceVar2.R0(objO4);
            }
            wceVar = wceVar2;
            np20 np20Var4 = np20Var3;
            cn3.e(vlyVarB, (Function1) objO4, o7lVar2, ioyVar2, np20Var4, function4, null, wrwVar, true, i8, i9, yegVarA, dihVar3, z3, gh5Var, wceVar, (i7 & 896) | ((i7 >> 6) & 7168) | 1794048 | ((i12 << 9) & 29360128), ((i7 >> 15) & 896) | (i7 & 7168) | (57344 & i7) | 196608);
            np20Var2 = np20Var4;
            function3 = function4;
            i5 = i8;
            i6 = i9;
            dihVar2 = dihVar3;
            z2 = z3;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            z2 = z;
            dihVar2 = dihVar;
            i5 = i;
            i6 = i2;
            np20Var2 = np20Var;
            function3 = function2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: p83
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i3 | 1);
                    String str2 = str;
                    Function1 function5 = function1;
                    o7l o7lVar3 = o7lVar;
                    boolean z5 = z2;
                    ioy ioyVar3 = ioyVar;
                    fih fihVar3 = fihVar2;
                    dih dihVar5 = dihVar2;
                    int i14 = i5;
                    boolean z6 = i6;
                    np20 np20Var5 = np20Var2;
                    Function1 function6 = function3;
                    wrw wrwVar2 = wrwVar;
                    gh5 gh5Var2 = gh5Var;
                    r83.b(str2, function5, o7lVar3, z5, ioyVar3, fihVar3, dihVar5, i14, z6 ? 1 : 0, np20Var5, function6, wrwVar2, gh5Var2, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }
}
