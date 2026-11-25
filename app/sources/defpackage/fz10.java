package defpackage;

import android.content.Context;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class fz10 {
    static {
        al6.O(new du4(isg.H(new ex4[0]), false));
    }

    public static final void a(tf5 tf5Var, float f, Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        int i2;
        Function0 function2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-146110193);
        int i3 = i & 6;
        fk3 fk3Var = fk3.a;
        if (i3 == 0) {
            i2 = (wceVar2.h(fk3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar2.h(tf5Var) : wceVar2.j(tf5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.e(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            function2 = function0;
            i2 |= wceVar2.j(function2) ? 2048 : 1024;
        } else {
            function2 = function0;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.j(function1) ? 16384 : 8192;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 9363) != 9362)) {
            e3o e3oVar = e3o.u;
            bpy bpyVar = new bpy(tf5Var.b ? R.string.trail_details_snackbar_marked_completed : R.string.trail_details_snackbar_removed_complete);
            bpy bpyVar2 = new bpy(R.string.list_action_undo);
            c39 c39Var = c39.LONG;
            zfx.b.getClass();
            wceVar = wceVar2;
            e3oVar.g(bpyVar, function1, ut3.J0(fk3Var.a(l7l.b, jy9.j), 0.0f, 0.0f, 0.0f, f, 7), c39Var, null, null, bpyVar2, new kwy(y29.G), null, function2, null, false, wceVar, ((i2 >> 9) & SyslogConstants.LOG_ALERT) | 3072 | ((i2 << 18) & 1879048192), 0, 3376);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ov1((Object) tf5Var, f, (Object) function0, (Object) function1, i, (byte) 12);
        }
    }

    public static final void b(f020 f020Var, Function0 function0, rk5 rk5Var, int i) {
        int i2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-67640613);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(f020Var) : wceVar.j(f020Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            c8j.b(f020Var.a(), function0, wceVar, i2 & SyslogConstants.LOG_ALERT);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lux(f020Var, function0, i, (byte) 14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:169:0x026f  */
    public static final void c(e020 e020Var, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function1 function5, Function0 function6, Function0 function7, c6x c6xVar, Function0 function8, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        Function0 function9;
        Function0 function10;
        int i3;
        e020 e020Var2;
        wce wceVar;
        int i4;
        int i5;
        boolean z;
        uhl uhlVar;
        pk5 pk5Var;
        Object objO0;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1695661143);
        int i6 = (wceVar2.j(e020Var) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i6 |= wceVar2.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            function9 = function1;
            i6 |= wceVar2.j(function9) ? 256 : 128;
        } else {
            function9 = function1;
        }
        if ((i & 3072) == 0) {
            function10 = function2;
            i6 |= wceVar2.j(function10) ? 2048 : 1024;
        } else {
            function10 = function2;
        }
        if ((i & 24576) == 0) {
            i6 |= wceVar2.j(function3) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i6 |= wceVar2.j(function4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((i & 1572864) == 0) {
            i6 |= wceVar2.j(function5) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i & 12582912) == 0) {
            i6 |= wceVar2.j(function6) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i6 |= wceVar2.j(function7) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i6 |= (i & Pow2.MAX_POW2) == 0 ? wceVar2.h(c6xVar) : wceVar2.j(c6xVar) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i3 = i2 | (wceVar2.j(function8) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.h(o7lVar) ? 32 : 16;
        }
        if (wceVar2.t0(i6 & 1, ((i6 & 306783379) == 306783378 && (i3 & 19) == 18) ? false : true)) {
            Object objO1 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (objO1 == pk5Var2) {
                objO1 = b.d(Boolean.FALSE, vlf.t);
                wceVar2.R0(objO1);
            }
            uhl uhlVar2 = (uhl) objO1;
            zfx.b.getClass();
            j42 j42Var = new j42(y29.G, true, new b31((byte) 25));
            o7l o7lVarN = yg8.n(phw.d(o7lVar, 1.0f), py8.d.d(wceVar2), bb20.k);
            int i7 = i6 & 14;
            boolean z2 = (i7 == 4 || wceVar2.j(e020Var)) | ((i6 & SyslogConstants.LOG_ALERT) == 32) | ((i6 & 896) == 256) | ((i6 & 7168) == 2048) | ((57344 & i6) == 16384) | ((458752 & i6) == 131072) | ((1879048192 & i6) == 536870912 || ((i6 & Pow2.MAX_POW2) != 0 && wceVar2.j(c6xVar))) | ((i3 & 14) == 4) | ((234881024 & i6) == 67108864);
            Object objO2 = wceVar2.o0();
            if (z2 || objO2 == pk5Var2) {
                i4 = i6;
                i5 = ByteChannelKt.CHANNEL_MAX_SIZE;
                z = true;
                uhlVar = uhlVar2;
                xoh xohVar = new xoh(e020Var, function0, function9, function10, function3, function4, c6xVar, function8, uhlVar, function7);
                wceVar2.R0(xohVar);
                objO2 = xohVar;
            } else {
                i4 = i6;
                uhlVar = uhlVar2;
                i5 = ByteChannelKt.CHANNEL_MAX_SIZE;
                z = true;
            }
            p45.d(o7lVarN, null, null, j42Var, null, null, false, null, (Function1) objO2, wceVar2, 0, 494);
            wceVar = wceVar2;
            if (((Boolean) uhlVar.getValue()).booleanValue()) {
                wceVar.F0(-1961831051);
                gz10 gz10Var = e020Var.d;
                boolean z3 = (i4 & 3670016) == i5 ? z : false;
                Object objO3 = wceVar.o0();
                if (z3) {
                    pk5Var = pk5Var2;
                } else {
                    pk5Var = pk5Var2;
                    if (objO3 == pk5Var) {
                    }
                    Function1 function11 = (Function1) objO3;
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new b000(uhlVar, (byte) 20);
                        wceVar.R0(objO0);
                    }
                    k4q.s(gz10Var, function11, (Function0) objO0, null, wceVar, 384);
                    wceVar.w(false);
                }
                objO3 = new ou(uhlVar, function5, (byte) 14);
                wceVar.R0(objO3);
                Function1 function12 = (Function1) objO3;
                objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = new b000(uhlVar, (byte) 20);
                    wceVar.R0(objO0);
                }
                k4q.s(gz10Var, function12, (Function0) objO0, null, wceVar, 384);
                wceVar.w(false);
            } else {
                wceVar.F0(-1961502389);
                wceVar.w(false);
            }
            b(e020Var2, function6, wceVar, 8 | i7 | ((i4 >> 18) & SyslogConstants.LOG_ALERT));
        } else {
            e020Var2 = e020Var;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dz10(e020Var2, function0, function1, function2, function3, function4, function5, function6, function7, c6xVar, function8, o7lVar, i, i2);
        }
    }

    public static final void d(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        o7l o7lVar2;
        Function0 function1;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1557294885);
        int i2 = (wceVar.j(function0) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            o7lVar2 = o7lVar;
            function1 = function0;
            f6j.i(R.drawable.illustration_denali_sign, new bpy(R.string.user_list_details_empty_title), new bpy(R.string.user_list_details_empty_body), new bpy(R.string.explore_trails), o7lVar2, function1, null, 0.0f, wceVar, 24576 | ((i2 << 15) & 458752), 192);
        } else {
            o7lVar2 = o7lVar;
            function1 = function0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pcv(function1, o7lVar2, i, (byte) 7);
        }
    }

    public static final void e(final cpy cpyVar, final cpy cpyVar2, boolean z, final Function0 function0, final Function0 function1, Function0 function2, final Function0 function3, final Function0 function4, c6x c6xVar, Function0 function5, o7l o7lVar, Function2 function6, rk5 rk5Var, final int i, final int i2) {
        int i3;
        Function2 function7;
        c6x c6xVar2;
        final Function0 function8;
        final o7l o7lVar2;
        Function2 function9;
        wce wceVar;
        boolean z2;
        Integer num;
        wa1 wa1Var;
        qa0 qa0Var;
        wa1 wa1Var2;
        l7l l7lVar;
        wce wceVar2;
        vlf vlfVar;
        l7l l7lVar2;
        wce wceVar3;
        boolean z3;
        boolean z4 = z;
        Function0 function10 = function2;
        vlf vlfVar2 = vlf.u;
        wce wceVar4 = (wce) rk5Var;
        wceVar4.H0(-891777050);
        int i4 = i | (wceVar4.h(cpyVar) ? 4 : 2) | (wceVar4.h(cpyVar2) ? 32 : 16) | (wceVar4.i(z4) ? 256 : 128) | (wceVar4.j(function0) ? 2048 : 1024) | (wceVar4.j(function1) ? 16384 : 8192) | (wceVar4.j(function10) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar4.j(function3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar4.j(function4) ? 8388608 : 4194304) | (wceVar4.h(c6xVar) ? 67108864 : 33554432) | (wceVar4.j(function5) ? 536870912 : 268435456);
        int i5 = i2 & 2048;
        if (i5 != 0) {
            i3 = 54;
            function7 = function6;
        } else {
            Function2 function11 = function6;
            i3 = 6 | (wceVar4.j(function11) ? 32 : 16);
            function7 = function11;
        }
        if (wceVar4.t0(i4 & 1, ((i4 & 306783379) == 306783378 && (i3 & 19) == 18) ? false : true)) {
            Function2 function12 = i5 != 0 ? null : function7;
            zfx.b.getClass();
            float f = y29.C;
            j42 j42Var = new j42(f, true, new b31((byte) 25));
            l7l l7lVar3 = l7l.b;
            o7l o7lVarY = o41.Y(phw.e(l7lVar3, 1.0f));
            float f2 = y29.A;
            float f3 = y29.G;
            o7l o7lVarJ0 = ut3.J0(o7lVarY, f3, f2, f3, 0.0f, 8);
            x05 x05VarA = v05.a(j42Var, jy9.o, wceVar4, 0);
            int iHashCode = Long.hashCode(wceVar4.T);
            q2q q2qVarP = wceVar4.p();
            o7l o7lVarF = e78.F(wceVar4, o7lVarJ0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar4.J0();
            Function2 function13 = function12;
            if (wceVar4.S) {
                wceVar4.o(vuhVar);
            } else {
                wceVar4.U0();
            }
            wa1 wa1Var3 = ik5.g;
            h7z.f(wceVar4, x05VarA, wa1Var3);
            wa1 wa1Var4 = ik5.f;
            h7z.f(wceVar4, q2qVarP, wa1Var4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var5 = ik5.j;
            h7z.b(wceVar4, numValueOf, wa1Var5);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar4, qa0Var2);
            wa1 wa1Var6 = ik5.d;
            h7z.f(wceVar4, o7lVarF, wa1Var6);
            f(z4, function0, function1, function10, function3, function4, wceVar4, (i4 >> 6) & 524286);
            if (cpyVar == null) {
                wceVar4.F0(86525312);
                wceVar4.w(false);
                wa1Var = wa1Var3;
                z2 = false;
                l7lVar = l7lVar3;
                qa0Var = qa0Var2;
                num = 6;
                vlfVar = vlfVar2;
                wa1Var2 = wa1Var4;
                wceVar2 = wceVar4;
            } else {
                wceVar4.F0(86525313);
                vlf vlfVar3 = vlfVar2;
                z2 = false;
                num = 6;
                wa1Var = wa1Var3;
                qa0Var = qa0Var2;
                wa1Var2 = wa1Var4;
                l7lVar = l7lVar3;
                vlfVar3.y(cpyVar, phw.e(l7lVar3, 1.0f), null, l29.d, riy.Size400, null, null, 0, 0, null, wceVar4, (i4 & 14) | 24624, 0, 996);
                wce wceVar5 = wceVar4;
                Unit unit = Unit.a;
                wceVar5.w(false);
                vlfVar = vlfVar3;
                wceVar2 = wceVar5;
            }
            if (cpyVar2 == null) {
                wceVar2.F0(86821269);
                wceVar2.w(z2);
                l7lVar2 = l7lVar;
                wceVar3 = wceVar2;
            } else {
                wceVar2.F0(86821270);
                l7lVar2 = l7lVar;
                wce wceVar6 = wceVar2;
                vlfVar.C(cpyVar2, tiy.Size150, phw.e(l7lVar2, 1.0f), null, null, o29.d, 2, 3, null, wceVar6, 14156208, 0, 792);
                wce wceVar7 = wceVar6;
                Unit unit2 = Unit.a;
                wceVar7.w(z2);
                wceVar3 = wceVar7;
            }
            z4 = z;
            function10 = function2;
            c6xVar2 = c6xVar;
            function8 = function5;
            gh5 gh5VarK = szr.K(-269999207, wceVar3, new gx4(c6xVar2, z4, function8, function10));
            Function2 function14 = function13;
            if (function14 != null) {
                wceVar3.F0(87621380);
                z3 = true;
                idu iduVarA = hdu.a(new j42(f, true, new b31((byte) 25)), jy9.m, wceVar3, 48);
                int iHashCode2 = Long.hashCode(wceVar3.T);
                q2q q2qVarP2 = wceVar3.p();
                o7l o7lVarF2 = e78.F(wceVar3, l7lVar2);
                wceVar3.J0();
                if (wceVar3.S) {
                    wceVar3.o(vuhVar);
                } else {
                    wceVar3.U0();
                }
                h7z.f(wceVar3, iduVarA, wa1Var);
                h7z.f(wceVar3, q2qVarP2, wa1Var2);
                u.A(iHashCode2, wceVar3, wa1Var5, wceVar3, qa0Var);
                h7z.f(wceVar3, o7lVarF2, wa1Var6);
                gh5VarK.invoke(wceVar3, num);
                function14.invoke(wceVar3, Integer.valueOf((i3 >> 3) & 14));
                wceVar3.w(true);
                wceVar3.w(z2);
            } else {
                z3 = true;
                wceVar3.F0(87887949);
                gh5VarK.invoke(wceVar3, num);
                wceVar3.w(z2);
            }
            wceVar3.w(z3);
            o7lVar2 = l7lVar2;
            wceVar = wceVar3;
            function9 = function14;
        } else {
            c6xVar2 = c6xVar;
            function8 = function5;
            wceVar4.w0();
            o7lVar2 = o7lVar;
            wceVar = wceVar4;
            function9 = function7;
        }
        final Function2 function15 = function9;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final c6x c6xVar3 = c6xVar2;
            final boolean z5 = z4;
            final Function0 function16 = function10;
            f6sVarE.d = new Function2(cpyVar2, z5, function0, function1, function16, function3, function4, c6xVar3, function8, o7lVar2, function15, i, i2) { // from class: yy10
                public final /* synthetic */ cpy c;
                public final /* synthetic */ boolean d;
                public final /* synthetic */ Function0 e;
                public final /* synthetic */ Function0 f;
                public final /* synthetic */ Function0 g;
                public final /* synthetic */ Function0 h;
                public final /* synthetic */ Function0 i;
                public final /* synthetic */ c6x j;
                public final /* synthetic */ Function0 k;
                public final /* synthetic */ o7l l;
                public final /* synthetic */ Function2 m;
                public final /* synthetic */ short n;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.n = i2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1);
                    fz10.e(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, (rk5) obj, iI0, this.n);
                    return Unit.a;
                }
            };
        }
    }

    public static final void f(boolean z, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        Function0 function5;
        Function0 function6 = function3;
        Function0 function7 = function4;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1861529304);
        if ((i & 6) == 0) {
            i2 = (wceVar2.i(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.j(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.j(function6) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= wceVar2.j(function7) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar2.t0(i2 & 1, (74899 & i2) != 74898)) {
            ofj ofjVar = al6.h;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(ofjVar, jy9.l, wceVar2, 6);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarE);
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
            h7z.b(wceVar2, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var4);
            vlf vlfVar = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            int i3 = i2;
            vlfVar.x(bx8.l, uq50.d0(wceVar2, R.string.button_back_content_description), uq50.d0(wceVar2, R.string.button_back_on_click_label), null, false, a8g.SMALL, null, null, function0, wceVar2, ((i2 << 21) & 234881024) | 196608, 216);
            wceVar = wceVar2;
            zfx.b.getClass();
            idu iduVarA2 = hdu.a(new j42(y29.G, true, new b31((byte) 25)), jy9.m, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            if (z) {
                wceVar.F0(1478536920);
                function5 = function1;
                f6j.u(function2, function5, null, wceVar, ((i3 >> 9) & 14) | ((i3 >> 3) & SyslogConstants.LOG_ALERT));
                function6 = function3;
                function7 = function4;
                f6j.t(function6, function7, null, wceVar, (i3 >> 12) & 126);
                wceVar.w(false);
            } else {
                function5 = function1;
                function6 = function3;
                function7 = function4;
                wceVar.F0(1478900178);
                wceVar.w(false);
            }
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            function5 = function1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vq(z, (Object) function0, (Object) function5, (Object) function2, (Object) function6, (b4e) function7, i, (byte) 19);
        }
    }

    public static final void g(c220 c220Var, Context context, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, boolean z, b120 b120Var, Function1 function6, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(640174511);
        int i2 = i | (wceVar.h(c220Var) ? 4 : 2) | (wceVar.j(context) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024) | (wceVar.j(function3) ? 16384 : 8192) | (wceVar.j(function4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.j(function5) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.i(z) ? 8388608 : 4194304) | (wceVar.h(b120Var) ? 67108864 : 33554432) | (wceVar.j(function6) ? 536870912 : 268435456);
        if (wceVar.t0(i2 & 1, (i2 & 306783379) != 306783378)) {
            j120 j120VarA = c220Var.a();
            if (j120VarA == null || j120VarA.a == 0) {
                wceVar.F0(1784741925);
                int i3 = i2 >> 3;
                h(c220Var, context, function1, function2, function3, function4, z, b120Var, function6, wceVar, (i2 & 524286) | (i3 & 3670016) | (29360128 & i3) | (i3 & 234881024));
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                wceVar.F0(1785271281);
                Object objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = new zhl(Boolean.TRUE);
                    wceVar.R0(objO0);
                }
                zhl zhlVar = (zhl) objO0;
                boolean zJ = wceVar.j(zhlVar);
                Object objO1 = wceVar.o0();
                if (zJ || objO1 == pk5Var) {
                    objO1 = new tc00(zhlVar, (byte) 17);
                    wceVar.R0(objO1);
                }
                Function1 function7 = (Function1) objO1;
                di9 di9Var = di9.Default;
                Object[] objArr = new Object[0];
                fzq fzqVar = new fzq(new l07((byte) 9), new qq(function7, (byte) 28), (byte) 19);
                boolean zF = wceVar.f(di9Var.ordinal()) | wceVar.h(function7);
                Object objO2 = wceVar.o0();
                if (zF || objO2 == pk5Var) {
                    objO2 = new ycv((byte) 20, (Object) di9Var, function7);
                    wceVar.R0(objO2);
                }
                ci9 ci9Var = (ci9) al6.L0(objArr, fzqVar, (Function0) objO2, wceVar, 0);
                Continuation continuation = null;
                j740.d(zhlVar, null, null, bpa.l(uq50.o0(0, 0, null, 7), null, 12).a(bpa.g(uq50.o0(0, 0, null, 7), 2)), null, szr.K(1830793771, wceVar, new dbm(function5, j120VarA, ci9Var, c220Var, context, function1, function2, function3, function4, z, b120Var, function6)), wceVar, 196608, 22);
                Object value = ((nqw) ci9Var.c).getValue();
                boolean zH = wceVar.h(ci9Var) | ((i2 & 3670016) == 1048576) | wceVar.h(j120VarA);
                Object objO3 = wceVar.o0();
                if (zH || objO3 == pk5Var) {
                    s1z s1zVar = new s1z(ci9Var, function5, j120VarA, continuation, (byte) 11);
                    wceVar.R0(s1zVar);
                    objO3 = s1zVar;
                }
                isg.k(wceVar, value, (Function2) objO3);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jjm(c220Var, context, function1, function2, function3, function4, function5, z, b120Var, function6, i);
        }
    }

    public static final void h(final c220 c220Var, Context context, final Function1 function1, final Function1 function2, final Function1 function3, final Function1 function4, boolean z, b120 b120Var, Function1 function5, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(938404355);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(c220Var) : wceVar.j(c220Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(context) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.j(function3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.j(function4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar.i(z) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= wceVar.h(b120Var) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= wceVar.j(function5) ? 67108864 : 33554432;
        }
        if (wceVar.t0(i2 & 1, (i2 & 38347923) != 38347922)) {
            w5x w5xVarB = ub1.b(z ? 0.0f : 1.0f, u2j.L(), "collapsedContentAlpha", wceVar, 3072, 20);
            wceVar = wceVar;
            w5x w5xVarB2 = ub1.b(z ? 1.0f : 0.0f, new j210(300, z ? 700 : 0, vx9.a), "completionIconAlpha", wceVar, 3072, 20);
            boolean z2 = c220Var instanceof b220;
            gh5 gh5VarK = null;
            b220 b220Var = z2 ? (b220) c220Var : null;
            kif kifVar = (kif) wceVar.n(lm5.l);
            String strD0 = uq50.d0(wceVar, R.string.trail_details_overflow_mark_as_completed);
            String strD1 = uq50.d0(wceVar, R.string.trail_details_overflow_remove_from_completed);
            String strD2 = uq50.d0(wceVar, R.string.trail_details_overflow_verified_completed_on_click_label);
            if (((Number) w5xVarB2.getValue()).floatValue() > 0.0f) {
                wceVar.F0(63494485);
                gh5VarK = szr.K(751804067, wceVar, new ff(b220Var, b120Var, strD2, strD1, strD0, function5, kifVar, w5xVarB2, (byte) 12));
                wceVar.w(false);
            } else {
                wceVar.F0(65079019);
                wceVar.w(false);
            }
            gh5 gh5Var = gh5VarK;
            l7l l7lVar = l7l.b;
            pk5 pk5Var = qk5.a;
            if (z2) {
                wceVar.F0(65189410);
                yhz yhzVar = ((b220) c220Var).d;
                o7l o7lVarE = phw.e(l7lVar, 1.0f);
                zfx.b.getClass();
                o7l o7lVarH0 = ut3.H0(o7lVarE, y29.G, 0.0f, 2);
                float fFloatValue = ((Number) w5xVarB.getValue()).floatValue();
                float fFloatValue2 = ((Number) w5xVarB.getValue()).floatValue();
                int i3 = i2 & 14;
                boolean z3 = ((i2 & 458752) == 131072) | (i3 == 4 || ((i2 & 8) != 0 && wceVar.j(c220Var)));
                Object objO0 = wceVar.o0();
                if (z3 || objO0 == pk5Var) {
                    final byte b = 0;
                    objO0 = new Function0() { // from class: bz10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (b) {
                                case 0:
                                    function4.invoke(c220Var);
                                    break;
                                case 1:
                                    function4.invoke(c220Var);
                                    break;
                                case 2:
                                    function4.invoke(c220Var);
                                    break;
                                case 3:
                                    function4.invoke(c220Var);
                                    break;
                                case 4:
                                    function4.invoke(c220Var);
                                    break;
                                default:
                                    function4.invoke(c220Var);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar.R0(objO0);
                }
                Function0 function0 = (Function0) objO0;
                boolean z4 = (i3 == 4 || ((i2 & 8) != 0 && wceVar.j(c220Var))) | ((i2 & 896) == 256);
                Object objO1 = wceVar.o0();
                if (z4 || objO1 == pk5Var) {
                    final byte b2 = 1;
                    objO1 = new Function0() { // from class: bz10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (b2) {
                                case 0:
                                    function1.invoke(c220Var);
                                    break;
                                case 1:
                                    function1.invoke(c220Var);
                                    break;
                                case 2:
                                    function1.invoke(c220Var);
                                    break;
                                case 3:
                                    function1.invoke(c220Var);
                                    break;
                                case 4:
                                    function1.invoke(c220Var);
                                    break;
                                default:
                                    function1.invoke(c220Var);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar.R0(objO1);
                }
                waj.D(yhzVar, o7lVarH0, fFloatValue, fFloatValue2, gh5Var, null, function0, (Function0) objO1, wceVar, 0, 32);
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                boolean z5 = true;
                if (c220Var instanceof z120) {
                    wceVar.F0(65746604);
                    z120 z120Var = (z120) c220Var;
                    dsj dsjVarA = dsj.a(z120Var.f, r(z120Var.g, context));
                    o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                    zfx.b.getClass();
                    o7l o7lVarH1 = ut3.H0(o7lVarE2, y29.G, 0.0f, 2);
                    float fFloatValue3 = ((Number) w5xVarB.getValue()).floatValue();
                    int i4 = i2 & 14;
                    boolean z6 = (i4 == 4 || ((i2 & 8) != 0 && wceVar.j(c220Var))) | ((i2 & 458752) == 131072);
                    Object objO2 = wceVar.o0();
                    if (z6 || objO2 == pk5Var) {
                        final byte b3 = 2;
                        objO2 = new Function0() { // from class: bz10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                switch (b3) {
                                    case 0:
                                        function4.invoke(c220Var);
                                        break;
                                    case 1:
                                        function4.invoke(c220Var);
                                        break;
                                    case 2:
                                        function4.invoke(c220Var);
                                        break;
                                    case 3:
                                        function4.invoke(c220Var);
                                        break;
                                    case 4:
                                        function4.invoke(c220Var);
                                        break;
                                    default:
                                        function4.invoke(c220Var);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar.R0(objO2);
                    }
                    Function0 function6 = (Function0) objO2;
                    boolean z7 = (i2 & 7168) == 2048;
                    if (i4 != 4 && ((i2 & 8) == 0 || !wceVar.j(c220Var))) {
                        z5 = false;
                    }
                    boolean z8 = z7 | z5;
                    Object objO3 = wceVar.o0();
                    if (z8 || objO3 == pk5Var) {
                        final byte b4 = 3;
                        objO3 = new Function0() { // from class: bz10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                switch (b4) {
                                    case 0:
                                        function2.invoke(c220Var);
                                        break;
                                    case 1:
                                        function2.invoke(c220Var);
                                        break;
                                    case 2:
                                        function2.invoke(c220Var);
                                        break;
                                    case 3:
                                        function2.invoke(c220Var);
                                        break;
                                    case 4:
                                        function2.invoke(c220Var);
                                        break;
                                    default:
                                        function2.invoke(c220Var);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar.R0(objO3);
                    }
                    waj.f(dsjVarA, o7lVarH1, fFloatValue3, null, gh5Var, null, function6, (Function0) objO3, wceVar, 0, 40);
                    wceVar = wceVar;
                    wceVar.w(false);
                } else if (c220Var instanceof a220) {
                    wceVar.F0(66365333);
                    a220 a220Var = (a220) c220Var;
                    eg egVarA = eg.a(a220Var.e, r(a220Var.f, context));
                    o7l o7lVarE3 = phw.e(l7lVar, 1.0f);
                    zfx.b.getClass();
                    o7l o7lVarH2 = ut3.H0(o7lVarE3, y29.G, 0.0f, 2);
                    float fFloatValue4 = ((Number) w5xVarB.getValue()).floatValue();
                    int i5 = i2 & 14;
                    boolean z9 = ((i2 & 458752) == 131072) | (i5 == 4 || ((i2 & 8) != 0 && wceVar.j(c220Var)));
                    Object objO4 = wceVar.o0();
                    if (z9 || objO4 == pk5Var) {
                        final byte b5 = 4;
                        objO4 = new Function0() { // from class: bz10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                switch (b5) {
                                    case 0:
                                        function4.invoke(c220Var);
                                        break;
                                    case 1:
                                        function4.invoke(c220Var);
                                        break;
                                    case 2:
                                        function4.invoke(c220Var);
                                        break;
                                    case 3:
                                        function4.invoke(c220Var);
                                        break;
                                    case 4:
                                        function4.invoke(c220Var);
                                        break;
                                    default:
                                        function4.invoke(c220Var);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar.R0(objO4);
                    }
                    Function0 function7 = (Function0) objO4;
                    boolean z10 = ((57344 & i2) == 16384) | (i5 == 4 || ((i2 & 8) != 0 && wceVar.j(c220Var)));
                    Object objO5 = wceVar.o0();
                    if (z10 || objO5 == pk5Var) {
                        final byte b6 = 5;
                        objO5 = new Function0() { // from class: bz10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                switch (b6) {
                                    case 0:
                                        function3.invoke(c220Var);
                                        break;
                                    case 1:
                                        function3.invoke(c220Var);
                                        break;
                                    case 2:
                                        function3.invoke(c220Var);
                                        break;
                                    case 3:
                                        function3.invoke(c220Var);
                                        break;
                                    case 4:
                                        function3.invoke(c220Var);
                                        break;
                                    default:
                                        function3.invoke(c220Var);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar.R0(objO5);
                    }
                    waj.a(egVarA, o7lVarH2, fFloatValue4, null, gh5Var, null, function7, (Function0) objO5, wceVar, 0, 40);
                    wceVar = wceVar;
                    wceVar.w(false);
                } else {
                    if (!Intrinsics.f(c220Var, y120.a)) {
                        throw yjx.p(wceVar, -136445119, false);
                    }
                    wceVar.F0(66955883);
                    o7l o7lVarE4 = phw.e(l7lVar, 1.0f);
                    zfx.b.getClass();
                    c8j.t(ut3.H0(o7lVarE4, y29.G, 0.0f, 2), wceVar, 0);
                    wceVar.w(false);
                }
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mp3(c220Var, context, function1, function2, function3, function4, z, b120Var, function5, i);
        }
    }

    public static final void i(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1380644033);
        int i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            ka3 ka3Var = jy9.h;
            o7l o7lVarI = hzg.i(o7lVar, pwt.b(y29.l));
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarI, d29.d.d(wceVar), bb20.k);
            zfx.b.getClass();
            o7l o7lVarJ0 = ut3.J0(o7lVarN, 0.0f, 0.0f, y29.G, 0.0f, 11);
            mok mokVarC = rj3.c(ka3Var, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            ofjVar.o(gx8.p, null, null, m8g.Small, m29.d, wceVar, 3120, 4);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cxt(o7lVar, i, (byte) 19);
        }
    }

    public static final void j(boolean z, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-944539456);
        int i2 = i | (wceVar.i(z) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024) | (wceVar.j(function3) ? 16384 : 8192) | (wceVar.j(function4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | 1572864;
        if (wceVar.t0(i2 & 1, (599187 & i2) != 599186)) {
            zfx.b.getClass();
            j42 j42Var = new j42(y29.C, true, new b31((byte) 25));
            l7l l7lVar = l7l.b;
            o7l o7lVarY = o41.Y(phw.e(l7lVar, 1.0f));
            float f = y29.A;
            float f2 = y29.G;
            o7l o7lVarJ0 = ut3.J0(o7lVarY, f2, f, f2, 0.0f, 8);
            x05 x05VarA = v05.a(j42Var, jy9.o, wceVar, 0);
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
            h7z.f(wceVar, o7lVarF, ik5.d);
            f(z, function0, function1, function2, function3, function4, wceVar, i2 & 524286);
            c8j.w(wceVar, 0);
            if (z) {
                wceVar.F0(-1618956400);
                c8j.v(null, wceVar, 0);
                wceVar.w(false);
            } else {
                wceVar.F0(-1618898740);
                wceVar.w(false);
            }
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hg2(z, function0, function1, function2, function3, function4, o7lVar2, i, HttpConstants.CR);
        }
    }

    public static final void k(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(540250603);
        int i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            c8j.x(wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cxt(o7lVar, i, (byte) 20);
        }
    }

    public static final void l(boolean z, int i, int i2, Function0 function0, o7l o7lVar, rk5 rk5Var, int i3) {
        boolean z2;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-335663266);
        int i4 = (wceVar.i(z) ? 4 : 2) | i3 | (wceVar.f(i) ? 32 : 16) | (wceVar.f(i2) ? 256 : 128) | (wceVar.j(function0) ? 2048 : 1024) | 24576;
        if (wceVar.t0(i4 & 1, (i4 & 9363) != 9362)) {
            l7l l7lVar = l7l.b;
            z2 = z;
            j740.g(z2, l7lVar, bpa.f(u2j.L(), 2), bpa.g(u2j.L(), 2), null, szr.K(1308687750, wceVar, new okk(i, i2, function0)), wceVar, (i4 & 14) | 196656, 16);
            o7lVar2 = l7lVar;
        } else {
            z2 = z;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new izc(z2, i, i2, function0, o7lVar2, i3);
        }
    }

    public static final void m(boolean z, final int i, final int i2, final Function0 function0, o7l o7lVar, final boolean z2, rk5 rk5Var, int i3) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1138431332);
        int i4 = i3 | (wceVar.i(z) ? 4 : 2) | (wceVar.f(i) ? 32 : 16) | (wceVar.f(i2) ? 256 : 128) | (wceVar.j(function0) ? 2048 : 1024) | 24576 | (wceVar.i(z2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar.t0(i4 & 1, (74899 & i4) != 74898)) {
            l7l l7lVar = l7l.b;
            j740.g(z, l7lVar, bpa.e(u2j.L(), null, 12).a(bpa.f(u2j.L(), 2)), bpa.l(u2j.L(), null, 12).a(bpa.g(u2j.L(), 2)), null, szr.K(1218032700, wceVar, new y3e() { // from class: az10
                @Override // defpackage.y3e
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    rk5 rk5Var2 = (rk5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((od1) obj).getClass();
                    wce wceVar2 = (wce) rk5Var2;
                    if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                        iir iirVar = new iir(i, i2, new uhr(new bpy(R.string.saved_list_progress_hide), function0), z2);
                        zfx.b.getClass();
                        float f = y29.G;
                        d3j.j(iirVar, ut3.J0(l7l.b, f, f, f, 0.0f, 8), wceVar2, 8, 0);
                    } else {
                        wceVar2.w0();
                    }
                    return Unit.a;
                }
            }), wceVar, (i4 & 14) | 196656, 16);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new i0m(z, i, i2, function0, o7lVar2, z2, i3);
        }
    }

    public static final void n(gz10 gz10Var, int i, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(527463749);
        int i3 = i2 | (wceVar.f(gz10Var.ordinal()) ? 4 : 2) | (wceVar.f(i) ? 32 : 16) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            q(gz10Var, function0, null, wceVar, (i3 & 14) | 48);
            vlf.u.J(dpy.i(R.plurals.list_item_count, i, dpy.f(String.valueOf(i))), null, null, null, viy.Size100, 0, 1, null, null, null, wceVar, 1597440, 942);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wy10(gz10Var, i, function0, o7lVar, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:309:0x044a  */
    /* JADX WARN: Code duplicated, block: B:310:0x044c  */
    /* JADX WARN: Code duplicated, block: B:313:0x0463  */
    /* JADX WARN: Code duplicated, block: B:314:0x0465  */
    /* JADX WARN: Code duplicated, block: B:317:0x046d  */
    /* JADX WARN: Code duplicated, block: B:318:0x046f  */
    /* JADX WARN: Code duplicated, block: B:321:0x0477  */
    /* JADX WARN: Code duplicated, block: B:322:0x0479  */
    /* JADX WARN: Code duplicated, block: B:325:0x047f  */
    /* JADX WARN: Code duplicated, block: B:326:0x0481  */
    /* JADX WARN: Code duplicated, block: B:329:0x0489  */
    /* JADX WARN: Code duplicated, block: B:330:0x048b  */
    /* JADX WARN: Code duplicated, block: B:333:0x0493  */
    /* JADX WARN: Code duplicated, block: B:334:0x0495  */
    /* JADX WARN: Code duplicated, block: B:337:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:338:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:341:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:342:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:345:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:346:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:349:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:350:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:353:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:354:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:357:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:358:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:361:0x04df A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:364:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:367:0x055a  */
    /* JADX WARN: Code duplicated, block: B:369:0x055e  */
    /* JADX WARN: Code duplicated, block: B:374:0x0592  */
    /* JADX WARN: Code duplicated, block: B:376:0x059d  */
    /* JADX WARN: Code duplicated, block: B:379:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:381:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:384:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:385:0x061c  */
    /* JADX WARN: Code duplicated, block: B:387:0x0622  */
    /* JADX WARN: Code duplicated, block: B:388:0x063a  */
    /* JADX WARN: Code duplicated, block: B:390:0x0644  */
    /* JADX WARN: Code duplicated, block: B:393:0x0659  */
    /* JADX WARN: Code duplicated, block: B:395:0x0667  */
    /* JADX WARN: Code duplicated, block: B:396:0x0669  */
    /* JADX WARN: Code duplicated, block: B:399:0x0672 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:402:0x0678  */
    /* JADX WARN: Code duplicated, block: B:405:0x068c  */
    /* JADX WARN: Code duplicated, block: B:407:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:409:0x06bd  */
    public static final void o(final e020 e020Var, final tfg tfgVar, iii iiiVar, efi efiVar, final Function0 function0, final Function0 function1, final Function0 function2, final Function0 function3, final Function0 function4, Function1 function5, final Function1 function6, final Function2 function7, final Function2 function8, final Function2 function9, Function0 function10, Function0 function11, final Function0 function12, final Function0 function13, final Function1 function14, final Function0 function15, final Function0 function16, Function0 function17, Function0 function18, final Function0 function19, final Function1 function20, final Function1 function21, final Function1 function22, final Function1 function23, final c6x c6xVar, final Function0 function24, final o7l o7lVar, rk5 rk5Var, final int i, final int i2, final int i3, final int i4) {
        Function0 function25;
        iii iiiVar2;
        efi efiVar2;
        e020 e020Var2;
        final Function0 function26;
        Function0 function27;
        Function0 function28;
        wce wceVar;
        Function1 function29;
        Function0 function30;
        int i5;
        final c6x c6xVar2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        int i6;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        Object objO0;
        wce wceVar2;
        sji sjiVar;
        boolean z16;
        tf5 tf5Var;
        o7l o7lVar2;
        boolean z17;
        Object objO1;
        Object objO2;
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(1627137262);
        int i7 = (wceVar3.j(e020Var) ? 4 : 2) | i | (wceVar3.h(tfgVar) ? 32 : 16);
        if ((i & 384) == 0) {
            i7 |= wceVar3.h(iiiVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i7 |= wceVar3.h(efiVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            function25 = function0;
            i7 |= wceVar3.j(function25) ? 16384 : 8192;
        } else {
            function25 = function0;
        }
        int i8 = i & 196608;
        int i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        if (i8 == 0) {
            i7 |= wceVar3.j(function1) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i7 |= wceVar3.j(function2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i & 12582912) == 0) {
            i7 |= wceVar3.j(function3) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i7 |= wceVar3.j(function4) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i7 |= wceVar3.j(function5) ? 536870912 : 268435456;
        }
        int i10 = i7;
        int i11 = (i2 & 6) == 0 ? i2 | (wceVar3.j(function6) ? 4 : 2) : i2;
        if ((i2 & 48) == 0) {
            i11 |= wceVar3.j(function7) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i11 |= wceVar3.j(function8) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i11 |= wceVar3.j(function9) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i11 |= wceVar3.j(function10) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i11 |= wceVar3.j(function11) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i11 |= wceVar3.j(function12) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i11 |= wceVar3.j(function13) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i11 |= wceVar3.j(function14) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i11 |= wceVar3.j(function15) ? 536870912 : 268435456;
        }
        int i12 = i11;
        int i13 = (i3 & 6) == 0 ? i3 | (wceVar3.j(function16) ? 4 : 2) : i3;
        if ((i3 & 48) == 0) {
            i13 |= wceVar3.j(function17) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i13 |= wceVar3.j(function18) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i13 |= wceVar3.j(function19) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i13 |= wceVar3.j(function20) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            if (wceVar3.j(function21)) {
                i9 = 131072;
            }
            i13 |= i9;
        }
        if ((i3 & 1572864) == 0) {
            i13 |= wceVar3.j(function22) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i13 |= wceVar3.j(function23) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i13 |= (i3 & 134217728) == 0 ? wceVar3.h(c6xVar) : wceVar3.j(c6xVar) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i13 |= wceVar3.j(function24) ? 536870912 : 268435456;
        }
        if (wceVar3.t0(i10 & 1, ((i10 & 306783379) == 306783378 && (i12 & 306783379) == 306783378 && (i13 & 306783379) == 306783378 && (((i4 & 6) == 0 ? i4 | (wceVar3.h(o7lVar) ? 4 : 2) : i4) & 3) == 2) ? false : true)) {
            final Context context = (Context) wceVar3.n(AndroidCompositionLocals_androidKt.b);
            e1i e1iVarA = h1i.a(0, 0, wceVar3, 3);
            Object objO3 = wceVar3.o0();
            pk5 pk5Var = qk5.a;
            if (objO3 == pk5Var) {
                objO3 = b.d(Boolean.FALSE, vlf.t);
                wceVar3.R0(objO3);
            }
            final uhl uhlVar = (uhl) objO3;
            WeakHashMap weakHashMap = p530.x;
            float fA = uq50.j(wsy.a(wceVar3).g, wceVar3).a();
            Object objO4 = wceVar3.o0();
            if (objO4 == pk5Var) {
                objO4 = pqw.b(new sd1(e1iVarA, (byte) 26));
                wceVar3.R0(objO4);
            }
            w5x w5xVar = (w5x) objO4;
            List list = e020Var.e;
            final ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof b220) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                i5 = 0;
            } else {
                Iterator it = arrayList.iterator();
                int i14 = 0;
                while (it.hasNext()) {
                    if (((b220) it.next()).d.o && (i14 = i14 + 1) < 0) {
                        iz4.o();
                        throw null;
                    }
                }
                i5 = i14;
            }
            l220 l220Var = e020Var.a.e;
            final boolean z18 = (l220Var == null || !l220.c(l220Var.a)) && !arrayList.isEmpty();
            o7l o7lVarD = phw.d(o7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar3.T);
            q2q q2qVarP = wceVar3.p();
            o7l o7lVarF = e78.F(wceVar3, o7lVarD);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(vuhVar);
            } else {
                wceVar3.U0();
            }
            h7z.f(wceVar3, mokVarC, ik5.g);
            h7z.f(wceVar3, q2qVarP, ik5.f);
            h7z.b(wceVar3, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar3, ik5.k);
            h7z.f(wceVar3, o7lVarF, ik5.d);
            zfx.b.getClass();
            float f = y29.G;
            j42 j42Var = new j42(f, true, new b31((byte) 25));
            o7l o7lVarN = yg8.n(phw.d(l7l.b, 1.0f), py8.d.d(wceVar3), bb20.k);
            int i15 = i10 & 14;
            boolean z19 = (i15 == 4 || wceVar3.j(e020Var)) | ((i10 & 57344) == 16384) | ((i10 & 458752) == 131072) | ((i10 & 3670016) == 1048576) | ((i10 & 29360128) == 8388608) | ((i10 & 234881024) == 67108864);
            if ((i13 & 234881024) != 67108864) {
                if ((i13 & 134217728) != 0) {
                    c6xVar2 = c6xVar;
                    if (wceVar3.j(c6xVar2)) {
                    }
                    boolean z20 = z19 | z;
                    if ((i13 & 1879048192) == 536870912) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean zI = z20 | z2 | wceVar3.i(z18) | wceVar3.f(i5) | wceVar3.j(arrayList);
                    if ((i12 & 29360128) == 8388608) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z21 = z3 | zI;
                    if ((i12 & 3670016) == 1048576) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z22 = z21 | z4;
                    if ((i10 & SyslogConstants.LOG_ALERT) == 32) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z23 = z22 | z5;
                    if ((i12 & SyslogConstants.LOG_ALERT) == 32) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean z24 = z23 | z6;
                    if ((i12 & 896) == 256) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z25 = z24 | z7;
                    if ((i12 & 7168) == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean zJ = z25 | z8 | wceVar3.j(context);
                    i6 = i13 & 57344;
                    if (i6 == 16384) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z26 = zJ | z9;
                    if ((i13 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z27 = z10 | z26;
                    if ((i13 & 3670016) == 1048576) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean z28 = z27 | z11;
                    if ((i12 & 14) == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    boolean z29 = z28 | z12;
                    if ((i13 & 29360128) == 8388608) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    boolean z30 = z29 | z13;
                    if ((i12 & 234881024) == 67108864) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z30 | z14;
                    objO0 = wceVar3.o0();
                    if (!z15 || objO0 == pk5Var) {
                        final int i16 = i5;
                        final Function0 function31 = function25;
                        Function1 function32 = new Function1() { // from class: sy10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                m0i m0iVar = (m0i) obj2;
                                m0iVar.getClass();
                                final e020 e020Var3 = e020Var;
                                final Function0 function33 = function31;
                                final Function0 function34 = function1;
                                final Function0 function35 = function2;
                                final Function0 function36 = function3;
                                final Function0 function37 = function4;
                                final c6x c6xVar3 = c6xVar2;
                                final Function0 function38 = function24;
                                final boolean z31 = z18;
                                final int i17 = i16;
                                final ArrayList arrayList2 = arrayList;
                                final Function0 function39 = function12;
                                final Function0 function40 = function13;
                                y3e y3eVar = new y3e() { // from class: vy10
                                    @Override // defpackage.y3e
                                    public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                        gh5 gh5VarK;
                                        rk5 rk5Var2 = (rk5) obj4;
                                        int iIntValue = ((Integer) obj5).intValue();
                                        ((exh) obj3).getClass();
                                        wce wceVar4 = (wce) rk5Var2;
                                        if (wceVar4.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar4, 0);
                                            int iHashCode2 = Long.hashCode(wceVar4.T);
                                            q2q q2qVarP2 = wceVar4.p();
                                            o7l o7lVarF2 = e78.F(wceVar4, l7l.b);
                                            jk5.j0.getClass();
                                            vuh vuhVar2 = ik5.b;
                                            wceVar4.J0();
                                            if (wceVar4.S) {
                                                wceVar4.o(vuhVar2);
                                            } else {
                                                wceVar4.U0();
                                            }
                                            h7z.f(wceVar4, x05VarA, ik5.g);
                                            h7z.f(wceVar4, q2qVarP2, ik5.f);
                                            h7z.b(wceVar4, Integer.valueOf(iHashCode2), ik5.j);
                                            h7z.e(wceVar4, ik5.k);
                                            h7z.f(wceVar4, o7lVarF2, ik5.d);
                                            e020 e020Var4 = e020Var3;
                                            cpy cpyVar = e020Var4.b;
                                            cpy cpyVar2 = e020Var4.c;
                                            boolean z32 = e020Var4.g;
                                            boolean z33 = z31;
                                            int i18 = i17;
                                            ArrayList arrayList3 = arrayList2;
                                            if (z33) {
                                                wceVar4.F0(1686287749);
                                                gh5VarK = szr.K(2045279935, wceVar4, new vyz(e020Var4, i18, arrayList3, function40));
                                                wceVar4.w(false);
                                            } else {
                                                wceVar4.F0(1686756841);
                                                wceVar4.w(false);
                                                gh5VarK = null;
                                            }
                                            fz10.e(cpyVar, cpyVar2, z32, function33, function34, function35, function36, function37, c6xVar3, function38, null, gh5VarK, wceVar4, 0, 1024);
                                            if (z33) {
                                                wceVar4.F0(1686897798);
                                                fz10.m(e020Var4.h, i18, arrayList3.size(), function39, null, e020Var4.l, wceVar4, 0);
                                                wceVar4.w(false);
                                            } else {
                                                wceVar4.F0(1687327365);
                                                wceVar4.w(false);
                                            }
                                            wceVar4.w(true);
                                        } else {
                                            wceVar4.w0();
                                        }
                                        return Unit.a;
                                    }
                                };
                                byte b = 1;
                                m0i.e(m0iVar, "user-list-header", null, new gh5(true, -903013197, y3eVar), 2);
                                tfg tfgVar2 = tfgVar;
                                if (!tfgVar2.b.isEmpty()) {
                                    m0i.e(m0iVar, "user-list-highlights", null, new gh5(true, 491323768, new xy10(tfgVar2, function7, function8, function9, (byte) 0)), 2);
                                }
                                m0i.e(m0iVar, "user-list-sort-menu", null, new gh5(true, 960855580, new uy10(e020Var3, uhlVar, b)), 2);
                                List list2 = e020Var3.e;
                                m0iVar.f(list2.size(), new gmu(new ih10((byte) 7), list2, (byte) 11), new dlp(list2, (byte) 21), new gh5(true, 2039820996, new ez10(list2, z31, e020Var3, context, function20, function21, function22, function6, function23, function14)));
                                m0i.e(m0iVar, "user-list-bottom-spacer", null, cd2.l, 2);
                                return Unit.a;
                            }
                        };
                        e020Var2 = e020Var;
                        wceVar2 = wceVar3;
                        wceVar2.R0(function32);
                        objO0 = function32;
                    } else {
                        e020Var2 = e020Var;
                        wceVar2 = wceVar3;
                    }
                    wce wceVar4 = wceVar2;
                    p45.d(o7lVarN, null, null, j42Var, null, null, false, null, (Function1) objO0, wceVar4, 0, 494);
                    wceVar = wceVar4;
                    sjiVar = e020Var2.a;
                    if (!sjiVar.a || sjiVar.i) {
                        z16 = false;
                        wceVar.F0(1522597620);
                        sao.n(((Boolean) w5xVar.getValue()).booleanValue(), function19, f + fA, null, wceVar, 6 | ((i13 >> 3) & 896), 8);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(1522818650);
                        z16 = false;
                        wceVar.w(false);
                    }
                    tf5Var = e020Var2.i;
                    if (tf5Var == null) {
                        wceVar.F0(1522861987);
                        wceVar.w(z16);
                    } else {
                        wceVar.F0(1522861988);
                        a(tf5Var, fA, function15, function16, wceVar, ((r19 >> 18) & 7168) | 6 | ((i13 << 12) & 57344));
                        Unit unit = Unit.a;
                        wceVar.w(z16);
                    }
                    wceVar.w(true);
                    efiVar2 = efiVar;
                    if (efiVar2 == null) {
                        wceVar.F0(1052281229);
                        wceVar.w(z16);
                        function27 = function17;
                        o7lVar2 = null;
                    } else {
                        wceVar.F0(1052281230);
                        function27 = function17;
                        o7lVar2 = null;
                        u8o.n(efiVar2, function27, null, wceVar, i13 & SyslogConstants.LOG_ALERT);
                        Unit unit2 = Unit.a;
                        wceVar.w(z16);
                    }
                    iiiVar2 = iiiVar;
                    if (iiiVar2 instanceof fii) {
                        wceVar.F0(1052550527);
                        q2j.i(isg.c0(e020Var2.e), ((fii) iiiVar2).a, function10, function6, function20, null, wceVar, ((r19 >> 6) & 896) | ((i12 << 9) & 7168) | i6);
                        function26 = function10;
                        wceVar = wceVar;
                        wceVar.w(z16);
                        function30 = function11;
                    } else {
                        function26 = function10;
                        if (iiiVar2 instanceof hii) {
                            wceVar.F0(1052931765);
                            function30 = function11;
                            ghj.i(function30, function26, o7lVar2, wceVar, ((r19 >> 15) & 14) | ((r19 >> 9) & SyslogConstants.LOG_ALERT));
                            wceVar.w(z16);
                        } else {
                            function30 = function11;
                            if (!Intrinsics.f(iiiVar2, gii.a)) {
                                throw yjx.p(wceVar, 311045253, z16);
                            }
                            wceVar.F0(311066482);
                            wceVar.w(z16);
                        }
                    }
                    if (((Boolean) uhlVar.getValue()).booleanValue()) {
                        wceVar.F0(1053171178);
                        gz10 gz10Var = e020Var2.d;
                        if ((i10 & 1879048192) == 536870912) {
                            z17 = true;
                        } else {
                            z17 = z16;
                        }
                        objO1 = wceVar.o0();
                        if (!z17 || objO1 == pk5Var) {
                            function29 = function5;
                            objO1 = new ou(function29, uhlVar, HttpConstants.CR);
                            wceVar.R0(objO1);
                        } else {
                            function29 = function5;
                        }
                        Function1 function33 = (Function1) objO1;
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new b000(uhlVar, (byte) 17);
                            wceVar.R0(objO2);
                        }
                        k4q.s(gz10Var, function33, (Function0) objO2, null, wceVar, 384);
                        wceVar.w(z16);
                    } else {
                        function29 = function5;
                        wceVar.F0(1053488308);
                        wceVar.w(z16);
                    }
                    function28 = function18;
                    b(e020Var2, function28, wceVar, 8 | i15 | ((i13 >> 3) & SyslogConstants.LOG_ALERT));
                } else {
                    c6xVar2 = c6xVar;
                }
                z = false;
                boolean z210 = z19 | z;
                if ((i13 & 1879048192) == 536870912) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zI2 = z210 | z2 | wceVar3.i(z18) | wceVar3.f(i5) | wceVar3.j(arrayList);
                if ((i12 & 29360128) == 8388608) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z211 = z3 | zI2;
                if ((i12 & 3670016) == 1048576) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z212 = z211 | z4;
                if ((i10 & SyslogConstants.LOG_ALERT) == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z213 = z212 | z5;
                if ((i12 & SyslogConstants.LOG_ALERT) == 32) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z214 = z213 | z6;
                if ((i12 & 896) == 256) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z215 = z214 | z7;
                if ((i12 & 7168) == 2048) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean zJ2 = z215 | z8 | wceVar3.j(context);
                i6 = i13 & 57344;
                if (i6 == 16384) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z216 = zJ2 | z9;
                if ((i13 & 458752) == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z217 = z10 | z216;
                if ((i13 & 3670016) == 1048576) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z218 = z217 | z11;
                if ((i12 & 14) == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean z219 = z218 | z12;
                if ((i13 & 29360128) == 8388608) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean z31 = z219 | z13;
                if ((i12 & 234881024) == 67108864) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z31 | z14;
                objO0 = wceVar3.o0();
                if (z15) {
                    final int i17 = i5;
                    final Function0 function34 = function25;
                    Function1 function35 = new Function1() { // from class: sy10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            m0i m0iVar = (m0i) obj2;
                            m0iVar.getClass();
                            final e020 e020Var3 = e020Var;
                            final Function0 function36 = function34;
                            final Function0 function37 = function1;
                            final Function0 function38 = function2;
                            final Function0 function39 = function3;
                            final Function0 function310 = function4;
                            final c6x c6xVar3 = c6xVar2;
                            final Function0 function311 = function24;
                            final boolean z32 = z18;
                            final int i18 = i17;
                            final ArrayList arrayList2 = arrayList;
                            final Function0 function312 = function12;
                            final Function0 function40 = function13;
                            y3e y3eVar = new y3e() { // from class: vy10
                                @Override // defpackage.y3e
                                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                    gh5 gh5VarK;
                                    rk5 rk5Var2 = (rk5) obj4;
                                    int iIntValue = ((Integer) obj5).intValue();
                                    ((exh) obj3).getClass();
                                    wce wceVar5 = (wce) rk5Var2;
                                    if (wceVar5.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                        x05 x05VarA = v05.a(al6.d, jy9.o, wceVar5, 0);
                                        int iHashCode2 = Long.hashCode(wceVar5.T);
                                        q2q q2qVarP2 = wceVar5.p();
                                        o7l o7lVarF2 = e78.F(wceVar5, l7l.b);
                                        jk5.j0.getClass();
                                        vuh vuhVar2 = ik5.b;
                                        wceVar5.J0();
                                        if (wceVar5.S) {
                                            wceVar5.o(vuhVar2);
                                        } else {
                                            wceVar5.U0();
                                        }
                                        h7z.f(wceVar5, x05VarA, ik5.g);
                                        h7z.f(wceVar5, q2qVarP2, ik5.f);
                                        h7z.b(wceVar5, Integer.valueOf(iHashCode2), ik5.j);
                                        h7z.e(wceVar5, ik5.k);
                                        h7z.f(wceVar5, o7lVarF2, ik5.d);
                                        e020 e020Var4 = e020Var3;
                                        cpy cpyVar = e020Var4.b;
                                        cpy cpyVar2 = e020Var4.c;
                                        boolean z33 = e020Var4.g;
                                        boolean z34 = z32;
                                        int i19 = i18;
                                        ArrayList arrayList3 = arrayList2;
                                        if (z34) {
                                            wceVar5.F0(1686287749);
                                            gh5VarK = szr.K(2045279935, wceVar5, new vyz(e020Var4, i19, arrayList3, function40));
                                            wceVar5.w(false);
                                        } else {
                                            wceVar5.F0(1686756841);
                                            wceVar5.w(false);
                                            gh5VarK = null;
                                        }
                                        fz10.e(cpyVar, cpyVar2, z33, function36, function37, function38, function39, function310, c6xVar3, function311, null, gh5VarK, wceVar5, 0, 1024);
                                        if (z34) {
                                            wceVar5.F0(1686897798);
                                            fz10.m(e020Var4.h, i19, arrayList3.size(), function312, null, e020Var4.l, wceVar5, 0);
                                            wceVar5.w(false);
                                        } else {
                                            wceVar5.F0(1687327365);
                                            wceVar5.w(false);
                                        }
                                        wceVar5.w(true);
                                    } else {
                                        wceVar5.w0();
                                    }
                                    return Unit.a;
                                }
                            };
                            byte b = 1;
                            m0i.e(m0iVar, "user-list-header", null, new gh5(true, -903013197, y3eVar), 2);
                            tfg tfgVar2 = tfgVar;
                            if (!tfgVar2.b.isEmpty()) {
                                m0i.e(m0iVar, "user-list-highlights", null, new gh5(true, 491323768, new xy10(tfgVar2, function7, function8, function9, (byte) 0)), 2);
                            }
                            m0i.e(m0iVar, "user-list-sort-menu", null, new gh5(true, 960855580, new uy10(e020Var3, uhlVar, b)), 2);
                            List list2 = e020Var3.e;
                            m0iVar.f(list2.size(), new gmu(new ih10((byte) 7), list2, (byte) 11), new dlp(list2, (byte) 21), new gh5(true, 2039820996, new ez10(list2, z32, e020Var3, context, function20, function21, function22, function6, function23, function14)));
                            m0i.e(m0iVar, "user-list-bottom-spacer", null, cd2.l, 2);
                            return Unit.a;
                        }
                    };
                    e020Var2 = e020Var;
                    wceVar2 = wceVar3;
                    wceVar2.R0(function35);
                    objO0 = function35;
                } else {
                    final int i18 = i5;
                    final Function0 function36 = function25;
                    Function1 function37 = new Function1() { // from class: sy10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            m0i m0iVar = (m0i) obj2;
                            m0iVar.getClass();
                            final e020 e020Var3 = e020Var;
                            final Function0 function38 = function36;
                            final Function0 function39 = function1;
                            final Function0 function310 = function2;
                            final Function0 function311 = function3;
                            final Function0 function312 = function4;
                            final c6x c6xVar3 = c6xVar2;
                            final Function0 function313 = function24;
                            final boolean z32 = z18;
                            final int i19 = i18;
                            final ArrayList arrayList2 = arrayList;
                            final Function0 function314 = function12;
                            final Function0 function40 = function13;
                            y3e y3eVar = new y3e() { // from class: vy10
                                @Override // defpackage.y3e
                                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                    gh5 gh5VarK;
                                    rk5 rk5Var2 = (rk5) obj4;
                                    int iIntValue = ((Integer) obj5).intValue();
                                    ((exh) obj3).getClass();
                                    wce wceVar5 = (wce) rk5Var2;
                                    if (wceVar5.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                        x05 x05VarA = v05.a(al6.d, jy9.o, wceVar5, 0);
                                        int iHashCode2 = Long.hashCode(wceVar5.T);
                                        q2q q2qVarP2 = wceVar5.p();
                                        o7l o7lVarF2 = e78.F(wceVar5, l7l.b);
                                        jk5.j0.getClass();
                                        vuh vuhVar2 = ik5.b;
                                        wceVar5.J0();
                                        if (wceVar5.S) {
                                            wceVar5.o(vuhVar2);
                                        } else {
                                            wceVar5.U0();
                                        }
                                        h7z.f(wceVar5, x05VarA, ik5.g);
                                        h7z.f(wceVar5, q2qVarP2, ik5.f);
                                        h7z.b(wceVar5, Integer.valueOf(iHashCode2), ik5.j);
                                        h7z.e(wceVar5, ik5.k);
                                        h7z.f(wceVar5, o7lVarF2, ik5.d);
                                        e020 e020Var4 = e020Var3;
                                        cpy cpyVar = e020Var4.b;
                                        cpy cpyVar2 = e020Var4.c;
                                        boolean z33 = e020Var4.g;
                                        boolean z34 = z32;
                                        int i110 = i19;
                                        ArrayList arrayList3 = arrayList2;
                                        if (z34) {
                                            wceVar5.F0(1686287749);
                                            gh5VarK = szr.K(2045279935, wceVar5, new vyz(e020Var4, i110, arrayList3, function40));
                                            wceVar5.w(false);
                                        } else {
                                            wceVar5.F0(1686756841);
                                            wceVar5.w(false);
                                            gh5VarK = null;
                                        }
                                        fz10.e(cpyVar, cpyVar2, z33, function38, function39, function310, function311, function312, c6xVar3, function313, null, gh5VarK, wceVar5, 0, 1024);
                                        if (z34) {
                                            wceVar5.F0(1686897798);
                                            fz10.m(e020Var4.h, i110, arrayList3.size(), function314, null, e020Var4.l, wceVar5, 0);
                                            wceVar5.w(false);
                                        } else {
                                            wceVar5.F0(1687327365);
                                            wceVar5.w(false);
                                        }
                                        wceVar5.w(true);
                                    } else {
                                        wceVar5.w0();
                                    }
                                    return Unit.a;
                                }
                            };
                            byte b = 1;
                            m0i.e(m0iVar, "user-list-header", null, new gh5(true, -903013197, y3eVar), 2);
                            tfg tfgVar2 = tfgVar;
                            if (!tfgVar2.b.isEmpty()) {
                                m0i.e(m0iVar, "user-list-highlights", null, new gh5(true, 491323768, new xy10(tfgVar2, function7, function8, function9, (byte) 0)), 2);
                            }
                            m0i.e(m0iVar, "user-list-sort-menu", null, new gh5(true, 960855580, new uy10(e020Var3, uhlVar, b)), 2);
                            List list2 = e020Var3.e;
                            m0iVar.f(list2.size(), new gmu(new ih10((byte) 7), list2, (byte) 11), new dlp(list2, (byte) 21), new gh5(true, 2039820996, new ez10(list2, z32, e020Var3, context, function20, function21, function22, function6, function23, function14)));
                            m0i.e(m0iVar, "user-list-bottom-spacer", null, cd2.l, 2);
                            return Unit.a;
                        }
                    };
                    e020Var2 = e020Var;
                    wceVar2 = wceVar3;
                    wceVar2.R0(function37);
                    objO0 = function37;
                }
                wce wceVar5 = wceVar2;
                p45.d(o7lVarN, null, null, j42Var, null, null, false, null, (Function1) objO0, wceVar5, 0, 494);
                wceVar = wceVar5;
                sjiVar = e020Var2.a;
                if (sjiVar.a) {
                    z16 = false;
                    wceVar.F0(1522597620);
                    sao.n(((Boolean) w5xVar.getValue()).booleanValue(), function19, f + fA, null, wceVar, 6 | ((i13 >> 3) & 896), 8);
                    wceVar.w(false);
                } else {
                    z16 = false;
                    wceVar.F0(1522597620);
                    sao.n(((Boolean) w5xVar.getValue()).booleanValue(), function19, f + fA, null, wceVar, 6 | ((i13 >> 3) & 896), 8);
                    wceVar.w(false);
                }
                tf5Var = e020Var2.i;
                if (tf5Var == null) {
                    wceVar.F0(1522861987);
                    wceVar.w(z16);
                } else {
                    wceVar.F0(1522861988);
                    a(tf5Var, fA, function15, function16, wceVar, ((r19 >> 18) & 7168) | 6 | ((i13 << 12) & 57344));
                    Unit unit3 = Unit.a;
                    wceVar.w(z16);
                }
                wceVar.w(true);
                efiVar2 = efiVar;
                if (efiVar2 == null) {
                    wceVar.F0(1052281229);
                    wceVar.w(z16);
                    function27 = function17;
                    o7lVar2 = null;
                } else {
                    wceVar.F0(1052281230);
                    function27 = function17;
                    o7lVar2 = null;
                    u8o.n(efiVar2, function27, null, wceVar, i13 & SyslogConstants.LOG_ALERT);
                    Unit unit4 = Unit.a;
                    wceVar.w(z16);
                }
                iiiVar2 = iiiVar;
                if (iiiVar2 instanceof fii) {
                    wceVar.F0(1052550527);
                    q2j.i(isg.c0(e020Var2.e), ((fii) iiiVar2).a, function10, function6, function20, null, wceVar, ((r19 >> 6) & 896) | ((i12 << 9) & 7168) | i6);
                    function26 = function10;
                    wceVar = wceVar;
                    wceVar.w(z16);
                    function30 = function11;
                } else {
                    function26 = function10;
                    if (iiiVar2 instanceof hii) {
                        wceVar.F0(1052931765);
                        function30 = function11;
                        ghj.i(function30, function26, o7lVar2, wceVar, ((r19 >> 15) & 14) | ((r19 >> 9) & SyslogConstants.LOG_ALERT));
                        wceVar.w(z16);
                    } else {
                        function30 = function11;
                        if (!Intrinsics.f(iiiVar2, gii.a)) {
                            throw yjx.p(wceVar, 311045253, z16);
                        }
                        wceVar.F0(311066482);
                        wceVar.w(z16);
                    }
                }
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    wceVar.F0(1053171178);
                    gz10 gz10Var2 = e020Var2.d;
                    if ((i10 & 1879048192) == 536870912) {
                        z17 = true;
                    } else {
                        z17 = z16;
                    }
                    objO1 = wceVar.o0();
                    if (z17) {
                        function29 = function5;
                        objO1 = new ou(function29, uhlVar, HttpConstants.CR);
                        wceVar.R0(objO1);
                    } else {
                        function29 = function5;
                        objO1 = new ou(function29, uhlVar, HttpConstants.CR);
                        wceVar.R0(objO1);
                    }
                    Function1 function38 = (Function1) objO1;
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new b000(uhlVar, (byte) 17);
                        wceVar.R0(objO2);
                    }
                    k4q.s(gz10Var2, function38, (Function0) objO2, null, wceVar, 384);
                    wceVar.w(z16);
                } else {
                    function29 = function5;
                    wceVar.F0(1053488308);
                    wceVar.w(z16);
                }
                function28 = function18;
                b(e020Var2, function28, wceVar, 8 | i15 | ((i13 >> 3) & SyslogConstants.LOG_ALERT));
            } else {
                c6xVar2 = c6xVar;
            }
            z = true;
            boolean z2110 = z19 | z;
            if ((i13 & 1879048192) == 536870912) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zI3 = z2110 | z2 | wceVar3.i(z18) | wceVar3.f(i5) | wceVar3.j(arrayList);
            if ((i12 & 29360128) == 8388608) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z2111 = z3 | zI3;
            if ((i12 & 3670016) == 1048576) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean z2112 = z2111 | z4;
            if ((i10 & SyslogConstants.LOG_ALERT) == 32) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean z2113 = z2112 | z5;
            if ((i12 & SyslogConstants.LOG_ALERT) == 32) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean z2114 = z2113 | z6;
            if ((i12 & 896) == 256) {
                z7 = true;
            } else {
                z7 = false;
            }
            boolean z2115 = z2114 | z7;
            if ((i12 & 7168) == 2048) {
                z8 = true;
            } else {
                z8 = false;
            }
            boolean zJ3 = z2115 | z8 | wceVar3.j(context);
            i6 = i13 & 57344;
            if (i6 == 16384) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean z2116 = zJ3 | z9;
            if ((i13 & 458752) == 131072) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z2117 = z10 | z2116;
            if ((i13 & 3670016) == 1048576) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z2118 = z2117 | z11;
            if ((i12 & 14) == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean z2119 = z2118 | z12;
            if ((i13 & 29360128) == 8388608) {
                z13 = true;
            } else {
                z13 = false;
            }
            boolean z32 = z2119 | z13;
            if ((i12 & 234881024) == 67108864) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = z32 | z14;
            objO0 = wceVar3.o0();
            if (z15) {
                final int i19 = i5;
                final Function0 function39 = function25;
                Function1 function310 = new Function1() { // from class: sy10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        m0i m0iVar = (m0i) obj2;
                        m0iVar.getClass();
                        final e020 e020Var3 = e020Var;
                        final Function0 function311 = function39;
                        final Function0 function312 = function1;
                        final Function0 function313 = function2;
                        final Function0 function314 = function3;
                        final Function0 function315 = function4;
                        final c6x c6xVar3 = c6xVar2;
                        final Function0 function316 = function24;
                        final boolean z33 = z18;
                        final int i110 = i19;
                        final ArrayList arrayList2 = arrayList;
                        final Function0 function317 = function12;
                        final Function0 function40 = function13;
                        y3e y3eVar = new y3e() { // from class: vy10
                            @Override // defpackage.y3e
                            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                gh5 gh5VarK;
                                rk5 rk5Var2 = (rk5) obj4;
                                int iIntValue = ((Integer) obj5).intValue();
                                ((exh) obj3).getClass();
                                wce wceVar6 = (wce) rk5Var2;
                                if (wceVar6.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar6, 0);
                                    int iHashCode2 = Long.hashCode(wceVar6.T);
                                    q2q q2qVarP2 = wceVar6.p();
                                    o7l o7lVarF2 = e78.F(wceVar6, l7l.b);
                                    jk5.j0.getClass();
                                    vuh vuhVar2 = ik5.b;
                                    wceVar6.J0();
                                    if (wceVar6.S) {
                                        wceVar6.o(vuhVar2);
                                    } else {
                                        wceVar6.U0();
                                    }
                                    h7z.f(wceVar6, x05VarA, ik5.g);
                                    h7z.f(wceVar6, q2qVarP2, ik5.f);
                                    h7z.b(wceVar6, Integer.valueOf(iHashCode2), ik5.j);
                                    h7z.e(wceVar6, ik5.k);
                                    h7z.f(wceVar6, o7lVarF2, ik5.d);
                                    e020 e020Var4 = e020Var3;
                                    cpy cpyVar = e020Var4.b;
                                    cpy cpyVar2 = e020Var4.c;
                                    boolean z34 = e020Var4.g;
                                    boolean z35 = z33;
                                    int i111 = i110;
                                    ArrayList arrayList3 = arrayList2;
                                    if (z35) {
                                        wceVar6.F0(1686287749);
                                        gh5VarK = szr.K(2045279935, wceVar6, new vyz(e020Var4, i111, arrayList3, function40));
                                        wceVar6.w(false);
                                    } else {
                                        wceVar6.F0(1686756841);
                                        wceVar6.w(false);
                                        gh5VarK = null;
                                    }
                                    fz10.e(cpyVar, cpyVar2, z34, function311, function312, function313, function314, function315, c6xVar3, function316, null, gh5VarK, wceVar6, 0, 1024);
                                    if (z35) {
                                        wceVar6.F0(1686897798);
                                        fz10.m(e020Var4.h, i111, arrayList3.size(), function317, null, e020Var4.l, wceVar6, 0);
                                        wceVar6.w(false);
                                    } else {
                                        wceVar6.F0(1687327365);
                                        wceVar6.w(false);
                                    }
                                    wceVar6.w(true);
                                } else {
                                    wceVar6.w0();
                                }
                                return Unit.a;
                            }
                        };
                        byte b = 1;
                        m0i.e(m0iVar, "user-list-header", null, new gh5(true, -903013197, y3eVar), 2);
                        tfg tfgVar2 = tfgVar;
                        if (!tfgVar2.b.isEmpty()) {
                            m0i.e(m0iVar, "user-list-highlights", null, new gh5(true, 491323768, new xy10(tfgVar2, function7, function8, function9, (byte) 0)), 2);
                        }
                        m0i.e(m0iVar, "user-list-sort-menu", null, new gh5(true, 960855580, new uy10(e020Var3, uhlVar, b)), 2);
                        List list2 = e020Var3.e;
                        m0iVar.f(list2.size(), new gmu(new ih10((byte) 7), list2, (byte) 11), new dlp(list2, (byte) 21), new gh5(true, 2039820996, new ez10(list2, z33, e020Var3, context, function20, function21, function22, function6, function23, function14)));
                        m0i.e(m0iVar, "user-list-bottom-spacer", null, cd2.l, 2);
                        return Unit.a;
                    }
                };
                e020Var2 = e020Var;
                wceVar2 = wceVar3;
                wceVar2.R0(function310);
                objO0 = function310;
            } else {
                final int i110 = i5;
                final Function0 function311 = function25;
                Function1 function312 = new Function1() { // from class: sy10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        m0i m0iVar = (m0i) obj2;
                        m0iVar.getClass();
                        final e020 e020Var3 = e020Var;
                        final Function0 function313 = function311;
                        final Function0 function314 = function1;
                        final Function0 function315 = function2;
                        final Function0 function316 = function3;
                        final Function0 function317 = function4;
                        final c6x c6xVar3 = c6xVar2;
                        final Function0 function318 = function24;
                        final boolean z33 = z18;
                        final int i111 = i110;
                        final ArrayList arrayList2 = arrayList;
                        final Function0 function319 = function12;
                        final Function0 function40 = function13;
                        y3e y3eVar = new y3e() { // from class: vy10
                            @Override // defpackage.y3e
                            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                gh5 gh5VarK;
                                rk5 rk5Var2 = (rk5) obj4;
                                int iIntValue = ((Integer) obj5).intValue();
                                ((exh) obj3).getClass();
                                wce wceVar6 = (wce) rk5Var2;
                                if (wceVar6.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar6, 0);
                                    int iHashCode2 = Long.hashCode(wceVar6.T);
                                    q2q q2qVarP2 = wceVar6.p();
                                    o7l o7lVarF2 = e78.F(wceVar6, l7l.b);
                                    jk5.j0.getClass();
                                    vuh vuhVar2 = ik5.b;
                                    wceVar6.J0();
                                    if (wceVar6.S) {
                                        wceVar6.o(vuhVar2);
                                    } else {
                                        wceVar6.U0();
                                    }
                                    h7z.f(wceVar6, x05VarA, ik5.g);
                                    h7z.f(wceVar6, q2qVarP2, ik5.f);
                                    h7z.b(wceVar6, Integer.valueOf(iHashCode2), ik5.j);
                                    h7z.e(wceVar6, ik5.k);
                                    h7z.f(wceVar6, o7lVarF2, ik5.d);
                                    e020 e020Var4 = e020Var3;
                                    cpy cpyVar = e020Var4.b;
                                    cpy cpyVar2 = e020Var4.c;
                                    boolean z34 = e020Var4.g;
                                    boolean z35 = z33;
                                    int i112 = i111;
                                    ArrayList arrayList3 = arrayList2;
                                    if (z35) {
                                        wceVar6.F0(1686287749);
                                        gh5VarK = szr.K(2045279935, wceVar6, new vyz(e020Var4, i112, arrayList3, function40));
                                        wceVar6.w(false);
                                    } else {
                                        wceVar6.F0(1686756841);
                                        wceVar6.w(false);
                                        gh5VarK = null;
                                    }
                                    fz10.e(cpyVar, cpyVar2, z34, function313, function314, function315, function316, function317, c6xVar3, function318, null, gh5VarK, wceVar6, 0, 1024);
                                    if (z35) {
                                        wceVar6.F0(1686897798);
                                        fz10.m(e020Var4.h, i112, arrayList3.size(), function319, null, e020Var4.l, wceVar6, 0);
                                        wceVar6.w(false);
                                    } else {
                                        wceVar6.F0(1687327365);
                                        wceVar6.w(false);
                                    }
                                    wceVar6.w(true);
                                } else {
                                    wceVar6.w0();
                                }
                                return Unit.a;
                            }
                        };
                        byte b = 1;
                        m0i.e(m0iVar, "user-list-header", null, new gh5(true, -903013197, y3eVar), 2);
                        tfg tfgVar2 = tfgVar;
                        if (!tfgVar2.b.isEmpty()) {
                            m0i.e(m0iVar, "user-list-highlights", null, new gh5(true, 491323768, new xy10(tfgVar2, function7, function8, function9, (byte) 0)), 2);
                        }
                        m0i.e(m0iVar, "user-list-sort-menu", null, new gh5(true, 960855580, new uy10(e020Var3, uhlVar, b)), 2);
                        List list2 = e020Var3.e;
                        m0iVar.f(list2.size(), new gmu(new ih10((byte) 7), list2, (byte) 11), new dlp(list2, (byte) 21), new gh5(true, 2039820996, new ez10(list2, z33, e020Var3, context, function20, function21, function22, function6, function23, function14)));
                        m0i.e(m0iVar, "user-list-bottom-spacer", null, cd2.l, 2);
                        return Unit.a;
                    }
                };
                e020Var2 = e020Var;
                wceVar2 = wceVar3;
                wceVar2.R0(function312);
                objO0 = function312;
            }
            wce wceVar6 = wceVar2;
            p45.d(o7lVarN, null, null, j42Var, null, null, false, null, (Function1) objO0, wceVar6, 0, 494);
            wceVar = wceVar6;
            sjiVar = e020Var2.a;
            if (sjiVar.a) {
                z16 = false;
                wceVar.F0(1522597620);
                sao.n(((Boolean) w5xVar.getValue()).booleanValue(), function19, f + fA, null, wceVar, 6 | ((i13 >> 3) & 896), 8);
                wceVar.w(false);
            } else {
                z16 = false;
                wceVar.F0(1522597620);
                sao.n(((Boolean) w5xVar.getValue()).booleanValue(), function19, f + fA, null, wceVar, 6 | ((i13 >> 3) & 896), 8);
                wceVar.w(false);
            }
            tf5Var = e020Var2.i;
            if (tf5Var == null) {
                wceVar.F0(1522861987);
                wceVar.w(z16);
            } else {
                wceVar.F0(1522861988);
                a(tf5Var, fA, function15, function16, wceVar, ((r19 >> 18) & 7168) | 6 | ((i13 << 12) & 57344));
                Unit unit5 = Unit.a;
                wceVar.w(z16);
            }
            wceVar.w(true);
            efiVar2 = efiVar;
            if (efiVar2 == null) {
                wceVar.F0(1052281229);
                wceVar.w(z16);
                function27 = function17;
                o7lVar2 = null;
            } else {
                wceVar.F0(1052281230);
                function27 = function17;
                o7lVar2 = null;
                u8o.n(efiVar2, function27, null, wceVar, i13 & SyslogConstants.LOG_ALERT);
                Unit unit6 = Unit.a;
                wceVar.w(z16);
            }
            iiiVar2 = iiiVar;
            if (iiiVar2 instanceof fii) {
                wceVar.F0(1052550527);
                q2j.i(isg.c0(e020Var2.e), ((fii) iiiVar2).a, function10, function6, function20, null, wceVar, ((r19 >> 6) & 896) | ((i12 << 9) & 7168) | i6);
                function26 = function10;
                wceVar = wceVar;
                wceVar.w(z16);
                function30 = function11;
            } else {
                function26 = function10;
                if (iiiVar2 instanceof hii) {
                    wceVar.F0(1052931765);
                    function30 = function11;
                    ghj.i(function30, function26, o7lVar2, wceVar, ((r19 >> 15) & 14) | ((r19 >> 9) & SyslogConstants.LOG_ALERT));
                    wceVar.w(z16);
                } else {
                    function30 = function11;
                    if (!Intrinsics.f(iiiVar2, gii.a)) {
                        throw yjx.p(wceVar, 311045253, z16);
                    }
                    wceVar.F0(311066482);
                    wceVar.w(z16);
                }
            }
            if (((Boolean) uhlVar.getValue()).booleanValue()) {
                wceVar.F0(1053171178);
                gz10 gz10Var3 = e020Var2.d;
                if ((i10 & 1879048192) == 536870912) {
                    z17 = true;
                } else {
                    z17 = z16;
                }
                objO1 = wceVar.o0();
                if (z17) {
                    function29 = function5;
                    objO1 = new ou(function29, uhlVar, HttpConstants.CR);
                    wceVar.R0(objO1);
                } else {
                    function29 = function5;
                    objO1 = new ou(function29, uhlVar, HttpConstants.CR);
                    wceVar.R0(objO1);
                }
                Function1 function313 = (Function1) objO1;
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new b000(uhlVar, (byte) 17);
                    wceVar.R0(objO2);
                }
                k4q.s(gz10Var3, function313, (Function0) objO2, null, wceVar, 384);
                wceVar.w(z16);
            } else {
                function29 = function5;
                wceVar.F0(1053488308);
                wceVar.w(z16);
            }
            function28 = function18;
            b(e020Var2, function28, wceVar, 8 | i15 | ((i13 >> 3) & SyslogConstants.LOG_ALERT));
        } else {
            iiiVar2 = iiiVar;
            efiVar2 = efiVar;
            e020Var2 = e020Var;
            function26 = function10;
            function27 = function17;
            function28 = function18;
            wceVar = wceVar3;
            function29 = function5;
            function30 = function11;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final Function0 function40 = function28;
            final Function0 function41 = function30;
            final efi efiVar3 = efiVar2;
            final Function0 function42 = function27;
            final e020 e020Var3 = e020Var2;
            final iii iiiVar3 = iiiVar2;
            final Function1 function43 = function29;
            f6sVarE.d = new Function2() { // from class: ty10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iI0 = p45.i0(i | 1);
                    int iI1 = p45.i0(i2);
                    int iI2 = p45.i0(i3);
                    int iI3 = p45.i0(i4);
                    fz10.o(e020Var3, tfgVar, iiiVar3, efiVar3, function0, function1, function2, function3, function4, function43, function6, function7, function8, function9, function26, function41, function12, function13, function14, function15, function16, function42, function40, function19, function20, function21, function22, function23, c6xVar, function24, o7lVar, (rk5) obj2, iI0, iI1, iI2, iI3);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:264:0x036f  */
    /* JADX WARN: Code duplicated, block: B:265:0x0377  */
    /* JADX WARN: Code duplicated, block: B:267:0x037b  */
    /* JADX WARN: Code duplicated, block: B:274:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:278:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:279:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:281:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:283:0x0404  */
    /* JADX WARN: Code duplicated, block: B:284:0x0453  */
    /* JADX WARN: Code duplicated, block: B:286:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:288:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:289:0x050b  */
    public static final void p(final f020 f020Var, final tfg tfgVar, final iii iiiVar, final efi efiVar, final Function0 function0, final Function0 function1, final Function0 function2, final Function0 function3, final Function0 function4, final Function1 function5, final Function1 function6, final Function2 function7, final Function2 function8, final Function2 function9, final Function0 function10, final Function0 function11, final Function0 function12, final Function0 function13, final Function1 function14, final Function0 function15, final Function0 function16, final Function0 function17, final Function0 function18, final Function0 function19, final Function0 function20, final Function1 function21, final Function0 function22, final Function1 function23, final Function1 function24, final Function1 function25, final c6x c6xVar, o7l o7lVar, Function0 function26, boolean z, rk5 rk5Var, final int i, final int i2, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        final o7l o7lVar2;
        final Function0 function27;
        final boolean z2;
        int i8;
        Function0 function28;
        o7l o7lVar3;
        boolean z3;
        boolean z4;
        int i9;
        d020 d020Var;
        l220 l220Var;
        o7l o7lVar4;
        int i10;
        int i11;
        e020 e020Var;
        f020Var.getClass();
        tfgVar.getClass();
        iiiVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        function6.getClass();
        function7.getClass();
        function8.getClass();
        function9.getClass();
        function10.getClass();
        function11.getClass();
        function12.getClass();
        function13.getClass();
        function14.getClass();
        function15.getClass();
        function16.getClass();
        function17.getClass();
        function18.getClass();
        function19.getClass();
        function20.getClass();
        function21.getClass();
        function22.getClass();
        function23.getClass();
        function24.getClass();
        function25.getClass();
        c6xVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2021593018);
        int i12 = ((i & 8) == 0 ? wceVar.h(f020Var) : wceVar.j(f020Var) ? 4 : 2) | i | (wceVar.h(tfgVar) ? 32 : 16);
        if ((i & 384) == 0) {
            i12 |= wceVar.h(iiiVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i12 |= wceVar.h(efiVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i12 |= wceVar.j(function0) ? 16384 : 8192;
        }
        int i13 = i & 196608;
        int i14 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        if (i13 == 0) {
            i12 |= wceVar.j(function1) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i12 |= wceVar.j(function2) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i12 |= wceVar.j(function3) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i12 |= wceVar.j(function4) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i12 |= wceVar.j(function5) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i5 = i2 | (wceVar.j(function6) ? 4 : 2);
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= wceVar.j(function7) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= wceVar.j(function8) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= wceVar.j(function9) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= wceVar.j(function10) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i5 |= wceVar.j(function11) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i5 |= wceVar.j(function12) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i5 |= wceVar.j(function13) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i5 |= wceVar.j(function14) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i5 |= wceVar.j(function15) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i6 = i3 | (wceVar.j(function16) ? 4 : 2);
        } else {
            i6 = i3;
        }
        if ((i3 & 48) == 0) {
            i6 |= wceVar.j(function17) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i6 |= wceVar.j(function18) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i6 |= wceVar.j(function19) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i6 |= wceVar.j(function20) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            if (wceVar.j(function21)) {
                i14 = 131072;
            }
            i6 |= i14;
        }
        if ((i3 & 1572864) == 0) {
            i6 |= wceVar.j(function22) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i6 |= wceVar.j(function23) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i6 |= wceVar.j(function24) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i6 |= wceVar.j(function25) ? 536870912 : 268435456;
        }
        int i15 = i6;
        int i16 = (wceVar.h(c6xVar) ? 4 : 2) | 48 | (((i4 & 2) == 0 && wceVar.j(function26)) ? 256 : 128);
        int i17 = i4 & 4;
        if (i17 != 0) {
            i7 = i16 | 3072;
        } else {
            i7 = i16 | (wceVar.i(z) ? 2048 : 1024);
        }
        if (wceVar.t0(i12 & 1, ((i12 & 306783379) == 306783378 && (i5 & 306783379) == 306783378 && (i15 & 306783379) == 306783378 && (i7 & 1171) == 1170) ? false : true)) {
            wceVar.y0();
            if ((i & 1) == 0 || wceVar.R()) {
                if ((i4 & 2) != 0) {
                    i8 = i7 & (-897);
                    function28 = function2;
                } else {
                    i8 = i7;
                    function28 = function26;
                }
                function27 = function28;
                o7lVar3 = l7l.b;
                if (i17 != 0) {
                    z3 = true;
                }
                wceVar.x();
                if (f020Var instanceof d020) {
                    d020Var = (d020) f020Var;
                    z4 = z3;
                    i9 = i8;
                } else {
                    if (f020Var instanceof e020) {
                        e020 e020Var2 = (e020) f020Var;
                        l220Var = e020Var2.a.e;
                        z4 = z3;
                        i9 = i8;
                        if ((l220Var != null || !l220.c(l220Var.a)) && !z4) {
                        }
                    } else {
                        z4 = z3;
                        i9 = i8;
                    }
                    d020Var = null;
                }
                if (d020Var != null) {
                    wceVar.F0(1248710683);
                    int i18 = i12 >> 9;
                    o7lVar4 = o7lVar3;
                    z7j.t(d020Var, function0, function1, function2, function3, function4, function18, o7lVar4, wceVar, ((i15 << 12) & 3670016) | (i18 & 458752) | (i18 & SyslogConstants.LOG_ALERT) | 8 | (i18 & 896) | (i18 & 7168) | (57344 & i18) | 12582912, 0);
                    wceVar.w(false);
                } else {
                    o7lVar4 = o7lVar3;
                    if (f020Var instanceof e020) {
                        wceVar.F0(1249327955);
                        i11 = i12;
                        e020Var = (e020) f020Var;
                        if (e020Var.e.isEmpty()) {
                            wceVar.F0(1249326684);
                            int i19 = (i11 & 14) | 8;
                            int i20 = i11 >> 9;
                            int i21 = i15 << 15;
                            c(e020Var, function0, function1, function2, function3, function4, function5, function18, function19, c6xVar, function27, o7lVar4, wceVar, (i21 & 234881024) | (458752 & i20) | (57344 & i20) | i19 | (i20 & SyslogConstants.LOG_ALERT) | (i20 & 896) | (i20 & 7168) | (i20 & 3670016) | (i21 & 29360128) | ((i9 << 27) & 1879048192), ((i9 >> 6) & 14) | 48);
                            o7lVar4 = o7lVar4;
                            wceVar = wceVar;
                            wceVar.w(false);
                        } else {
                            wceVar.F0(1250175774);
                            int i22 = i15 >> 9;
                            o(e020Var, tfgVar, iiiVar, efiVar, function0, function1, function2, function3, function4, function5, function6, function7, function8, function9, function10, function11, function12, function13, function14, function15, function16, function17, function18, function22, function23, function24, function25, function21, c6xVar, function27, o7lVar4, wceVar, (i11 & 14) | 8 | (i11 & SyslogConstants.LOG_ALERT) | (i11 & 896) | (i11 & 7168) | (i11 & 57344) | (i11 & 458752) | (i11 & 3670016) | (i11 & 29360128) | (i11 & 234881024) | (i11 & 1879048192), i5 & 2147483646, ((i15 << 6) & 29360128) | (458752 & i22) | (i15 & 1022) | (i22 & 7168) | (57344 & i22) | (i22 & 3670016) | ((i9 << 24) & 234881024) | ((i9 << 21) & 1879048192), 6);
                            o7lVar4 = o7lVar4;
                            wceVar = wceVar;
                            wceVar.w(false);
                        }
                        wceVar.w(false);
                    } else {
                        i10 = i12;
                        if (f020Var instanceof c020) {
                            wceVar.F0(1252177506);
                            s7j.y((c020) f020Var, function20, function18, o7lVar4, wceVar, (i15 & 896) | (i10 & 14) | 8 | ((i15 >> 9) & SyslogConstants.LOG_ALERT) | 3072);
                            wceVar.w(false);
                        } else {
                            wceVar.F0(1252435240);
                            wceVar.w(false);
                        }
                    }
                }
                z2 = z4;
                o7lVar2 = o7lVar4;
            } else {
                wceVar.w0();
                if ((i4 & 2) != 0) {
                    i7 &= -897;
                }
                o7lVar3 = o7lVar;
                function27 = function26;
                i8 = i7;
            }
            z3 = z;
            wceVar.x();
            if (f020Var instanceof d020) {
                d020Var = (d020) f020Var;
                z4 = z3;
                i9 = i8;
            } else {
                if (f020Var instanceof e020) {
                    e020 e020Var3 = (e020) f020Var;
                    l220Var = e020Var3.a.e;
                    z4 = z3;
                    i9 = i8;
                    d020Var = l220Var != null ? new d020(e020Var3.a, e020Var3.f, e020Var3.g) : new d020(e020Var3.a, e020Var3.f, e020Var3.g);
                } else {
                    z4 = z3;
                    i9 = i8;
                }
                d020Var = null;
            }
            if (d020Var != null) {
                wceVar.F0(1248710683);
                int i110 = i12 >> 9;
                o7lVar4 = o7lVar3;
                z7j.t(d020Var, function0, function1, function2, function3, function4, function18, o7lVar4, wceVar, ((i15 << 12) & 3670016) | (i110 & 458752) | (i110 & SyslogConstants.LOG_ALERT) | 8 | (i110 & 896) | (i110 & 7168) | (57344 & i110) | 12582912, 0);
                wceVar.w(false);
            } else {
                o7lVar4 = o7lVar3;
                if (f020Var instanceof e020) {
                    wceVar.F0(1249327955);
                    i11 = i12;
                    e020Var = (e020) f020Var;
                    if (e020Var.e.isEmpty()) {
                        wceVar.F0(1249326684);
                        int i111 = (i11 & 14) | 8;
                        int i23 = i11 >> 9;
                        int i24 = i15 << 15;
                        c(e020Var, function0, function1, function2, function3, function4, function5, function18, function19, c6xVar, function27, o7lVar4, wceVar, (i24 & 234881024) | (458752 & i23) | (57344 & i23) | i111 | (i23 & SyslogConstants.LOG_ALERT) | (i23 & 896) | (i23 & 7168) | (i23 & 3670016) | (i24 & 29360128) | ((i9 << 27) & 1879048192), ((i9 >> 6) & 14) | 48);
                        o7lVar4 = o7lVar4;
                        wceVar = wceVar;
                        wceVar.w(false);
                    } else {
                        wceVar.F0(1250175774);
                        int i25 = i15 >> 9;
                        o(e020Var, tfgVar, iiiVar, efiVar, function0, function1, function2, function3, function4, function5, function6, function7, function8, function9, function10, function11, function12, function13, function14, function15, function16, function17, function18, function22, function23, function24, function25, function21, c6xVar, function27, o7lVar4, wceVar, (i11 & 14) | 8 | (i11 & SyslogConstants.LOG_ALERT) | (i11 & 896) | (i11 & 7168) | (i11 & 57344) | (i11 & 458752) | (i11 & 3670016) | (i11 & 29360128) | (i11 & 234881024) | (i11 & 1879048192), i5 & 2147483646, ((i15 << 6) & 29360128) | (458752 & i25) | (i15 & 1022) | (i25 & 7168) | (57344 & i25) | (i25 & 3670016) | ((i9 << 24) & 234881024) | ((i9 << 21) & 1879048192), 6);
                        o7lVar4 = o7lVar4;
                        wceVar = wceVar;
                        wceVar.w(false);
                    }
                    wceVar.w(false);
                } else {
                    i10 = i12;
                    if (f020Var instanceof c020) {
                        wceVar.F0(1252177506);
                        s7j.y((c020) f020Var, function20, function18, o7lVar4, wceVar, (i15 & 896) | (i10 & 14) | 8 | ((i15 >> 9) & SyslogConstants.LOG_ALERT) | 3072);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(1252435240);
                        wceVar.w(false);
                    }
                }
            }
            z2 = z4;
            o7lVar2 = o7lVar4;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            function27 = function26;
            z2 = z;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: cz10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i | 1);
                    int iI1 = p45.i0(i2);
                    int iI2 = p45.i0(i3);
                    fz10.p(f020Var, tfgVar, iiiVar, efiVar, function0, function1, function2, function3, function4, function5, function6, function7, function8, function9, function10, function11, function12, function13, function14, function15, function16, function17, function18, function19, function20, function21, function22, function23, function24, function25, c6xVar, o7lVar2, function27, z2, (rk5) obj, iI0, iI1, iI2, i4);
                    return Unit.a;
                }
            };
        }
    }

    public static final void q(gz10 gz10Var, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-163057870);
        if ((i & 6) == 0) {
            i2 = (wceVar.f(gz10Var.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarX = phw.x(l7lVar, 3);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarX);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            o7l o7lVarI = hzg.i(fk3.a.a(l7lVar, jy9.f), pwt.b(y29.m));
            mx8 mx8Var = zfx.a;
            o7l o7lVarC = androidx.compose.foundation.b.c(yg8.n(o7lVarI, ry8.d.d(wceVar), bb20.k), false, uq50.d0(wceVar, R.string.list_sort_dropdown_click_label), new put(6), function0, 9);
            zfx.b.getClass();
            float f = y29.D;
            float f2 = y29.C;
            o7l o7lVarI0 = ut3.I0(o7lVarC, f, f2, f2, f2);
            idu iduVarA = hdu.a(new j42(y29.A, true, new b31((byte) 25)), jy9.m, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarI0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            o7lVar2 = l7lVar;
            vlf.u.J(new bpy(gz10Var.getLabelResId()), null, null, l29.d, viy.Size100, 0, 0, null, null, null, wceVar, 24576, 998);
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            wceVar = wceVar;
            ofjVar.o(bx8.x, null, null, m8g.ExtraSmall, null, wceVar, 3120, 20);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wy10(gz10Var, function0, o7lVar2, i);
        }
    }

    public static final String r(zrj zrjVar, Context context) {
        String str = zrjVar.c;
        long j = zrjVar.a;
        if (str != null) {
            return str;
        }
        if (zrjVar.b > 0) {
            ri1.a.getClass();
            return new oeg(ri1.a(context), d6e.j(j, "maps/", "/profile_photo"), beg.c, new sdg(2), null, false, null, false, false, null, null, null, null, null, new ydg(414, 200), 32752).p;
        }
        if (j <= 0) {
            return null;
        }
        ri1.a.getClass();
        return nie.z(j, ri1.a(context), z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="), null).b;
    }
}
