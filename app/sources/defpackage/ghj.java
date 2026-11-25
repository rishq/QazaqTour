package defpackage;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localmunity.feed.singlepost.SingleCommunityFeedPostActivity;
import com.mapbox.maps.LayerPosition;
import com.mapbox.maps.MapView;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ghj {
    public static final /* synthetic */ int a = 0;
    public static final /* synthetic */ int b = 0;

    public static final void A(Function0 function0, Function0 function1, Function0 function2, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-396915810);
        if ((i & 6) == 0) {
            i2 = (wceVar2.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function2) ? 256 : 128;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            wceVar = wceVar2;
            ss4.i.a(new bpy(R.string.navigator_take_me_there_too_far_title), new tb60(new bpy(R.string.navigator_take_me_there_too_far_pick_another_point), function0), new tb60(new bpy(R.string.navigator_take_me_there_too_far_build_custom_route), function1), null, null, new bpy(R.string.navigator_take_me_there_too_far_description), hvo.e, function2, null, null, wceVar, 1572864 | ((i2 << 15) & 29360128), 0, 792);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gi7(function0, function1, function2, i, (byte) 9);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void B(int i, rk5 rk5Var, o7l o7lVar, cpy cpyVar, cpy cpyVar2) {
        boolean z;
        l7l l7lVar;
        vlf vlfVar = vlf.u;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(948220774);
        int i2 = i | (wceVar.h(cpyVar) ? 4 : 2) | (wceVar.h(cpyVar2) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            x05 x05VarA = v05.a(al6.f, jy9.p, wceVar, 54);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            m8g m8gVar = m8g.Large;
            l7l l7lVar2 = l7l.b;
            hj30.a(m8gVar, ut3.J0(l7lVar2, 0.0f, 0.0f, 0.0f, 24.0f, 7), wceVar, 54);
            if (cpyVar == null) {
                wceVar.F0(-226745774);
                wceVar.w(false);
                z = false;
                l7lVar = l7lVar2;
            } else {
                wceVar.F0(-226745773);
                int i3 = (i2 & 14) | 113270784;
                z = false;
                l7lVar = l7lVar2;
                vlfVar.y(cpyVar, null, new uhy(3), null, riy.Size400, null, null, 2, 3, null, wceVar, i3, 0, 618);
                wceVar.w(false);
            }
            if (cpyVar == null || cpyVar2 == null) {
                wceVar.F0(-226353902);
                wceVar.w(z);
            } else {
                wceVar.F0(-226416367);
                e78.d(wceVar, phw.g(l7lVar, 12.0f));
                wceVar.w(z);
            }
            if (cpyVar2 == null) {
                wceVar.F0(-226324329);
                wceVar.w(z);
            } else {
                wceVar.F0(-226324328);
                vlfVar.I(cpyVar2, null, new uhy(3), null, uiy.Size200, 0, 0, null, null, null, wceVar, ((i2 >> 3) & 14) | 24576, 0, 1002);
                wceVar.w(z);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cj(cpyVar, cpyVar2, o7lVar, i, (byte) 1);
        }
    }

    public static final void C(gv00 gv00Var, boolean z, Set set, Map map, Set set2, qt00 qt00Var, Function1 function1, Function1 function2, Function1 function3, rk5 rk5Var, int i) {
        gv00 gv00Var2;
        int i2;
        Function1 function4;
        Function1 function5;
        Function1 function6;
        l7l l7lVar;
        qt00 qt00Var2;
        pk5 pk5Var;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1813699065);
        if ((i & 6) == 0) {
            gv00Var2 = gv00Var;
            i2 = (wceVar.h(gv00Var2) ? 4 : 2) | i;
        } else {
            gv00Var2 = gv00Var;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? wceVar.h(set) : wceVar.j(set) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? wceVar.h(map) : wceVar.j(map) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? wceVar.h(set2) : wceVar.j(set2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= (i & 262144) == 0 ? wceVar.h(qt00Var) : wceVar.j(qt00Var) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            function4 = function1;
            i2 |= wceVar.j(function4) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        } else {
            function4 = function1;
        }
        if ((12582912 & i) == 0) {
            function5 = function2;
            i2 |= wceVar.j(function5) ? 8388608 : 4194304;
        } else {
            function5 = function2;
        }
        if ((100663296 & i) == 0) {
            function6 = function3;
            i2 |= wceVar.j(function6) ? 67108864 : 33554432;
        } else {
            function6 = function3;
        }
        int i3 = i2;
        boolean z2 = true;
        if (wceVar.t0(i3 & 1, (38347923 & i3) != 38347922)) {
            zfx.b.getClass();
            float f = y29.I;
            l7l l7lVar2 = l7l.b;
            int i4 = i3 >> 3;
            fv00.a(gv00Var2, ut3.J0(l7lVar2, 0.0f, 0.0f, 0.0f, f, 7), set, map, set2, function4, function5, function6, wceVar, (65422 & i3) | (i4 & 458752) | (i4 & 3670016) | (i4 & 29360128));
            if (z) {
                wceVar.F0(1221264587);
                int i5 = i3 & 458752;
                boolean z3 = i5 == 131072 || ((i3 & 262144) != 0 && wceVar.j(qt00Var));
                Object objO0 = wceVar.o0();
                pk5 pk5Var2 = qk5.a;
                if (z3 || objO0 == pk5Var2) {
                    qt00Var2 = qt00Var;
                    pk5Var = pk5Var2;
                    nu00 nu00Var = new nu00(1, qt00Var2, qt00.class, "onFeedbackThumbClick", "onFeedbackThumbClick(Z)V", 0, (byte) 8);
                    wceVar.R0(nu00Var);
                    objO0 = nu00Var;
                } else {
                    qt00Var2 = qt00Var;
                    pk5Var = pk5Var2;
                }
                dfh dfhVar = (dfh) objO0;
                if (i5 != 131072 && ((i3 & 262144) == 0 || !wceVar.j(qt00Var2))) {
                    z2 = false;
                }
                Object objO1 = wceVar.o0();
                if (z2 || objO1 == pk5Var) {
                    objO1 = new ou00(0, qt00Var2, qt00.class, "onFeedbackCardDismiss", "onFeedbackCardDismiss()V", 0, (byte) 14);
                    wceVar.R0(objO1);
                }
                l7lVar = l7lVar2;
                egj.P(0, wceVar, ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, f, 7), (Function0) ((dfh) objO1), (Function1) dfhVar);
                wceVar.w(false);
            } else {
                l7lVar = l7lVar2;
                wceVar.F0(1221514633);
                wceVar.w(false);
            }
            jy9.t.D(ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, f, 7), null, 0.0f, wceVar, 0, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mp3(gv00Var, z, set, map, set2, qt00Var, function1, function2, function3, i);
        }
    }

    public static final void D(dv00 dv00Var, Set set, Map map, Set set2, vt00 vt00Var, qt00 qt00Var, Function1 function1, Function1 function2, Function1 function3, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        dv00Var.getClass();
        set.getClass();
        map.getClass();
        set2.getClass();
        vt00Var.getClass();
        qt00Var.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1576698002);
        Map map2 = map;
        Set set3 = set2;
        qt00 qt00Var2 = qt00Var;
        Function1 function4 = function1;
        Function1 function5 = function2;
        Function1 function6 = function3;
        int i2 = i | (wceVar2.h(dv00Var) ? 4 : 2) | (wceVar2.h(set) ? 32 : 16) | (wceVar2.h(map2) ? 256 : 128) | (wceVar2.h(set3) ? 2048 : 1024) | (wceVar2.h(vt00Var) ? 16384 : 8192) | (wceVar2.h(qt00Var2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.j(function4) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.j(function5) ? 8388608 : 4194304) | (wceVar2.j(function6) ? 67108864 : 33554432) | (wceVar2.h(o7lVar) ? 536870912 : 268435456);
        if (wceVar2.t0(i2 & 1, (306783379 & i2) != 306783378)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            wceVar2.F0(1112798180);
            tfg tfgVar = dv00Var.d;
            tfg tfgVar2 = dv00Var.e;
            int i3 = 0;
            for (Object obj : tfgVar.b) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    iz4.p();
                    throw null;
                }
                gv00 gv00Var = (gv00) obj;
                wceVar2.A0(841861584, Integer.valueOf(gv00Var.a));
                wce wceVar3 = wceVar2;
                C(gv00Var, i3 == 0 && vt00Var.equals(rt00.a), set, map2, set3, qt00Var2, function4, function5, function6, wceVar3, ((i2 << 3) & 65408) | (i2 & 458752) | (i2 & 3670016) | (i2 & 29360128) | (i2 & 234881024));
                wceVar3.w(false);
                map2 = map;
                set3 = set2;
                function4 = function1;
                function5 = function2;
                function6 = function3;
                wceVar2 = wceVar3;
                i3 = i4;
                qt00Var2 = qt00Var;
            }
            wceVar = wceVar2;
            wceVar.w(false);
            if (tfgVar2.b.isEmpty()) {
                wceVar.F0(137903098);
                wceVar.w(false);
            } else {
                wceVar.F0(137725313);
                zfx.b.getClass();
                shj.I(tfgVar2, ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, y29.I, 7), wceVar, 0);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xi7(dv00Var, set, map, set2, vt00Var, qt00Var, function1, function2, function3, o7lVar, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:183:0x029b  */
    /* JADX WARN: Code duplicated, block: B:189:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:192:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:198:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:201:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:202:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:205:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:211:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:214:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:215:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:218:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:219:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:222:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:223:0x0300  */
    /* JADX WARN: Code duplicated, block: B:226:0x0308  */
    /* JADX WARN: Code duplicated, block: B:228:0x030c  */
    public static final void E(final dv00 dv00Var, final oiu oiuVar, final boolean z, final Set set, final Map map, final Set set2, final vt00 vt00Var, final qt00 qt00Var, final boolean z2, final Function0 function0, final Function0 function1, final Function0 function2, final Function0 function3, final Function1 function4, final Function1 function5, final Function1 function6, final Function1 function7, final o7l o7lVar, rk5 rk5Var, final int i, final int i2) {
        int i3;
        boolean z3;
        int i4;
        wce wceVar;
        Set set3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        Object objO0;
        wce wceVar2;
        boolean z13;
        dv00Var.getClass();
        set.getClass();
        map.getClass();
        set2.getClass();
        vt00Var.getClass();
        qt00Var.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        function6.getClass();
        function7.getClass();
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(477338681);
        if ((i & 6) == 0) {
            i3 = (wceVar3.h(dv00Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar3.h(oiuVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            z3 = z;
            i3 |= wceVar3.i(z3) ? 256 : 128;
        } else {
            z3 = z;
        }
        if ((i & 3072) == 0) {
            i3 |= (i & 4096) == 0 ? wceVar3.h(set) : wceVar3.j(set) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= (i & 32768) == 0 ? wceVar3.h(map) : wceVar3.j(map) ? 16384 : 8192;
        }
        int i5 = i & 196608;
        int i6 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        if (i5 == 0) {
            i3 |= (i & 262144) == 0 ? wceVar3.h(set2) : wceVar3.j(set2) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= wceVar3.h(vt00Var) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= (i & 16777216) == 0 ? wceVar3.h(qt00Var) : wceVar3.j(qt00Var) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= wceVar3.i(z2) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= wceVar3.j(function0) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (wceVar3.j(function1) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar3.j(function2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar3.j(function3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar3.j(function4) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= wceVar3.j(function5) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            if (wceVar3.j(function6)) {
                i6 = 131072;
            }
            i4 |= i6;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= wceVar3.j(function7) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= wceVar3.h(o7lVar) ? 8388608 : 4194304;
        }
        if (wceVar3.t0(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 4793491) == 4793490) ? false : true)) {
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
            o7l o7lVarD2 = phw.d(l7l.b, 1.0f);
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(o7lVarD2, y29.G, 0.0f, 2);
            boolean z14 = ((i3 & 14) == 4) | ((i3 & 896) == 256) | ((i4 & 14) == 4) | ((i4 & SyslogConstants.LOG_ALERT) == 32);
            if ((i3 & 7168) != 2048) {
                if ((i3 & 4096) != 0) {
                    set3 = set;
                    if (wceVar3.j(set3)) {
                    }
                    boolean z15 = z14 | z4;
                    if ((i3 & 57344) != 16384 || ((i3 & 32768) != 0 && wceVar3.j(map))) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z16 = z15 | z5;
                    if ((i3 & 458752) != 131072 || ((i3 & 262144) != 0 && wceVar3.j(set2))) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean z17 = z16 | z6;
                    if ((i3 & 3670016) == 1048576) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z18 = z17 | z7;
                    if ((i3 & 29360128) != 8388608 || ((i3 & 16777216) != 0 && wceVar3.j(qt00Var))) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z19 = z18 | z8;
                    if ((i4 & 57344) == 16384) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z20 = z19 | z9;
                    if ((i4 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z21 = z20 | z10;
                    if ((i4 & 3670016) == 1048576) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z21 | z11;
                    objO0 = wceVar3.o0();
                    if (!z12 || objO0 == qk5.a) {
                        wceVar2 = wceVar3;
                        z13 = true;
                        kv00 kv00Var = new kv00(dv00Var, set3, map, set2, vt00Var, qt00Var, function5, function6, function7, z3, function1, function2);
                        wceVar2.R0(kv00Var);
                        objO0 = kv00Var;
                    } else {
                        wceVar2 = wceVar3;
                        z13 = true;
                    }
                    wce wceVar4 = wceVar2;
                    p45.d(o7lVarH0, null, null, null, null, null, false, null, (Function1) objO0, wceVar4, 0, 510);
                    wceVar = wceVar4;
                    int i7 = i3 >> 12;
                    int i8 = (i3 & SyslogConstants.LOG_ALERT) | 6 | (i7 & 896) | (i7 & 7168) | (i7 & 57344) | (i7 & 458752);
                    int i9 = i4 << 12;
                    chj.A(oiuVar, vt00Var, qt00Var, z2, function0, function3, function4, wceVar, i8 | (i9 & 3670016) | (i9 & 29360128));
                    wceVar.w(z13);
                } else {
                    set3 = set;
                }
                z4 = false;
                boolean z110 = z14 | z4;
                if ((i3 & 57344) != 16384) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                boolean z111 = z110 | z5;
                if ((i3 & 458752) != 131072) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                boolean z112 = z111 | z6;
                if ((i3 & 3670016) == 1048576) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z113 = z112 | z7;
                if ((i3 & 29360128) != 8388608) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                boolean z114 = z113 | z8;
                if ((i4 & 57344) == 16384) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z22 = z114 | z9;
                if ((i4 & 458752) == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z23 = z22 | z10;
                if ((i4 & 3670016) == 1048576) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z23 | z11;
                objO0 = wceVar3.o0();
                if (z12) {
                    wceVar2 = wceVar3;
                    z13 = true;
                    kv00 kv00Var2 = new kv00(dv00Var, set3, map, set2, vt00Var, qt00Var, function5, function6, function7, z3, function1, function2);
                    wceVar2.R0(kv00Var2);
                    objO0 = kv00Var2;
                } else {
                    wceVar2 = wceVar3;
                    z13 = true;
                    kv00 kv00Var3 = new kv00(dv00Var, set3, map, set2, vt00Var, qt00Var, function5, function6, function7, z3, function1, function2);
                    wceVar2.R0(kv00Var3);
                    objO0 = kv00Var3;
                }
                wce wceVar5 = wceVar2;
                p45.d(o7lVarH0, null, null, null, null, null, false, null, (Function1) objO0, wceVar5, 0, 510);
                wceVar = wceVar5;
                int i10 = i3 >> 12;
                int i11 = (i3 & SyslogConstants.LOG_ALERT) | 6 | (i10 & 896) | (i10 & 7168) | (i10 & 57344) | (i10 & 458752);
                int i12 = i4 << 12;
                chj.A(oiuVar, vt00Var, qt00Var, z2, function0, function3, function4, wceVar, i11 | (i12 & 3670016) | (i12 & 29360128));
                wceVar.w(z13);
            } else {
                set3 = set;
            }
            z4 = true;
            boolean z115 = z14 | z4;
            if ((i3 & 57344) != 16384) {
                z5 = true;
            } else {
                z5 = true;
            }
            boolean z116 = z115 | z5;
            if ((i3 & 458752) != 131072) {
                z6 = true;
            } else {
                z6 = true;
            }
            boolean z117 = z116 | z6;
            if ((i3 & 3670016) == 1048576) {
                z7 = true;
            } else {
                z7 = false;
            }
            boolean z118 = z117 | z7;
            if ((i3 & 29360128) != 8388608) {
                z8 = true;
            } else {
                z8 = true;
            }
            boolean z119 = z118 | z8;
            if ((i4 & 57344) == 16384) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean z24 = z119 | z9;
            if ((i4 & 458752) == 131072) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z25 = z24 | z10;
            if ((i4 & 3670016) == 1048576) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = z25 | z11;
            objO0 = wceVar3.o0();
            if (z12) {
                wceVar2 = wceVar3;
                z13 = true;
                kv00 kv00Var4 = new kv00(dv00Var, set3, map, set2, vt00Var, qt00Var, function5, function6, function7, z3, function1, function2);
                wceVar2.R0(kv00Var4);
                objO0 = kv00Var4;
            } else {
                wceVar2 = wceVar3;
                z13 = true;
                kv00 kv00Var5 = new kv00(dv00Var, set3, map, set2, vt00Var, qt00Var, function5, function6, function7, z3, function1, function2);
                wceVar2.R0(kv00Var5);
                objO0 = kv00Var5;
            }
            wce wceVar6 = wceVar2;
            p45.d(o7lVarH0, null, null, null, null, null, false, null, (Function1) objO0, wceVar6, 0, 510);
            wceVar = wceVar6;
            int i13 = i3 >> 12;
            int i14 = (i3 & SyslogConstants.LOG_ALERT) | 6 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752);
            int i15 = i4 << 12;
            chj.A(oiuVar, vt00Var, qt00Var, z2, function0, function3, function4, wceVar, i14 | (i15 & 3670016) | (i15 & 29360128));
            wceVar.w(z13);
        } else {
            wceVar = wceVar3;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: mv00
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i | 1);
                    int iI1 = p45.i0(i2);
                    ghj.E(dv00Var, oiuVar, z, set, map, set2, vt00Var, qt00Var, z2, function0, function1, function2, function3, function4, function5, function6, function7, o7lVar, (rk5) obj, iI0, iI1);
                    return Unit.a;
                }
            };
        }
    }

    public static final void F(fdi fdiVar, Function0 function0, rk5 rk5Var, int i) {
        fdiVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1296152706);
        int i2 = i | (wceVar.h(fdiVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            float fW = yg8.w(wceVar, R.dimen.space_200);
            float fW2 = yg8.w(wceVar, R.dimen.space_300);
            l7l l7lVar = l7l.b;
            o7l o7lVarG0 = ut3.G0(l7lVar, fW2, fW);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG0);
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
            vlf.u.y(new apy(fdiVar.a), null, null, null, riy.Size200, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            wceVar = wceVar;
            egc.p.k(new apy(fdiVar.b), siy.Size200, l7lVar, null, null, null, null, null, false, function0, 0, 0, wceVar, ((i2 << 24) & 1879048192) | 432, 0, 3576);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kjy(fdiVar, function0, i, (byte) 26);
        }
    }

    public static lf00 G(float f, boolean z) {
        kf00 kf00Var;
        jf00 jf00Var;
        if (z) {
            List list = sf00.a;
            ArrayList arrayListH = s2l.H(list, f);
            List list2 = sf00.b;
            ArrayList arrayListH2 = s2l.H(list2, f);
            rf00 rf00Var = sf00.c;
            vg00 vg00Var = new vg00(2131232775, arrayListH, arrayListH2, s2l.G(rf00Var, f));
            ch00 ch00Var = new ch00(2131232776, s2l.H(list, f), s2l.H(list2, f), s2l.G(rf00Var, f));
            List list3 = tf00.a;
            ArrayList arrayListH3 = s2l.H(list3, f);
            List list4 = tf00.b;
            ArrayList arrayListH4 = s2l.H(list4, f);
            rf00 rf00Var2 = tf00.c;
            kf00Var = new kf00(vg00Var, new xg00(2131232777, s2l.H(list, f), s2l.H(list2, f), s2l.G(rf00Var, f)), ch00Var, new ng00(2131232769, arrayListH3, arrayListH4, s2l.G(rf00Var2, f)), new pg00(2131232767, s2l.H(list3, f), s2l.H(list4, f), s2l.G(rf00Var2, f)), new rg00(2131232774, s2l.H(list3, f), s2l.H(list4, f), s2l.G(rf00Var2, f)), new tg00(2131232772, s2l.H(list3, f), s2l.H(list4, f), s2l.G(rf00Var2, f)), new yg00(2131232782, s2l.H(list3, f), s2l.H(list4, f), s2l.G(rf00Var2, f)), new ah00(2131232780, s2l.H(list3, f), s2l.H(list4, f), s2l.G(rf00Var2, f)), new qg00(2131232768, s2l.H(list3, f), s2l.H(list4, f), s2l.G(rf00Var2, f)), new ug00(2131232773, s2l.H(list3, f), s2l.H(list4, f), s2l.G(rf00Var2, f)), new bh00(2131232781, s2l.H(list3, f), s2l.H(list4, f), s2l.G(rf00Var2, f)), new wg00(), new og00(), new sg00(), new zg00(), new dh00());
        } else {
            y9a y9aVar = y9a.b;
            kf00Var = new kf00(new vg00(R.drawable.map_pin_trail_route_round_default, y9aVar, y9aVar, null), new xg00(R.drawable.map_pin_trail_route_round_default, y9aVar, y9aVar, null), new ch00(R.drawable.map_pin_trail_route_round_selected, y9aVar, y9aVar, null), new ng00(R.drawable.trail_pin_closed_default, y9aVar, y9aVar, null), new pg00(R.drawable.trail_pin_closed_selected, y9aVar, y9aVar, null), new rg00(R.drawable.trail_pin_completed_default, y9aVar, y9aVar, null), new tg00(R.drawable.trail_pin_completed_selected, y9aVar, y9aVar, null), new yg00(R.drawable.trail_pin_saved_default, y9aVar, y9aVar, null), new ah00(R.drawable.trail_pin_saved_selected, y9aVar, y9aVar, null), new qg00(R.drawable.trail_pin_closed_default, y9aVar, y9aVar, null), new ug00(R.drawable.trail_pin_completed_default, y9aVar, y9aVar, null), new bh00(R.drawable.trail_pin_saved_default, y9aVar, y9aVar, null), new wg00(), new og00(), new sg00(), new zg00(), new dh00());
        }
        Double dValueOf = Double.valueOf(0.0d);
        if (z) {
            List list5 = sf00.a;
            ArrayList arrayListH5 = s2l.H(list5, f);
            List list6 = sf00.b;
            ArrayList arrayListH6 = s2l.H(list6, f);
            rf00 rf00Var3 = sf00.c;
            dg00 dg00Var = new dg00(2131232775, arrayListH5, arrayListH6, s2l.G(rf00Var3, f));
            kg00 kg00Var = new kg00(2131232776, s2l.H(list5, f), s2l.H(list6, f), s2l.G(rf00Var3, f));
            List list7 = tf00.a;
            ArrayList arrayListH7 = s2l.H(list7, f);
            List list8 = tf00.b;
            ArrayList arrayListH8 = s2l.H(list8, f);
            rf00 rf00Var4 = tf00.c;
            jf00Var = new jf00(dg00Var, new gg00(2131232782, arrayListH7, arrayListH8, s2l.G(rf00Var4, f)), new ig00(2131232780, s2l.H(list7, f), s2l.H(list8, f), s2l.G(rf00Var4, f)), new zf00(2131232774, s2l.H(list7, f), s2l.H(list8, f), s2l.G(rf00Var4, f)), new bg00(2131232772, s2l.H(list7, f), s2l.H(list8, f), s2l.G(rf00Var4, f)), new vf00(2131232769, s2l.H(list7, f), s2l.H(list8, f), s2l.G(rf00Var4, f)), new xf00(2131232767, s2l.H(list7, f), s2l.H(list8, f), s2l.G(rf00Var4, f)), kg00Var, new fg00(2131232777, s2l.H(list5, f), s2l.H(list6, f), s2l.G(rf00Var3, f)), new yf00(2131232768, s2l.H(list7, f), s2l.H(list8, f), s2l.G(rf00Var4, f)), new cg00(2131232773, s2l.H(list7, f), s2l.H(list8, f), s2l.G(rf00Var4, f)), new jg00(2131232781, s2l.H(list7, f), s2l.H(list8, f), s2l.G(rf00Var4, f)), new eg00(), new wf00(), new ag00(), new hg00(), new lg00(), iz4.j(dValueOf, dValueOf));
        } else {
            y9a y9aVar2 = y9a.b;
            jf00Var = new jf00(new dg00(R.drawable.map_pin_trail_head_round_default, y9aVar2, y9aVar2, null), new gg00(R.drawable.map_pin_trail_head_round_saved, y9aVar2, y9aVar2, null), new ig00(R.drawable.map_pin_trail_head_round_selected, y9aVar2, y9aVar2, null), new zf00(R.drawable.map_pin_trail_head_round_completed, y9aVar2, y9aVar2, null), new bg00(R.drawable.map_pin_trail_head_round_selected, y9aVar2, y9aVar2, null), new vf00(R.drawable.map_pin_trail_head_round_closed, y9aVar2, y9aVar2, null), new xf00(R.drawable.map_pin_trail_head_round_selected, y9aVar2, y9aVar2, null), new kg00(R.drawable.map_pin_trail_head_round_selected, y9aVar2, y9aVar2, null), new fg00(R.drawable.map_pin_trail_head_round_default, y9aVar2, y9aVar2, null), new yf00(R.drawable.map_pin_trail_head_round_closed, y9aVar2, y9aVar2, null), new cg00(R.drawable.map_pin_trail_head_round_completed, y9aVar2, y9aVar2, null), new jg00(R.drawable.map_pin_trail_head_round_saved, y9aVar2, y9aVar2, null), new eg00(), new wf00(), new ag00(), new hg00(), new lg00(), of00.a);
        }
        return new lf00(kf00Var, jf00Var, !z ? new if00(new uf00(R.drawable.map_pin_cluster_dark), of00.b) : new if00(new uf00(R.drawable.map_pin_cluster_light), of00.b), new hf00(new pf00(), new qf00()));
    }

    public static final String H(em3 em3Var, long j) {
        if (j == 0) {
            return "";
        }
        obv obvVar = em3Var.b;
        if (obvVar == null) {
            k530.f("Unreacheable");
            return null;
        }
        if (obvVar.b() < j) {
            byte[] bArrO = d8j.O(em3Var, (int) j);
            return isi.O(bArrO, 0, bArrO.length);
        }
        byte[] bArr = obvVar.a;
        int i = obvVar.b;
        String strO = isi.O(bArr, i, Math.min(obvVar.c, ((int) j) + i));
        em3Var.skip(j);
        return strO;
    }

    public static final dol I(Context context) {
        context.getClass();
        dol dolVar = new dol(context);
        vml vmlVar = dolVar.b;
        pjm pjmVar = vmlVar.t;
        pjmVar.a(new mj5(pjmVar));
        pjm pjmVar2 = vmlVar.t;
        pjmVar2.a(new qj5());
        pjmVar2.a(new pd9());
        return dolVar;
    }

    public static Intent J(Context context, u8h u8hVar, dew dewVar) {
        context.getClass();
        u8hVar.getClass();
        dewVar.getClass();
        Intent intent = new Intent(context, (Class<?>) SingleCommunityFeedPostActivity.class);
        intent.putExtra("launch_config", u8hVar.c(dew.Companion.serializer(), dewVar));
        return intent;
    }

    public static final fat K(eny enyVar, int i) {
        dny dnyVar = enyVar.a;
        tel telVar = enyVar.b;
        if (dnyVar.a.c.length() != 0) {
            int iD = telVar.d(i);
            if ((i != 0 && iD == telVar.d(i - 1)) || (i != dnyVar.a.c.length() && iD == telVar.d(i + 1))) {
                return enyVar.a(i);
            }
        }
        return enyVar.i(i);
    }

    public static final void L(Throwable th, zgj zgjVar, String str) {
        zgjVar.getClass();
        String message = th.getMessage();
        if (message != null) {
            zgjVar.error(str + ": " + message);
        }
        if (th.getStackTrace() != null) {
            zgjVar.error("Stack trace: " + lza.b(th));
        }
    }

    public static final double M(double d) {
        return (d * 3.141592653589793d) / 180.0d;
    }

    public static final String N(ssw sswVar) {
        sswVar.getClass();
        sswVar.request(Long.MAX_VALUE);
        return H(sswVar.getBuffer(), sswVar.getBuffer().d);
    }

    public static final w5x O(e1i e1iVar, rk5 rk5Var, int i) {
        e1iVar.getClass();
        byte b2 = 0;
        int i2 = (i & 4) != 0 ? 0 : Integer.MAX_VALUE;
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        if (objO0 == qk5.a) {
            objO0 = pqw.b(new nxs(e1iVar, i2, b2));
            wceVar.R0(objO0);
        }
        return (w5x) objO0;
    }

    public static final dol P(vwl[] vwlVarArr, rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
        Object[] objArrCopyOf = Arrays.copyOf(vwlVarArr, vwlVarArr.length);
        fzq fzqVar = new fzq(new gsj((byte) 17), new c9(context, (byte) 3), (byte) 19);
        boolean zJ = wceVar.j(context);
        Object objO0 = wceVar.o0();
        if (zJ || objO0 == qk5.a) {
            objO0 = new zs4(context, (byte) 7);
            wceVar.R0(objO0);
        }
        dol dolVar = (dol) al6.K0(objArrCopyOf, fzqVar, null, (Function0) objO0, wceVar, 0, 4);
        for (vwl vwlVar : vwlVarArr) {
            dolVar.b.t.a(vwlVar);
        }
        return dolVar;
    }

    public static String Q(String str) {
        return d6e.B("YearInReviewSlideId(value=", str, ")");
    }

    public static final c1q R(izp izpVar, boolean z) {
        izpVar.getClass();
        if (izpVar.equals(ezp.a) || izpVar.equals(fzp.a) || izpVar.equals(hzp.a)) {
            return z0q.a;
        }
        if (!(izpVar instanceof gzp)) {
            k530.a();
            return null;
        }
        gzp gzpVar = (gzp) izpVar;
        boolean zIsEmpty = gzpVar.d.b.isEmpty();
        String str = gzpVar.b;
        if (zIsEmpty) {
            return new a1q(str, iaj.a0(izpVar));
        }
        return new b1q(str, z ? gzpVar.c : null, iaj.a0(izpVar));
    }

    public static void S(q0e q0eVar) {
        q0eVar.h("UPDATE tile_layer_downloads SET tile_layer_key=? WHERE tile_layer_key=?", new String[]{"qazaqtour", "qazaqtour_map"});
        q0eVar.h("UPDATE tile_layer_downloads SET tile_layer_key=? WHERE tile_layer_key=?", new String[]{"topo_vector", "nat_geo_topo"});
        q0eVar.h("UPDATE tile_layer_downloads SET tile_layer_key=? WHERE tile_layer_key=?", new String[]{"osm_vector", "osm"});
        q0eVar.h("UPDATE tile_layer_downloads SET tile_layer_key=? WHERE tile_layer_key=?", new String[]{"ocm_vector", "ocm"});
    }

    public static final void T(zgw zgwVar, String str, int i, int i2) {
        long j;
        long j2;
        zgwVar.getClass();
        str.getClass();
        eg4.A(str.length(), i, i2);
        em3 buffer = zgwVar.getBuffer();
        while (i < i2) {
            cls clsVar = new cls();
            char cCharAt = str.charAt(i);
            clsVar.b = cCharAt;
            if (cCharAt < 128) {
                obv obvVarF = buffer.f(1);
                byte[] bArr = obvVarF.a;
                int i3 = -i;
                int iMin = Math.min(i2, obvVarF.a() + i);
                bArr[obvVarF.c + i + i3] = (byte) clsVar.b;
                i++;
                while (i < iMin) {
                    char cCharAt2 = str.charAt(i);
                    clsVar.b = cCharAt2;
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    bArr[obvVarF.c + i + i3] = (byte) cCharAt2;
                    i++;
                }
                int i4 = i3 + i;
                if (i4 == 1) {
                    obvVarF.c += i4;
                    buffer.d += (long) i4;
                } else if (i4 < 0 || i4 > obvVarF.a()) {
                    vaz.k(obvVarF.a(), fbu.o(i4, "Invalid number of bytes written: ", ". Should be in 0.."));
                    return;
                } else if (i4 != 0) {
                    obvVarF.c += i4;
                    buffer.d += (long) i4;
                } else if (waj.U(obvVarF)) {
                    buffer.c();
                }
            } else {
                if (cCharAt < 2048) {
                    obv obvVarF2 = buffer.f(2);
                    int i5 = clsVar.b;
                    byte[] bArr2 = obvVarF2.a;
                    int i6 = obvVarF2.c;
                    bArr2[i6] = (byte) ((i5 >> 6) | 192);
                    bArr2[i6 + 1] = (byte) ((i5 & 63) | 128);
                    obvVarF2.c = i6 + 2;
                    j = buffer.d;
                    j2 = 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    obv obvVarF3 = buffer.f(3);
                    int i7 = clsVar.b;
                    byte[] bArr3 = obvVarF3.a;
                    int i8 = obvVarF3.c;
                    bArr3[i8] = (byte) ((i7 >> 12) | 224);
                    bArr3[i8 + 1] = (byte) (((i7 >> 6) & 63) | 128);
                    bArr3[i8 + 2] = (byte) ((i7 & 63) | 128);
                    obvVarF3.c = i8 + 3;
                    j = buffer.d;
                    j2 = 3;
                } else {
                    int i9 = i + 1;
                    char cCharAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    int i10 = clsVar.b;
                    if (i10 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        buffer.A0((byte) 63);
                        i = i9;
                    } else {
                        int i11 = (((i10 & 1023) << 10) | (cCharAt3 & 1023)) + AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        obv obvVarF4 = buffer.f(4);
                        byte[] bArr4 = obvVarF4.a;
                        int i12 = obvVarF4.c;
                        bArr4[i12] = (byte) ((i11 >> 18) | 240);
                        bArr4[i12 + 1] = (byte) (((i11 >> 12) & 63) | 128);
                        bArr4[i12 + 2] = (byte) (((i11 >> 6) & 63) | 128);
                        bArr4[i12 + 3] = (byte) ((i11 & 63) | 128);
                        obvVarF4.c = i12 + 4;
                        buffer.d += 4;
                        i += 2;
                    }
                }
                buffer.d = j + j2;
                i++;
            }
        }
        zgwVar.U();
    }

    public static final void a(s1w s1wVar, Function0 function0, Function0 function1, float f, rk5 rk5Var, int i) {
        hb1 hb1Var;
        hb1 hb1Var2;
        long j;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1433317453);
        fk3 fk3Var = fk3.a;
        int i2 = i | (wceVar.h(fk3Var) ? 4 : 2) | (wceVar.h(s1wVar) ? 32 : 16) | (wceVar.j(function1) ? 2048 : 1024) | (wceVar.e(f) ? 16384 : 8192);
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            mx8 mx8Var = zfx.a;
            long jD = py8.d.d(wceVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = cn3.a(0.0f);
                wceVar.R0(objO1);
            }
            hb1 hb1Var3 = (hb1) objO1;
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = cn3.a(0.0f);
                wceVar.R0(objO2);
            }
            hb1 hb1Var4 = (hb1) objO2;
            Boolean bool = (Boolean) uhlVar.getValue();
            bool.getClass();
            boolean zJ = wceVar.j(hb1Var3) | ((i2 & 7168) == 2048) | wceVar.j(hb1Var4);
            Object objO3 = wceVar.o0();
            if (zJ || objO3 == pk5Var) {
                hb1Var = hb1Var3;
                hb1Var2 = hb1Var4;
                j = jD;
                zz0 zz0Var = new zz0((Object) hb1Var, (Object) uhlVar, (Object) function1, (Object) hb1Var2, (Continuation) null, (byte) 8);
                wceVar.R0(zz0Var);
                objO3 = zz0Var;
            } else {
                hb1Var = hb1Var3;
                j = jD;
                hb1Var2 = hb1Var4;
            }
            isg.k(wceVar, bool, (Function2) objO3);
            long j2 = j;
            di diVar = s1wVar.a;
            tfg tfgVar = s1wVar.d;
            Object objO4 = wceVar.o0();
            if (objO4 == pk5Var) {
                objO4 = new dmf(uhlVar, (byte) 18);
                wceVar.R0(objO4);
            }
            l7l l7lVar = l7l.b;
            hb1 hb1Var5 = hb1Var2;
            sm30.a(diVar, (Function0) objO4, function0, phw.d(l7lVar, 1.0f), null, wceVar, 3504, 16);
            cpy cpyVar = s1wVar.b;
            cpy cpyVar2 = s1wVar.c;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            boolean zJ2 = wceVar.j(hb1Var);
            Object objO5 = wceVar.o0();
            if (zJ2 || objO5 == pk5Var) {
                objO5 = new kw9(hb1Var, (byte) 2);
                wceVar.R0(objO5);
            }
            o7l o7lVarZ = ln1.Z(o7lVarD, (Function1) objO5);
            boolean zG = wceVar.g(j2);
            Object objO6 = wceVar.o0();
            if (zG || objO6 == pk5Var) {
                objO6 = new jc8(j2, (byte) 25);
                wceVar.R0(objO6);
            }
            B(0, wceVar, yg8.x(o7lVarZ, (Function1) objO6), cpyVar, cpyVar2);
            o7l o7lVarD2 = phw.d(l7lVar, 1.0f);
            boolean zJ3 = wceVar.j(hb1Var5);
            Object objO7 = wceVar.o0();
            if (zJ3 || objO7 == pk5Var) {
                objO7 = new kw9(hb1Var5, (byte) 3);
                wceVar.R0(objO7);
            }
            b0f.e(ln1.Z(o7lVarD2, (Function1) objO7), 0.0f, null, false, wceVar, 0, 14);
            wceVar = wceVar;
            if (tfgVar.b.isEmpty()) {
                wceVar.F0(606507247);
                wceVar.w(false);
            } else {
                wceVar.F0(606053655);
                dlo dloVar = dlo.d;
                o7l o7lVarA = fk3Var.a(phw.e(l7lVar, 1.0f), jy9.j);
                float f2 = y29.G;
                o7l o7lVarG0 = ut3.G0(o7lVarA, f2, f + f2);
                boolean zJ4 = wceVar.j(hb1Var5);
                Object objO8 = wceVar.o0();
                if (zJ4 || objO8 == pk5Var) {
                    objO8 = new kw9(hb1Var5, (byte) 4);
                    wceVar.R0(objO8);
                }
                tsi.f(tfgVar, dloVar, ln1.Z(o7lVarG0, (Function1) objO8), 0.0f, 0.0f, 0.0f, false, wceVar, 0, SyslogConstants.LOG_CLOCK);
                wceVar = wceVar;
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wrh(s1wVar, function0, function1, f, i);
        }
    }

    public static final void b(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1052562992);
        if (wceVar.t0(i & 1, i != 0)) {
            vlf.u.y(new bpy(R.string.rating), null, null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wwp(i, (byte) 22);
        }
    }

    public static final void c(MapView mapView, rk5 rk5Var, int i) {
        mapView.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-183515956);
        Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
        m7i lifecycle = ((l8i) wceVar.n(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle();
        lifecycle.getClass();
        isg.d(context, lifecycle, mapView, new cc1((Object) mapView, (Object) lifecycle, (Object) context, (byte) 9), wceVar);
        isg.f(mapView, new jek(mapView, (byte) 0), wceVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new a2(mapView, i, (byte) 7);
    }

    public static final void d(s1w s1wVar, Function1 function1, rk5 rk5Var, int i) {
        s1w s1wVar2;
        Function1 function2;
        Object unfVar;
        ejd ejdVar;
        uhl uhlVar;
        uhl uhlVar2;
        vlf vlfVar = vlf.t;
        s1wVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(308457300);
        int i2 = (wceVar.h(s1wVar) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            Unit unit = Unit.a;
            int i3 = i2 & SyslogConstants.LOG_ALERT;
            int i4 = i2 & 14;
            boolean z = (i3 == 32) | (i4 == 4);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new ewj(function1, s1wVar, null, (byte) 19);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, unit, (Function2) objO0);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = b.d(h3e.Flyover, vlfVar);
                wceVar.R0(objO1);
            }
            uhl uhlVar3 = (uhl) objO1;
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = b.d(Boolean.FALSE, vlfVar);
                wceVar.R0(objO2);
            }
            uhl uhlVar4 = (uhl) objO2;
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = b.b(0);
                wceVar.R0(objO3);
            }
            hqw hqwVar = (hqw) objO3;
            oyk oykVar = oyk.Title;
            oykVar.getClass();
            Object objO4 = wceVar.o0();
            if (objO4 == pk5Var) {
                objO4 = new ejd(oykVar);
                wceVar.R0(objO4);
            }
            ejd ejdVar2 = (ejd) objO4;
            boolean zH = (i4 == 4) | (i3 == 32) | wceVar.h(ejdVar2);
            Object objO5 = wceVar.o0();
            if (zH || objO5 == pk5Var) {
                objO5 = new voi((Object) function1, (Object) s1wVar, (Object) ejdVar2, (byte) 10);
                wceVar.R0(objO5);
            }
            isg.f(unit, (Function1) objO5, wceVar);
            Boolean bool = (Boolean) uhlVar4.getValue();
            bool.getClass();
            boolean zH2 = wceVar.h(ejdVar2) | (i3 == 32);
            Object objO6 = wceVar.o0();
            if (zH2 || objO6 == pk5Var) {
                ejdVar = ejdVar2;
                uhlVar = uhlVar4;
                unfVar = new unf(ejdVar, function1, uhlVar, uhlVar3, (Continuation) null, HttpConstants.CR);
                uhlVar2 = uhlVar3;
                wceVar.R0(unfVar);
            } else {
                unfVar = objO6;
                uhlVar2 = uhlVar3;
                ejdVar = ejdVar2;
                uhlVar = uhlVar4;
            }
            isg.k(wceVar, bool, (Function2) unfVar);
            o7l o7lVarD = phw.d(l7l.b, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarD);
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
            keh.f((h3e) uhlVar2.getValue(), null, null, "FullscreenFlyoverCrossfade", szr.K(760963094, wceVar, new kzh(s1wVar, ejdVar, uhlVar, hqwVar)), wceVar, 27648, 6);
            k8 k8VarZ = sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
            bli bliVar = new bli((Object) s1wVar, (Object) function1, (Object) ejdVar, (Object) uhlVar2, (Object) hqwVar, (byte) 3);
            s1wVar2 = s1wVar;
            function2 = function1;
            b39.b(k8VarZ, false, null, szr.K(1966452125, wceVar, bliVar), wceVar, 3072, 6);
            wceVar.w(true);
        } else {
            s1wVar2 = s1wVar;
            function2 = function1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia4((Object) s1wVar2, (Object) function2, i, (byte) 9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:34:0x005e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072 A[PHI: r12
  0x0072: PHI (r12v11 int) = (r12v0 int), (r12v6 int), (r12v7 int) binds: [B:40:0x0070, B:50:0x008a, B:49:0x0087] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:46:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:49:0x0087  */
    /* JADX WARN: Code duplicated, block: B:50:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0093 A[PHI: r13
  0x0093: PHI (r13v17 int) = (r13v0 int), (r13v5 int), (r13v6 int) binds: [B:52:0x0091, B:62:0x00a9, B:61:0x00a6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x0095  */
    /* JADX WARN: Code duplicated, block: B:56:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x009a  */
    /* JADX WARN: Code duplicated, block: B:58:0x009c  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:81:0x0107  */
    /* JADX WARN: Code duplicated, block: B:84:0x0146  */
    /* JADX WARN: Code duplicated, block: B:87:0x0157  */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void e(cpy cpyVar, Function0 function0, o7l o7lVar, boolean z, x8g x8gVar, e9g e9gVar, c39 c39Var, rk5 rk5Var, int i, int i2) {
        int i3;
        boolean z2;
        int i4;
        x8g x8gVar2;
        int i5;
        int i6;
        int i7;
        boolean zJ;
        int i8;
        int i9;
        int iOrdinal;
        boolean z3;
        wce wceVar;
        o7l o7lVar2;
        c39 c39Var2;
        x8g x8gVar3;
        e9g e9gVar2;
        boolean z4;
        f6s f6sVarE;
        c39 c39Var3;
        l7l l7lVar;
        e9g e9gVar3;
        x8g x8gVar4;
        e9g e9gVar4 = e9gVar;
        e3o e3oVar = e3o.u;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1284132663);
        if ((i & 6) == 0) {
            i3 = (wceVar2.h(cpyVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar2.j(function0) ? 32 : 16;
        }
        int i10 = i3 | 384;
        int i11 = i2 & 8;
        if (i11 == 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                i10 |= wceVar2.i(z2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    x8gVar2 = x8gVar;
                    if (wceVar2.h(x8gVar2)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i10 |= i5;
                }
                i6 = i2 & 32;
                i7 = 196608;
                if (i6 == 0) {
                    i10 |= i7;
                } else if ((196608 & i) == 0) {
                    if ((262144 & i) == 0) {
                        zJ = wceVar2.h(e9gVar4);
                    } else {
                        zJ = wceVar2.j(e9gVar4);
                    }
                    if (zJ) {
                        i7 = 131072;
                    } else {
                        i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i10 |= i7;
                }
                i8 = i2 & 64;
                i9 = 1572864;
                if (i8 == 0) {
                    i10 |= i9;
                } else if ((1572864 & i) == 0) {
                    if (c39Var == null) {
                        iOrdinal = -1;
                    } else {
                        iOrdinal = c39Var.ordinal();
                    }
                    if (wceVar2.f(iOrdinal)) {
                        i9 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i9 = 524288;
                    }
                    i10 |= i9;
                }
                if ((599187 & i10) != 599186) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (wceVar2.t0(i10 & 1, z3)) {
                    if (i11 != 0) {
                        z2 = false;
                    }
                    if (i4 != 0) {
                        x8gVar2 = null;
                    }
                    if (i6 != 0) {
                        e9gVar4 = c9g.b;
                    }
                    if (i8 != 0) {
                        c39Var3 = c39.SHORT;
                    } else {
                        c39Var3 = c39Var;
                    }
                    l7lVar = l7l.b;
                    if (z2) {
                        wceVar2.F0(-322157693);
                        e3oVar.f(cpyVar, function0, l7lVar, c39Var3, null, null, null, null, null, null, null, false, wceVar2, (i10 & 1022) | ((i10 >> 9) & 7168), 0, 4080);
                        wceVar = wceVar2;
                        wceVar.w(false);
                        e9gVar3 = e9gVar4;
                        x8gVar4 = x8gVar2;
                    } else {
                        wceVar = wceVar2;
                        wceVar.F0(-321969368);
                        e9gVar3 = e9gVar4;
                        x8gVar4 = x8gVar2;
                        e3oVar.g(cpyVar, function0, l7lVar, c39Var3, x8gVar4, e9gVar3, null, null, null, null, null, false, wceVar, (i10 & 1022) | ((i10 >> 9) & 7168) | (57344 & i10) | (i10 & 458752), 0, 4032);
                        wceVar.w(false);
                    }
                    o7lVar2 = l7lVar;
                    c39Var2 = c39Var3;
                    x8gVar3 = x8gVar4;
                    e9gVar2 = e9gVar3;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    o7lVar2 = o7lVar;
                    c39Var2 = c39Var;
                    x8gVar3 = x8gVar2;
                    e9gVar2 = e9gVar4;
                }
                wce wceVar3 = wceVar;
                z4 = z2;
                f6sVarE = wceVar3.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new ow2(cpyVar, function0, o7lVar2, z4, x8gVar3, e9gVar2, c39Var2, i, i2);
                }
            }
            i10 |= 24576;
            x8gVar2 = x8gVar;
            i6 = i2 & 32;
            i7 = 196608;
            if (i6 == 0) {
                i10 |= i7;
            } else if ((196608 & i) == 0) {
                if ((262144 & i) == 0) {
                    zJ = wceVar2.h(e9gVar4);
                } else {
                    zJ = wceVar2.j(e9gVar4);
                }
                if (zJ) {
                    i7 = 131072;
                } else {
                    i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i10 |= i7;
            }
            i8 = i2 & 64;
            i9 = 1572864;
            if (i8 == 0) {
                i10 |= i9;
            } else if ((1572864 & i) == 0) {
                if (c39Var == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = c39Var.ordinal();
                }
                if (wceVar2.f(iOrdinal)) {
                    i9 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i9 = 524288;
                }
                i10 |= i9;
            }
            if ((599187 & i10) != 599186) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar2.t0(i10 & 1, z3)) {
                if (i11 != 0) {
                    z2 = false;
                }
                if (i4 != 0) {
                    x8gVar2 = null;
                }
                if (i6 != 0) {
                    e9gVar4 = c9g.b;
                }
                if (i8 != 0) {
                    c39Var3 = c39.SHORT;
                } else {
                    c39Var3 = c39Var;
                }
                l7lVar = l7l.b;
                if (z2) {
                    wceVar2.F0(-322157693);
                    e3oVar.f(cpyVar, function0, l7lVar, c39Var3, null, null, null, null, null, null, null, false, wceVar2, (i10 & 1022) | ((i10 >> 9) & 7168), 0, 4080);
                    wceVar = wceVar2;
                    wceVar.w(false);
                    e9gVar3 = e9gVar4;
                    x8gVar4 = x8gVar2;
                } else {
                    wceVar = wceVar2;
                    wceVar.F0(-321969368);
                    e9gVar3 = e9gVar4;
                    x8gVar4 = x8gVar2;
                    e3oVar.g(cpyVar, function0, l7lVar, c39Var3, x8gVar4, e9gVar3, null, null, null, null, null, false, wceVar, (i10 & 1022) | ((i10 >> 9) & 7168) | (57344 & i10) | (i10 & 458752), 0, 4032);
                    wceVar.w(false);
                }
                o7lVar2 = l7lVar;
                c39Var2 = c39Var3;
                x8gVar3 = x8gVar4;
                e9gVar2 = e9gVar3;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                o7lVar2 = o7lVar;
                c39Var2 = c39Var;
                x8gVar3 = x8gVar2;
                e9gVar2 = e9gVar4;
            }
            wce wceVar4 = wceVar;
            z4 = z2;
            f6sVarE = wceVar4.E();
            if (f6sVarE != null) {
                f6sVarE.d = new ow2(cpyVar, function0, o7lVar2, z4, x8gVar3, e9gVar2, c39Var2, i, i2);
            }
        }
        i10 = i3 | 3456;
        z2 = z;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                x8gVar2 = x8gVar;
                if (wceVar2.h(x8gVar2)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i10 |= i5;
            }
            i6 = i2 & 32;
            i7 = 196608;
            if (i6 == 0) {
                i10 |= i7;
            } else if ((196608 & i) == 0) {
                if ((262144 & i) == 0) {
                    zJ = wceVar2.h(e9gVar4);
                } else {
                    zJ = wceVar2.j(e9gVar4);
                }
                if (zJ) {
                    i7 = 131072;
                } else {
                    i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i10 |= i7;
            }
            i8 = i2 & 64;
            i9 = 1572864;
            if (i8 == 0) {
                i10 |= i9;
            } else if ((1572864 & i) == 0) {
                if (c39Var == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = c39Var.ordinal();
                }
                if (wceVar2.f(iOrdinal)) {
                    i9 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i9 = 524288;
                }
                i10 |= i9;
            }
            if ((599187 & i10) != 599186) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar2.t0(i10 & 1, z3)) {
                if (i11 != 0) {
                    z2 = false;
                }
                if (i4 != 0) {
                    x8gVar2 = null;
                }
                if (i6 != 0) {
                    e9gVar4 = c9g.b;
                }
                if (i8 != 0) {
                    c39Var3 = c39.SHORT;
                } else {
                    c39Var3 = c39Var;
                }
                l7lVar = l7l.b;
                if (z2) {
                    wceVar2.F0(-322157693);
                    e3oVar.f(cpyVar, function0, l7lVar, c39Var3, null, null, null, null, null, null, null, false, wceVar2, (i10 & 1022) | ((i10 >> 9) & 7168), 0, 4080);
                    wceVar = wceVar2;
                    wceVar.w(false);
                    e9gVar3 = e9gVar4;
                    x8gVar4 = x8gVar2;
                } else {
                    wceVar = wceVar2;
                    wceVar.F0(-321969368);
                    e9gVar3 = e9gVar4;
                    x8gVar4 = x8gVar2;
                    e3oVar.g(cpyVar, function0, l7lVar, c39Var3, x8gVar4, e9gVar3, null, null, null, null, null, false, wceVar, (i10 & 1022) | ((i10 >> 9) & 7168) | (57344 & i10) | (i10 & 458752), 0, 4032);
                    wceVar.w(false);
                }
                o7lVar2 = l7lVar;
                c39Var2 = c39Var3;
                x8gVar3 = x8gVar4;
                e9gVar2 = e9gVar3;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                o7lVar2 = o7lVar;
                c39Var2 = c39Var;
                x8gVar3 = x8gVar2;
                e9gVar2 = e9gVar4;
            }
            wce wceVar5 = wceVar;
            z4 = z2;
            f6sVarE = wceVar5.E();
            if (f6sVarE != null) {
                f6sVarE.d = new ow2(cpyVar, function0, o7lVar2, z4, x8gVar3, e9gVar2, c39Var2, i, i2);
            }
        }
        i10 |= 24576;
        x8gVar2 = x8gVar;
        i6 = i2 & 32;
        i7 = 196608;
        if (i6 == 0) {
            i10 |= i7;
        } else if ((196608 & i) == 0) {
            if ((262144 & i) == 0) {
                zJ = wceVar2.h(e9gVar4);
            } else {
                zJ = wceVar2.j(e9gVar4);
            }
            if (zJ) {
                i7 = 131072;
            } else {
                i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i10 |= i7;
        }
        i8 = i2 & 64;
        i9 = 1572864;
        if (i8 == 0) {
            i10 |= i9;
        } else if ((1572864 & i) == 0) {
            if (c39Var == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = c39Var.ordinal();
            }
            if (wceVar2.f(iOrdinal)) {
                i9 = ByteChannelKt.CHANNEL_MAX_SIZE;
            } else {
                i9 = 524288;
            }
            i10 |= i9;
        }
        if ((599187 & i10) != 599186) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar2.t0(i10 & 1, z3)) {
            if (i11 != 0) {
                z2 = false;
            }
            if (i4 != 0) {
                x8gVar2 = null;
            }
            if (i6 != 0) {
                e9gVar4 = c9g.b;
            }
            if (i8 != 0) {
                c39Var3 = c39.SHORT;
            } else {
                c39Var3 = c39Var;
            }
            l7lVar = l7l.b;
            if (z2) {
                wceVar2.F0(-322157693);
                e3oVar.f(cpyVar, function0, l7lVar, c39Var3, null, null, null, null, null, null, null, false, wceVar2, (i10 & 1022) | ((i10 >> 9) & 7168), 0, 4080);
                wceVar = wceVar2;
                wceVar.w(false);
                e9gVar3 = e9gVar4;
                x8gVar4 = x8gVar2;
            } else {
                wceVar = wceVar2;
                wceVar.F0(-321969368);
                e9gVar3 = e9gVar4;
                x8gVar4 = x8gVar2;
                e3oVar.g(cpyVar, function0, l7lVar, c39Var3, x8gVar4, e9gVar3, null, null, null, null, null, false, wceVar, (i10 & 1022) | ((i10 >> 9) & 7168) | (57344 & i10) | (i10 & 458752), 0, 4032);
                wceVar.w(false);
            }
            o7lVar2 = l7lVar;
            c39Var2 = c39Var3;
            x8gVar3 = x8gVar4;
            e9gVar2 = e9gVar3;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
            c39Var2 = c39Var;
            x8gVar3 = x8gVar2;
            e9gVar2 = e9gVar4;
        }
        wce wceVar6 = wceVar;
        z4 = z2;
        f6sVarE = wceVar6.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ow2(cpyVar, function0, o7lVar2, z4, x8gVar3, e9gVar2, c39Var2, i, i2);
        }
    }

    public static final void f(final cpy cpyVar, final epd epdVar, final cpy cpyVar2, final boolean z, final boolean z2, final vam vamVar, o7l o7lVar, final cpy cpyVar3, final float f, final boolean z3, rk5 rk5Var, final int i) {
        int i2;
        float f2;
        wce wceVar;
        o7l o7lVar2;
        oam oamVar;
        Object tamVar;
        l7l l7lVar;
        boolean z4;
        bx8 bx8Var = bx8.s;
        vamVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(338774801);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(cpyVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(epdVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.h(cpyVar2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.i(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.i(z2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar2.h(vamVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i3 = i2 | 1572864;
        if ((12582912 & i) == 0) {
            i3 |= wceVar2.h(cpyVar3) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            f2 = f;
            i3 |= wceVar2.e(f2) ? 67108864 : 33554432;
        } else {
            f2 = f;
        }
        if ((805306368 & i) == 0) {
            i3 |= wceVar2.i(z3) ? 536870912 : 268435456;
        }
        int i4 = i3;
        if (wceVar2.t0(i4 & 1, (i4 & 306783379) != 306783378)) {
            ka3 ka3Var = jy9.j;
            l7l l7lVar2 = l7l.b;
            o7l o7lVarJ0 = ut3.J0(phw.d(l7lVar2, 1.0f), 0.0f, 0.0f, 0.0f, f2, 7);
            mok mokVarC = rj3.c(ka3Var, false);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarJ0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, mokVarC, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            pk5 pk5Var = qk5.a;
            if (z3) {
                bpy bpyVarH = yjx.h(2045783754, R.string.navigator_offline_reminder_confirmation_toast, wceVar2);
                boolean z5 = (i4 & 458752) == 131072;
                Object objO0 = wceVar2.o0();
                if (z5 || objO0 == pk5Var) {
                    l7lVar = l7lVar2;
                    z4 = false;
                    tamVar = new tam(0, vamVar, vam.class, "onHideReminderConfirmation", "onHideReminderConfirmation()V", 0, (byte) 22);
                    wceVar2.R0(tamVar);
                } else {
                    tamVar = objO0;
                    l7lVar = l7lVar2;
                    z4 = false;
                }
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                e(bpyVarH, (Function0) ((dfh) tamVar), null, false, bx8Var, a9g.b, c39.LONG, wceVar2, 1769472, 12);
                wceVar2.w(z4);
                wceVar = wceVar2;
                o7lVar2 = l7lVar;
            } else if (z) {
                wceVar2.F0(2046155258);
                Object objO1 = wceVar2.o0();
                if (objO1 == pk5Var) {
                    objO1 = new m4m((byte) 16);
                    wceVar2.R0(objO1);
                }
                Function0 function0 = (Function0) objO1;
                oam oamVar2 = vamVar.a;
                oam oamVar3 = vamVar.b;
                boolean z6 = (i4 & 458752) == 131072;
                Object objO2 = wceVar2.o0();
                if (z6 || objO2 == pk5Var) {
                    oamVar = oamVar2;
                    ijm ijmVar = new ijm(1, vamVar, vam.class, "onOfflineToastShown", "onOfflineToastShown(Z)V", 0, (byte) 14);
                    wceVar2.R0(ijmVar);
                    objO2 = ijmVar;
                } else {
                    oamVar = oamVar2;
                }
                o7lVar2 = l7lVar2;
                tsi.h(z2, function0, o7lVar2, true, null, oamVar, oamVar3, (Function1) ((dfh) objO2), wceVar2, ((i4 >> 12) & 14) | 3504, 16);
                wceVar2.w(false);
                wceVar = wceVar2;
            } else {
                o7lVar2 = l7lVar2;
                if (cpyVar != null) {
                    wceVar2.F0(2046601658);
                    boolean z7 = (i4 & 458752) == 131072;
                    Object objO3 = wceVar2.o0();
                    if (z7 || objO3 == pk5Var) {
                        tam tamVar2 = new tam(0, vamVar, vam.class, "onHideLiveShare", "onHideLiveShare()V", 0, (byte) 23);
                        wceVar2.R0(tamVar2);
                        objO3 = tamVar2;
                    }
                    wceVar = wceVar2;
                    e(cpyVar, (Function0) ((dfh) objO3), null, false, null, null, null, wceVar, i4 & 14, 124);
                    wceVar.w(false);
                } else if (epdVar != null) {
                    wceVar2.F0(2046792618);
                    bpy bpyVar = epdVar.a;
                    boolean z8 = (i4 & 458752) == 131072;
                    Object objO4 = wceVar2.o0();
                    if (z8 || objO4 == pk5Var) {
                        tam tamVar3 = new tam(0, vamVar, vam.class, "onHideFollowStatus", "onHideFollowStatus()V", 0, (byte) 24);
                        wceVar2.R0(tamVar3);
                        objO4 = tamVar3;
                    }
                    wceVar = wceVar2;
                    e(bpyVar, (Function0) ((dfh) objO4), null, epdVar.b, null, null, null, wceVar, 0, 116);
                    wceVar.w(false);
                } else if (cpyVar2 != null) {
                    wceVar2.F0(2047044028);
                    boolean z9 = (i4 & 458752) == 131072;
                    Object objO5 = wceVar2.o0();
                    if (z9 || objO5 == pk5Var) {
                        objO5 = new tam(0, vamVar, vam.class, "onHideTrailMarkedComplete", "onHideTrailMarkedComplete()V", 0, (byte) 25);
                        wceVar2.R0(objO5);
                    }
                    Function0 function1 = (Function0) ((dfh) objO5);
                    zfx.a.getClass();
                    mx8 mx8Var2 = mx8.a;
                    wceVar = wceVar2;
                    e(cpyVar2, function1, null, false, bx8Var, null, null, wceVar, (i4 >> 6) & 14, 108);
                    wceVar.w(false);
                } else if (cpyVar3 != null) {
                    wceVar2.F0(2047300026);
                    boolean z10 = (i4 & 458752) == 131072;
                    Object objO6 = wceVar2.o0();
                    if (z10 || objO6 == pk5Var) {
                        objO6 = new tam(0, vamVar, vam.class, "onHideRoutingFailure", "onHideRoutingFailure()V", 0, (byte) 26);
                        wceVar2.R0(objO6);
                    }
                    wceVar = wceVar2;
                    e(cpyVar3, (Function0) ((dfh) objO6), null, true, null, null, null, wceVar, ((i4 >> 21) & 14) | 3072, 116);
                    wceVar.w(false);
                } else {
                    wceVar = wceVar2;
                    wceVar.F0(2047487607);
                    wceVar.w(false);
                }
            }
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final o7l o7lVar3 = o7lVar2;
            f6sVarE.d = new Function2() { // from class: fqm
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ghj.f(cpyVar, epdVar, cpyVar2, z, z2, vamVar, o7lVar3, cpyVar3, f, z3, (rk5) obj, p45.i0(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void g(jdu jduVar, bpy bpyVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1551717067);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.h(jduVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(bpyVar) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            l29 l29Var = hwy.c;
            ofj ofjVar = ofj.p;
            l7l l7lVar = l7l.b;
            o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, 0.0f, 16.0f, 0.0f, 11);
            mx8 mx8Var = mx8.a;
            ofjVar.o(ax8.A, null, o7lVarJ0, null, l29Var, wceVar, 432, 8);
            vlf.u.I(bpyVar, jduVar.a(1.0f, l7lVar, true), null, l29Var, null, 2, 4, null, null, null, wceVar, ((i2 >> 3) & 14) | 1769472, 0, 916);
            ofjVar.o(bx8.k, null, ut3.J0(l7lVar, 16.0f, 0.0f, 0.0f, 0.0f, 14), null, l29Var, wceVar, 438, 8);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nko(jduVar, bpyVar, i, (byte) 12);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void h(gso gsoVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        final byte b2;
        boolean z;
        final gso gsoVar2 = gsoVar;
        final Function1 function2 = function1;
        gsoVar2.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1298667656);
        byte b3 = 4;
        int i2 = i | (wceVar.h(gsoVar2) ? 4 : 2) | (wceVar.j(function2) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            String strD0 = uq50.d0(wceVar, R.string.observation_paddle_content_description);
            int i3 = gsoVar2.b;
            int i4 = gsoVar2.a;
            String strV = uq50.V(R.plurals.x_from_y_results_content_description, i3, new Object[]{Integer.valueOf(i4), Integer.valueOf(i3)}, wceVar);
            zfx.b.getClass();
            float f = y29.I;
            o7l o7lVarQ = phw.q(o7lVar, f, f, 0.0f, 0.0f, 12);
            owt owtVar = pwt.a;
            o7lVarQ.getClass();
            owtVar.getClass();
            o7l o7lVarN = yg8.n(isg.X(o7lVarQ, 8.0f, owtVar, false, 28), py8.d.d(wceVar), owtVar);
            boolean zH = wceVar.h(strD0);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new nln(strD0, b3);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = yhv.c(o7lVarN, true, (Function1) objO0);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC);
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
            float f2 = y29.C;
            l7l l7lVar = l7l.b;
            o7l o7lVarF0 = ut3.F0(l7lVar, f2);
            idu iduVarA = hdu.a(new j42(f2, true, new b31((byte) 25)), jy9.m, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarF0);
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
            vlf vlfVar = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            x8g x8gVar = bx8.l;
            gsoVar2 = gsoVar;
            boolean z2 = gsoVar2.g;
            a8g a8gVar = a8g.SMALL;
            String strD1 = uq50.d0(wceVar, R.string.observation_previous_content_description);
            String strD2 = uq50.d0(wceVar, R.string.observation_previous_click_label);
            o7l o7lVarK = a930.k(l7lVar, gsoVar2.h);
            int i5 = i2 & 14;
            boolean z3 = i5 == 4;
            int i6 = i2 & SyslogConstants.LOG_ALERT;
            boolean z4 = z3 | (i6 == 32);
            Object objO1 = wceVar.o0();
            if (z4 || objO1 == pk5Var) {
                b2 = 0;
                objO1 = new Function0() { // from class: fso
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b4 = b2;
                        Function1 function3 = function2;
                        gso gsoVar3 = gsoVar2;
                        switch (b4) {
                            case 0:
                                if (gsoVar3.d && gsoVar3.e) {
                                    function3.invoke(eso.Last);
                                } else {
                                    function3.invoke(eso.Previous);
                                }
                                break;
                            default:
                                if (gsoVar3.d && gsoVar3.f) {
                                    function3.invoke(eso.First);
                                } else {
                                    function3.invoke(eso.Next);
                                }
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO1);
            } else {
                b2 = 0;
            }
            boolean z5 = b2;
            vlfVar.x(x8gVar, strD1, strD2, o7lVarK, z2, a8gVar, null, null, (Function0) objO1, wceVar, 196608, 192);
            vlf vlfVar2 = vlf.u;
            cpy cpyVarF = dpy.f(uq50.V(gsoVar2.c, i3, new Object[]{Integer.valueOf(i4), Integer.valueOf(i3)}, wceVar));
            riy riyVar = riy.Size200;
            boolean zH2 = wceVar.h(strV);
            Object objO2 = wceVar.o0();
            if (zH2 || objO2 == pk5Var) {
                objO2 = new nln(strV, (byte) 5);
                wceVar.R0(objO2);
            }
            vlfVar2.y(cpyVarF, yhv.c(l7lVar, z5, (Function1) objO2), null, null, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
            wceVar = wceVar;
            x8g x8gVar2 = bx8.k;
            boolean z6 = gsoVar2.i;
            String strD3 = uq50.d0(wceVar, R.string.observation_next_content_description);
            String strD4 = uq50.d0(wceVar, R.string.observation_next_click_label);
            o7l o7lVarK2 = a930.k(l7lVar, gsoVar2.j);
            boolean z7 = (i6 == 32) | (i5 == 4);
            Object objO3 = wceVar.o0();
            if (z7 || objO3 == pk5Var) {
                function2 = function1;
                z = true;
                final char c = 1 == true ? 1 : 0;
                objO3 = new Function0() { // from class: fso
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b4 = c;
                        Function1 function3 = function2;
                        gso gsoVar3 = gsoVar2;
                        switch (b4) {
                            case 0:
                                if (gsoVar3.d && gsoVar3.e) {
                                    function3.invoke(eso.Last);
                                } else {
                                    function3.invoke(eso.Previous);
                                }
                                break;
                            default:
                                if (gsoVar3.d && gsoVar3.f) {
                                    function3.invoke(eso.First);
                                } else {
                                    function3.invoke(eso.Next);
                                }
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO3);
            } else {
                function2 = function1;
                z = true;
            }
            vlfVar.x(x8gVar2, strD3, strD4, o7lVarK2, z6, a8gVar, null, null, (Function0) objO3, wceVar, 196608, 192);
            wceVar.w(z);
            wceVar.w(z);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p0o((Object) gsoVar2, function2, o7lVar, i, (byte) 5);
        }
    }

    public static final void i(Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        o7l o7lVar2;
        function0.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1539271511);
        if ((i & 6) == 0) {
            i2 = i | (wceVar2.j(function0) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function1) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if (wceVar2.t0(i3 & 1, (i3 & 147) != 146)) {
            WeakHashMap weakHashMap = p530.x;
            float fA = uq50.j(wsy.a(wceVar2).e, wceVar2).a();
            egc egcVar = egc.w;
            f7w f7wVar = f7w.MidExpanded;
            Map mapE = sjk.e(new Pair(f7wVar, new l6w(300.0f + fA)), new Pair(f7w.Hidden, m6w.b));
            o7lVar2 = l7l.b;
            wceVar = wceVar2;
            egcVar.j(o7lVar2, szr.K(1597725069, wceVar2, new kn(function0, (byte) 17)), mapE, false, f7wVar, null, null, null, null, null, function1, null, null, wceVar, ((i3 >> 6) & 14) | 24624, (i3 >> 3) & 14, 7144);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new t9f(function0, function1, o7lVar2, i, (byte) 4);
        }
    }

    public static final void j(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1840589160);
        int i2 = i | (wceVar.j(function0) ? 4 : 2) | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            float f = y29.G;
            float f2 = y29.E;
            o7l o7lVarI0 = ut3.I0(o7lVarE, f, f2, f, f);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarI0);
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
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            ofjVar.h(fx8.C, null, null, m8g.Large, z19.d, wceVar, 3120, 4);
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.park_highlight_pass_sheet_title);
            riy riyVar = riy.Size400;
            l29 l29Var = l29.d;
            vlfVar.y(bpyVar, ut3.J0(l7lVar, 0.0f, f2, 0.0f, 0.0f, 13), new uhy(3), l29Var, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 992);
            vlfVar.I(new bpy(R.string.list_highlights_park_pass_sheet_body), ut3.H0(l7lVar, 0.0f, f2, 1), new uhy(3), l29Var, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 992);
            wceVar = wceVar;
            jy9.r.E(new bpy(R.string.park_highlight_pass_sheet_get_pass), new bpy(R.string.park_highlight_pass_sheet_get_pass), function0, ut3.H0(phw.e(l7lVar, 1.0f), 0.0f, f2, 1), null, false, false, null, null, 0, 0, wceVar, (i2 << 6) & 896, 4080);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ut(function0, o7lVar2, i, (byte) 18);
        }
    }

    public static final void k(Function1 function1, gg10 gg10Var, rk5 rk5Var, int i) {
        gg10Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1878125694);
        int i2 = (wceVar.j(function1) ? 4 : 2) | i | (wceVar.h(gg10Var) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            int i3 = gg10Var.a;
            int i4 = gg10Var.b;
            boolean z = (i2 & 14) == 4;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new hxn(function1, (byte) 27);
                wceVar.R0(objO0);
            }
            chj.n(i3, i4, 0, wceVar, (Function0) objO0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new clo(function1, gg10Var, i, (byte) 17);
        }
    }

    public static final void l(boolean z, Function0 function0, v1o v1oVar, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1953855094);
        if ((i & 6) == 0) {
            i2 = (wceVar.i(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? wceVar.h(v1oVar) : wceVar.j(v1oVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            c39 c39Var = v1oVar.e ? c39.INDEFINITE : c39.LONG;
            Unit unit = Unit.a;
            boolean z2 = (i2 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar.o0();
            byte b2 = 9;
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new zik(function0, b2);
                wceVar.R0(objO0);
            }
            isg.f(unit, (Function1) objO0, wceVar);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new exq(b2);
                wceVar.R0(objO1);
            }
            ipa ipaVarA = bpa.p(1, (Function1) objO1).a(bpa.f(null, 3));
            Object objO2 = wceVar.o0();
            byte b3 = 10;
            if (objO2 == pk5Var) {
                objO2 = new exq(b3);
                wceVar.R0(objO2);
            }
            j740.g(z, o7lVar, ipaVarA, bpa.t(1, (Function1) objO2).a(bpa.g(null, 3)), null, szr.K(-436161614, wceVar, new ggm(v1oVar, function0, c39Var, b3)), wceVar, (i2 & 14) | 200064 | ((i2 >> 6) & SyslogConstants.LOG_ALERT), 16);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ae1(z, (Object) function0, (Object) v1oVar, o7lVar, i, (byte) 21);
        }
    }

    public static final void m(i1r i1rVar, bpy bpyVar, Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(35996833);
        int i2 = i | (wceVar.f(i1rVar.ordinal()) ? 4 : 2) | (wceVar.h(bpyVar) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024);
        byte b2 = 0;
        byte b3 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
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
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), !szr.D(wceVar), null, szr.K(1025594639, wceVar, new nce(i1rVar, b3)), wceVar, 3072, 4);
            vlf vlfVar = vlf.u;
            uvh uvhVar = new uvh(1.0f, true);
            mx8 mx8Var = zfx.a;
            m29 m29Var = m29.d;
            vlfVar.I(bpyVar, uvhVar, null, m29Var, null, 0, 0, null, null, null, wceVar, (i2 >> 3) & 14, 0, 1012);
            wceVar = wceVar;
            if (function0 == null) {
                wceVar.F0(1855952901);
                wceVar.w(false);
            } else {
                wceVar.F0(1855952902);
                Object objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = new o1r(b2);
                    wceVar.R0(objO0);
                }
                o7l o7lVarJ0 = ut3.J0(vbh.S(l7lVar, (y3e) objO0), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                boolean z = ((i2 & 7168) == 2048) | ((i2 & 896) == 256);
                Object objO1 = wceVar.o0();
                if (z || objO1 == pk5Var) {
                    objO1 = new z87(function0, function1, (byte) 11);
                    wceVar.R0(objO1);
                }
                vlfVar.z(new xoy(R.string.offline_mode_toast_refresh_underlined), viy.Size200, androidx.compose.foundation.b.c(o7lVarJ0, false, null, null, (Function0) objO1, 15), m29Var, new uhy(6), 2, 2, null, null, null, wceVar, 1769520, 1920);
                wceVar = wceVar;
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d5p((Object) i1rVar, (Object) bpyVar, function0, (Object) function1, i, (byte) 27);
        }
    }

    public static final void n(pr4 pr4Var, Function1 function1, rk5 rk5Var, int i) {
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1436280459);
        int i2 = (wceVar.h(pr4Var) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        byte b2 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            b(wceVar, 0);
            t(pr4Var, function1, wceVar, i2 & 126);
            x(wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jyr(pr4Var, function1, i, b2);
        }
    }

    public static final void o(bbu bbuVar, Function1 function1, o7l o7lVar, String str, rk5 rk5Var, int i) {
        wce wceVar;
        String str2;
        String strD0;
        int i2;
        o7l o7lVar2;
        bbuVar.getClass();
        rau rauVar = bbuVar.a;
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(950264231);
        int i3 = i | (wceVar2.h(bbuVar) ? 4 : 2) | (wceVar2.j(function1) ? 32 : 16) | 1408;
        if (wceVar2.t0(i3 & 1, (i3 & 1171) != 1170)) {
            wceVar2.y0();
            int i4 = i & 1;
            l7l l7lVar = l7l.b;
            if (i4 == 0 || wceVar2.R()) {
                strD0 = uq50.d0(wceVar2, rauVar.getLabel());
                i2 = i3 & (-7169);
                o7lVar2 = l7lVar;
            } else {
                wceVar2.w0();
                strD0 = str;
                i2 = i3 & (-7169);
                o7lVar2 = o7lVar;
            }
            wceVar2.x();
            o7l o7lVarE = phw.e(o7lVar2, 1.0f);
            boolean z = bbuVar.b;
            put putVar = new put(1);
            boolean z2 = ((i2 & SyslogConstants.LOG_ALERT) == 32) | ((i2 & 14) == 4);
            Object objO0 = wceVar2.o0();
            if (z2 || objO0 == qk5.a) {
                objO0 = new lgt(function1, bbuVar, (byte) 20);
                wceVar2.R0(objO0);
            }
            o7l o7lVarS = mwr.S(o7lVarE, z, putVar, (Function1) objO0);
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar2, 54);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarS);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            o7l o7lVar3 = o7lVar2;
            vlf vlfVar = vlf.u;
            o7l o7lVarH0 = ut3.H0(l7lVar, 0.0f, y29.D, 1);
            bpy bpyVar = new bpy(rauVar.getLabel());
            mx8 mx8Var = zfx.a;
            wceVar = wceVar2;
            o7lVar = o7lVar3;
            vlfVar.I(bpyVar, o7lVarH0, null, l29.d, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 996);
            str2 = strD0;
            egc.z.i(str2, bbuVar.b, null, false, null, null, wceVar, 24576, 44);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            str2 = str;
        }
        o7l o7lVar4 = o7lVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xjr(bbuVar, function1, o7lVar4, str2, i, HttpConstants.CR);
        }
    }

    public static final void p(bbu bbuVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        bbuVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1771597791);
        int i2 = i | (wceVar.h(bbuVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | 384;
        byte b2 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            fb20 fb20Var = fb20.n;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            boolean z = bbuVar.b;
            boolean z2 = true;
            ofj ofjVar = al6.h;
            boolean z3 = (i2 & SyslogConstants.LOG_ALERT) == 32;
            if ((i2 & 14) != 4) {
                z2 = false;
            }
            boolean z4 = z3 | z2;
            Object objO0 = wceVar.o0();
            if (z4 || objO0 == qk5.a) {
                objO0 = new ngr(function1, bbuVar, (byte) 18);
                wceVar.R0(objO0);
            }
            fb20Var.w(z, (Function0) objO0, o7lVarE, false, ofjVar, null, false, szr.K(-1974744303, wceVar, new sau(bbuVar, b2)), wceVar, 12607488, SyslogConstants.LOG_AUDIT);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new n8q((Object) bbuVar, (Object) function1, (Object) o7lVar2, i, (byte) 28);
        }
    }

    public static final void q(boolean z, lf7 lf7Var, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        lf7Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-866530657);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.i(z) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(lf7Var) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarI = hzg.i(phw.e(l7lVar, 1.0f), pwt.b(y29.m));
            put putVar = new put(1);
            boolean z2 = (i3 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar.o0();
            if (z2 || objO0 == qk5.a) {
                objO0 = new aj7(lf7Var, (byte) 5);
                wceVar.R0(objO0);
            }
            o7l o7lVarS = mwr.S(o7lVarI, z, putVar, (Function1) objO0);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarS, ry8.d.d(wceVar), bb20.k);
            float f = y29.E;
            o7l o7lVarF0 = ut3.F0(o7lVarN, f);
            byte b2 = 25;
            idu iduVarA = hdu.a(new j42(f, true, new b31(b2)), jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarF0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            egc.z.i(uq50.d0(wceVar, R.string.custom_routes_routing_options_apply_new_edits_title), z, null, false, null, null, wceVar, ((i3 << 3) & SyslogConstants.LOG_ALERT) | 24576, 44);
            x05 x05VarA = v05.a(new j42(y29.A, true, new b31(b2)), jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            vlfVar.I(new bpy(R.string.custom_routes_routing_options_apply_new_edits_title), null, null, l29.d, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            vlfVar.I(new bpy(R.string.custom_routes_routing_options_apply_new_edits_subtitle), null, null, o29.d, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wf(z, (Object) lf7Var, (Object) o7lVar2, i, (byte) 11);
        }
    }

    public static final void r(o7l o7lVar, xxu xxuVar, gh5 gh5Var, rk5 rk5Var, int i) {
        xxuVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-477607972);
        View view = (View) wceVar.n(AndroidCompositionLocals_androidKt.f);
        wceVar.G0(-492369756);
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (objO0 == pk5Var) {
            objO0 = b.d(null, vlf.t);
            wceVar.R0(objO0);
        }
        wceVar.w(false);
        uhl uhlVar = (uhl) objO0;
        isg.f(Unit.a, new cc1((Object) xxuVar, (Object) uhlVar, (Object) view, (byte) 12), wceVar);
        wceVar.G0(1157296644);
        boolean zH = wceVar.h(uhlVar);
        Object objO1 = wceVar.o0();
        if (zH || objO1 == pk5Var) {
            objO1 = new xkh(uhlVar, (byte) 2);
            wceVar.R0(objO1);
        }
        wceVar.w(false);
        o7l o7lVarF = eo1.F(o7lVar, (Function1) objO1);
        wceVar.G0(733328855);
        uj3 uj3VarE = rj3.e(jy9.c, false, wceVar, 0);
        wceVar.G0(-1323940314);
        j39 j39Var = (j39) wceVar.n(lm5.h);
        huh huhVar = (huh) wceVar.n(lm5.n);
        zj20 zj20Var = (zj20) wceVar.n(lm5.t);
        jk5.j0.getClass();
        vuh vuhVar = ik5.b;
        gh5 gh5Var2 = new gh5(true, -2123382363, new hz6(o7lVarF, (byte) 1));
        wceVar.J0();
        if (wceVar.S) {
            wceVar.o(vuhVar);
        } else {
            wceVar.U0();
        }
        wceVar.y = false;
        h7z.f(wceVar, uj3VarE, ik5.g);
        h7z.f(wceVar, j39Var, ik5.e);
        h7z.f(wceVar, huhVar, ik5.h);
        h7z.f(wceVar, zj20Var, ik5.i);
        wceVar.y = wceVar.z >= 0;
        gh5Var2.invoke(new fiw(wceVar), wceVar, 0);
        wceVar.G0(2058660585);
        wceVar.G0(-2137368960);
        gh5Var.invoke(wceVar, Integer.valueOf((i >> 6) & 14));
        wceVar.w(false);
        wceVar.w(false);
        wceVar.w(true);
        wceVar.w(false);
        wceVar.w(false);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new lj9(o7lVar, xxuVar, gh5Var, i, (byte) 6);
    }

    public static final void s(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-552728017);
        int i2 = i | (wceVar.j(function0) ? 4 : 2) | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            o7l o7lVarF0 = ut3.F0(phw.e(o7lVar, 1.0f), y29.E);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarF0);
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
            jy9.r.A(new bpy(R.string.share_memory_share_button_label), null, function0, null, null, false, null, null, 0, 0, wceVar, ((i2 << 6) & 896) | 48, 4088);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ut(function0, o7lVar, i, HttpConstants.CR);
        }
    }

    public static final void t(pr4 pr4Var, Function1 function1, rk5 rk5Var, int i) {
        pr4 pr4Var2;
        Function1 function2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-546458733);
        int i2 = (wceVar.h(pr4Var) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            pr4Var2 = pr4Var;
            function2 = function1;
            elv.r.z(pr4Var2, new or4(1.0f, 5.0f), 3, function2, ut3.H0(l7l.b, 2.0f, 0.0f, 2), null, wceVar, (i2 & 14) | 200064 | ((i2 << 9) & 57344), 64);
        } else {
            pr4Var2 = pr4Var;
            function2 = function1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jyr(pr4Var2, function2, i, b2);
        }
    }

    public static final void u(xd30 xd30Var, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        float f;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-902242627);
        int i2 = (i & 6) == 0 ? i | (wceVar.h(xd30Var) ? 4 : 2) : i;
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        int i3 = i2 | 384;
        boolean z = false;
        boolean z2 = true;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            int i4 = i3 & 14;
            boolean z3 = i4 == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z3 || objO0 == pk5Var) {
                objO0 = b.b(0);
                wceVar.R0(objO0);
            }
            hqw hqwVar = (hqw) objO0;
            boolean zH = ((i3 & SyslogConstants.LOG_ALERT) == 32) | wceVar.h(hqwVar) | (i4 == 4);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new wrr(xd30Var, function0, hqwVar, (byte) 17);
                wceVar.R0(objO1);
            }
            Function0 function1 = (Function0) objO1;
            if (xd30Var != null) {
                if (xd30Var instanceof vd30) {
                    zfx.b.getClass();
                    f = y29.E;
                } else if (xd30Var instanceof ud30) {
                    zfx.b.getClass();
                    f = y29.F;
                } else if (xd30Var instanceof wd30) {
                    zfx.b.getClass();
                    f = y29.H;
                }
                l7l l7lVar = l7l.b;
                o7l o7lVarE = phw.e(l7lVar, 1.0f);
                boolean zE = (i4 == 4) | wceVar.e(f);
                Object objO2 = wceVar.o0();
                if (zE || objO2 == pk5Var) {
                    objO2 = new a1x(xd30Var, f);
                    wceVar.R0(objO2);
                }
                mok mokVar = (mok) objO2;
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarE);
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
                h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF, ik5.d);
                wceVar.F0(1602447460);
                for (tc30 tc30Var : xd30Var.a().b) {
                    String str = tc30Var.a;
                    String str2 = tc30Var.b;
                    yh6 yh6Var = ofj.h;
                    boolean zH2 = wceVar.h(function1);
                    Object objO3 = wceVar.o0();
                    if (zH2 || objO3 == pk5Var) {
                        objO3 = new zik(function1, (byte) 20);
                        wceVar.R0(objO3);
                    }
                    Function1 function2 = (Function1) objO3;
                    boolean zH3 = wceVar.h(function1);
                    Object objO4 = wceVar.o0();
                    if (zH3 || objO4 == pk5Var) {
                        objO4 = new zik(function1, (byte) 21);
                        wceVar.R0(objO4);
                    }
                    p45.b(str, str2, null, null, null, function2, (Function1) objO4, yh6Var, wceVar, 0, 6, 64124);
                    z = z;
                    z2 = z2;
                    pk5Var = pk5Var;
                    l7lVar = l7lVar;
                }
                wceVar.w(z);
                wceVar.w(z2);
                o7lVar2 = l7lVar;
            }
            k530.a();
            return;
        }
        wceVar.w0();
        o7lVar2 = o7lVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new let((byte) 15, i, o7lVar2, (Object) xd30Var, (Object) function0);
        }
    }

    public static final void v(yd30 yd30Var, Function0 function0, rk5 rk5Var, int i) {
        int i2;
        boolean z;
        vlf vlfVar;
        xd30 xd30Var = yd30Var.e;
        vlf vlfVar2 = vlf.u;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1806934566);
        if ((i & 48) == 0) {
            i2 = (wceVar.h(yd30Var) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function0) ? 256 : 128;
        }
        int i3 = i & 3072;
        l7l l7lVar = l7l.b;
        if (i3 == 0) {
            i2 |= wceVar.h(l7lVar) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1169) != 1168)) {
            zfx.b.getClass();
            float f = y29.F;
            o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, f * 2.0f, 0.0f, 0.0f, 13);
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 0);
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
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            int i4 = i2;
            j42 j42Var = new j42(f, true, new b31((byte) 25));
            o7l o7lVarH0 = ut3.H0(l7lVar, y29.E * 2.0f, 0.0f, 2);
            x05 x05VarA2 = v05.a(j42Var, ia3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarH0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            cpy cpyVar = yd30Var.c;
            yfx yfxVar = yd30Var.b.e;
            if (cpyVar == null) {
                wceVar.F0(784317772);
                wceVar.w(false);
                z = false;
                vlfVar = vlfVar2;
            } else {
                wceVar.F0(784317773);
                z = false;
                vlfVar = vlfVar2;
                vlfVar.I(cpyVar, null, null, yfxVar, uiy.Size150, 0, 0, null, null, null, wceVar, 24576, 0, 998);
                wceVar.w(false);
            }
            cpy cpyVar2 = yd30Var.d;
            if (cpyVar2 == null) {
                wceVar.F0(784599376);
                wceVar.w(z);
            } else {
                wceVar.F0(784599377);
                vlfVar.y(cpyVar2, null, null, yfxVar, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 998);
                wceVar.w(z);
            }
            wceVar.w(true);
            e78.d(wceVar, new uvh(1.0f, true));
            Continuation continuation = null;
            if (xd30Var != null) {
                wceVar.F0(1054569504);
                u(xd30Var, function0, null, wceVar, (i4 >> 3) & SyslogConstants.LOG_ALERT);
                wceVar.w(z);
            } else {
                wceVar.F0(1054717684);
                Unit unit = Unit.a;
                boolean z2 = (i4 & 896) == 256 ? true : z;
                Object objO0 = wceVar.o0();
                if (z2 || objO0 == qk5.a) {
                    objO0 = new mc5(function0, continuation, (byte) 17);
                    wceVar.R0(objO0);
                }
                isg.k(wceVar, unit, (Function2) objO0);
                wceVar.w(z);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nko(yd30Var, function0, i);
        }
    }

    public static final void w(apy apyVar, rk5 rk5Var, int i) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-925034693);
        int i2 = i | (wceVar2.h(apyVar) ? 4 : 2);
        if (wceVar2.t0(i2 & 1, (i2 & 3) != 2)) {
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar2, 48);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, l7l.b);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            wceVar = wceVar2;
            vlf.u.I(apyVar, null, null, null, uiy.Size200, 0, 0, null, null, null, wceVar, (i2 & 14) | 24576, 0, 1006);
            ofj ofjVar = ofj.p;
            ex8 ex8Var = ex8.w;
            mx8 mx8Var = zfx.a;
            ofjVar.h(ex8Var, "Star Rating", null, m8g.ExtraSmall, l29.d, wceVar, 3126, 4);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vk(apyVar, i);
        }
    }

    public static final void x(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2048866536);
        if (wceVar.t0(i & 1, i != 0)) {
            ofj ofjVar = al6.h;
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(o7lVarE, y29.A, 0.0f, 2);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new jtr((byte) 4);
                wceVar.R0(objO0);
            }
            p45.f(o7lVarH0, null, null, ofjVar, null, null, false, null, (Function1) objO0, wceVar, 805330944, 494);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wwp(i, (byte) 23);
        }
    }

    public static final void y(LayerPosition layerPosition, Function2 function2, rk5 rk5Var, int i) {
        layerPosition.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1402746538);
        b1 b1Var = wceVar.a;
        boolean z = b1Var instanceof toj;
        Unit unit = null;
        if ((z ? (toj) b1Var : null) != null) {
            dcs dcsVar = new dcs(layerPosition, HttpConstants.CR);
            wceVar.G0(-548224868);
            if (!z) {
                al6.s0();
                throw null;
            }
            wceVar.B0();
            if (wceVar.S) {
                wceVar.o(dcsVar);
            } else {
                wceVar.U0();
            }
            wceVar.G0(-490618790);
            if (function2 != null) {
                function2.invoke(wceVar, 0);
            }
            jwo.r(wceVar, false, true, false);
            unit = Unit.a;
        }
        if (unit == null) {
            k530.f("Illegal use of StyleLayerPosition composable outside of MapboxMapComposable");
            return;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new w41(layerPosition, function2, i, (byte) 17);
    }

    public static final void z(int i, String str, String str2, rk5 rk5Var, int i2, int i3) {
        String str3;
        int i4;
        String str4;
        String str5;
        str.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-111704171);
        int i5 = i2 | (wceVar.f(i) ? 4 : 2) | (wceVar.h(str) ? 32 : 16);
        int i6 = i3 & 4;
        if (i6 != 0) {
            i4 = i5 | 384;
            str3 = str2;
        } else {
            str3 = str2;
            i4 = i5 | (wceVar.h(str3) ? 256 : 128);
        }
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            String str6 = i6 != 0 ? null : str3;
            x05 x05VarA = v05.a(new j42(y29.E, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE);
            wceVar.J0();
            String str7 = str6;
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(i);
            uiy uiyVar = uiy.Size200;
            mx8 mx8Var = zfx.a;
            l29 l29Var = l29.d;
            float f = qbi.b;
            int i7 = i4;
            vlfVar.t(bpyVar, uiyVar, null, false, null, new tbi(0, f, 0), null, l29Var, null, null, 0, 0, null, 0, wceVar, 48, 0, 32476);
            apy apyVar = new apy(str);
            o29 o29Var = o29.d;
            tbi tbiVar = new tbi(0, f, 0);
            boolean z = ((i7 & SyslogConstants.LOG_ALERT) == 32) | ((i7 & 896) == 256);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                str5 = str7;
                objO0 = new uf(str5, str, (byte) 7);
                wceVar.R0(objO0);
            } else {
                str5 = str7;
            }
            vlfVar.t(apyVar, uiyVar, yhv.c(l7lVar, false, (Function1) objO0), false, null, tbiVar, null, o29Var, null, null, 0, 0, null, 0, wceVar, 48, 0, 32472);
            wceVar = wceVar;
            wceVar.w(true);
            jy9.t.D(null, null, 0.0f, wceVar, 0, 7);
            wceVar.w(true);
            str4 = str5;
        } else {
            wceVar.w0();
            str4 = str3;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new i32(str, i, i2, i3, str4);
        }
    }
}
