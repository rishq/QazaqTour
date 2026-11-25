package defpackage;

import android.content.Context;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.invalid.localmunity.feedpages.CommunityFeedPagesFragment;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class oa implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ oa(gh5 gh5Var, gh5 gh5Var2, o7l o7lVar, o7l o7lVar2, int i) {
        this.b = (byte) 29;
        this.c = gh5Var;
        this.d = gh5Var2;
        this.f = o7lVar;
        this.e = o7lVar2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        String strName;
        String strValueOf;
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        byte b2 = 2;
        Object obj3 = this.e;
        Object obj4 = this.f;
        Object obj5 = this.d;
        Object obj6 = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                k4q.a((za) obj6, (ufx) obj5, (Function0) obj3, (o7l) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 1:
                final Function1 function1 = (Function1) obj6;
                final fj fjVar = (fj) obj5;
                final Function1 function2 = (Function1) obj3;
                final Function1 function3 = (Function1) obj4;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ja3 ja3Var = jy9.m;
                    boolean zH = wceVar.h(function1) | wceVar.h(fjVar);
                    Object objO0 = wceVar.o0();
                    if (zH || objO0 == pk5Var) {
                        final boolean z2 = false ? 1 : 0;
                        objO0 = new Function0() { // from class: ej
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b3 = z2;
                                fj fjVar2 = fjVar;
                                Function1 function4 = function1;
                                switch (b3) {
                                    case 0:
                                        function4.invoke(Long.valueOf(fjVar2.a));
                                        break;
                                    case 1:
                                        if (function4 != null) {
                                            function4.invoke(Long.valueOf(fjVar2.a));
                                        }
                                        break;
                                    default:
                                        if (function4 != null) {
                                            function4.invoke(Long.valueOf(fjVar2.a));
                                        }
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar.R0(objO0);
                    }
                    l7l l7lVar = l7l.b;
                    o7l o7lVarC = b.c(l7lVar, false, null, null, (Function0) objO0, 15);
                    idu iduVarA = hdu.a(al6.b, ja3Var, wceVar, 48);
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
                    pcg pcgVar = new pcg((Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
                    pcgVar.c = fjVar.b;
                    rcg rcgVarA = pcgVar.a();
                    if (0.25f <= 0.0d) {
                        emg.a("invalid weight; must be greater than zero");
                    }
                    uvh uvhVar = new uvh(0.25f > Float.MAX_VALUE ? Float.MAX_VALUE : 0.25f, true);
                    mx8 mx8Var = zfx.a;
                    p45.c(rcgVarA, null, yg8.n(uvhVar, wy8.d.d(wceVar), bb20.k), null, ofj.g, wceVar, 1572912, 4024);
                    if (0.75f <= 0.0d) {
                        emg.a("invalid weight; must be greater than zero");
                    }
                    o7l o7lVarF0 = ut3.F0(phw.c(new uvh(0.75f > Float.MAX_VALUE ? Float.MAX_VALUE : 0.75f, true), 1.0f), 16.0f);
                    x05 x05VarA = v05.a(al6.g, jy9.o, wceVar, 6);
                    int iHashCode2 = Long.hashCode(wceVar.T);
                    q2q q2qVarP2 = wceVar.p();
                    o7l o7lVarF2 = e78.F(wceVar, o7lVarF0);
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
                    e250.w(fjVar.c, fjVar.d, wceVar, 0);
                    zfx.b.getClass();
                    e78.d(wceVar, phw.n(l7lVar, y29.C));
                    e250.C(0, wceVar, null, fjVar.e, fjVar.f);
                    wceVar.w(true);
                    g4l g4lVar = fjVar.g;
                    if (Intrinsics.f(g4lVar, e4l.a)) {
                        wceVar.F0(-1555829424);
                        wceVar.w(false);
                    } else {
                        if (!(g4lVar instanceof f4l)) {
                            throw yjx.p(wceVar, -1555831581, false);
                        }
                        wceVar.F0(-985988310);
                        f4l f4lVar = (f4l) g4lVar;
                        boolean z3 = f4lVar.a;
                        pm9 pm9Var = f4lVar.b;
                        boolean zH2 = wceVar.h(function2) | wceVar.h(fjVar);
                        Object objO1 = wceVar.o0();
                        if (zH2 || objO1 == pk5Var) {
                            final byte b3 = 1;
                            objO1 = new Function0() { // from class: ej
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    byte b4 = b3;
                                    fj fjVar2 = fjVar;
                                    Function1 function4 = function2;
                                    switch (b4) {
                                        case 0:
                                            function4.invoke(Long.valueOf(fjVar2.a));
                                            break;
                                        case 1:
                                            if (function4 != null) {
                                                function4.invoke(Long.valueOf(fjVar2.a));
                                            }
                                            break;
                                        default:
                                            if (function4 != null) {
                                                function4.invoke(Long.valueOf(fjVar2.a));
                                            }
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar.R0(objO1);
                        }
                        Function0 function0 = (Function0) objO1;
                        boolean zH3 = wceVar.h(function3) | wceVar.h(fjVar);
                        Object objO2 = wceVar.o0();
                        if (zH3 || objO2 == pk5Var) {
                            final byte b4 = 2;
                            objO2 = new Function0() { // from class: ej
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    byte b5 = b4;
                                    fj fjVar2 = fjVar;
                                    Function1 function4 = function3;
                                    switch (b5) {
                                        case 0:
                                            function4.invoke(Long.valueOf(fjVar2.a));
                                            break;
                                        case 1:
                                            if (function4 != null) {
                                                function4.invoke(Long.valueOf(fjVar2.a));
                                            }
                                            break;
                                        default:
                                            if (function4 != null) {
                                                function4.invoke(Long.valueOf(fjVar2.a));
                                            }
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar.R0(objO2);
                        }
                        e250.e(z3, pm9Var, function0, (Function0) objO2, wceVar, 0);
                        wceVar.w(false);
                    }
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 2:
                tfg tfgVar = (tfg) obj6;
                tfg tfgVar2 = (tfg) obj5;
                g6d g6dVar = (g6d) obj3;
                final Function1 function4 = (Function1) obj4;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    for (final sv1 sv1Var : tfgVar.b) {
                        if (tfgVar2 == null || !tfgVar2.b.isEmpty()) {
                            Iterator it = tfgVar2.b.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z = false;
                                } else if (gz1.a(((sv1) it.next()).a, sv1Var.a)) {
                                    z = true;
                                }
                            }
                        } else {
                            z = false;
                        }
                        boolean zH4 = wceVar2.h(function4) | wceVar2.h(sv1Var);
                        Object objO3 = wceVar2.o0();
                        Object obj7 = objO3;
                        if (zH4 || objO3 == pk5Var) {
                            final boolean z4 = false ? 1 : 0;
                            Function0 function5 = new Function0() { // from class: lv1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    switch (z4) {
                                        case 0:
                                            function4.invoke(new jt1(sv1Var.a));
                                            break;
                                        default:
                                            function4.invoke(new tt1(sv1Var.a));
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar2.R0(function5);
                            obj7 = function5;
                        }
                        Function0 function6 = (Function0) obj7;
                        boolean zH5 = wceVar2.h(function4) | wceVar2.h(sv1Var);
                        Object objO4 = wceVar2.o0();
                        if (zH5 || objO4 == pk5Var) {
                            final byte b5 = 1;
                            objO4 = new Function0() { // from class: lv1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    switch (b5) {
                                        case 0:
                                            function4.invoke(new jt1(sv1Var.a));
                                            break;
                                        default:
                                            function4.invoke(new tt1(sv1Var.a));
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar2.R0(objO4);
                        }
                        si3.b(sv1Var, g6dVar, z, function6, (Function0) objO4, null, wceVar2, 0);
                    }
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 3:
                ((Integer) obj2).getClass();
                oie.d((qz1) obj6, (Function0) obj3, (Function0) obj5, (o7l) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 4:
                ((Integer) obj2).getClass();
                ((gsv) obj6).q((Function0) obj3, (Function0) obj5, (Function0) obj4, (rk5) obj, p45.i0(3073));
                return Unit.a;
            case 5:
                ((Integer) obj2).getClass();
                c0f.c((b42) obj6, (u22) obj5, (ahz) obj3, (dol) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 6:
                ((Integer) obj2).getClass();
                nn1.c((cpy) obj6, (ufx) obj5, (uiy) obj3, (o7l) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 7:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                nhg nhgVar = (nhg) obj2;
                h03 h03Var = (h03) ((uhl) obj5).getValue();
                yz2 yz2Var = (yz2) ((uhl) obj3).getValue();
                c0n c0nVar = (c0n) ((uhl) obj4).getValue();
                h03Var.getClass();
                yz2Var.getClass();
                c0nVar.getClass();
                tfj tfjVarA = ((zz2) obj6).a.a();
                Pair pair = new Pair("feedback_is_accurate", bool);
                if (nhgVar == null || (strName = nhgVar.name()) == null) {
                    strName = "none";
                }
                Pair pair2 = new Pair("feedback_reason", strName);
                String strA = tos.a.b(h03Var.getClass()).A();
                if (strA == null) {
                    strA = "unknown";
                }
                Pair pair3 = new Pair("bw_state", strA);
                Double d = yz2Var.a;
                if (d == null || (strValueOf = String.valueOf(d.doubleValue())) == null) {
                    strValueOf = "null";
                }
                tfjVarA.l("BandwidthFeedback", "Internal tester bandwidth accuracy feedback", sjk.e(pair, pair2, pair3, new Pair("bw_current_kbps", strValueOf), new Pair("bw_last_5_samples_kbps", yz2Var.e.toString()), new Pair("bw_sample_count", Integer.valueOf(yz2Var.b)), new Pair("bw_failure_count", Integer.valueOf(yz2Var.c)), new Pair("bw_min_bytes_for_sample", Long.valueOf(c0nVar.a)), new Pair("bw_new_sample_weight", Double.valueOf(c0nVar.b)), new Pair("bw_ramp_up_sample_count", Integer.valueOf(c0nVar.c)), new Pair("bw_min_samples_before_change", Integer.valueOf(c0nVar.d)), new Pair("bw_minimum_bandwidth_to_sample", Double.valueOf(c0nVar.e)), new Pair("bw_descend_to_low_kbps", Double.valueOf(c0nVar.f)), new Pair("bw_ascend_to_moderate_kbps", Double.valueOf(c0nVar.g)), new Pair("bw_descend_to_moderate_kbps", Double.valueOf(c0nVar.h)), new Pair("bw_ascend_to_normal_kbps", Double.valueOf(c0nVar.i))), luv.b(pfj.a));
                return Unit.a;
            case 8:
                o7l o7lVar = (o7l) obj4;
                uhl uhlVar = (uhl) obj6;
                gh5 gh5Var = (gh5) obj5;
                n83 n83Var = (n83) obj3;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    Object objO5 = wceVar3.o0();
                    if (objO5 == pk5Var) {
                        objO5 = new vf(uhlVar, (byte) 9);
                        wceVar3.R0(objO5);
                    }
                    o7l o7lVarF3 = eo1.F(o7lVar, (Function1) objO5);
                    mok mokVarC = rj3.c(jy9.c, true);
                    int iHashCode3 = Long.hashCode(wceVar3.T);
                    q2q q2qVarP3 = wceVar3.p();
                    o7l o7lVarF4 = e78.F(wceVar3, o7lVarF3);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar3.J0();
                    if (wceVar3.S) {
                        wceVar3.o(vuhVar2);
                    } else {
                        wceVar3.U0();
                    }
                    h7z.f(wceVar3, mokVarC, ik5.g);
                    h7z.f(wceVar3, q2qVarP3, ik5.f);
                    h7z.f(wceVar3, Integer.valueOf(iHashCode3), ik5.j);
                    h7z.e(wceVar3, ik5.k);
                    h7z.f(wceVar3, o7lVarF4, ik5.d);
                    gh5Var.invoke(wceVar3, 0);
                    Object objO6 = wceVar3.o0();
                    if (objO6 == pk5Var) {
                        objO6 = new k9(uhlVar, HttpConstants.CR);
                        wceVar3.R0(objO6);
                    }
                    n83Var.b((Function0) objO6, wceVar3, 6);
                    wceVar3.w(true);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 9:
                ((Integer) obj2).getClass();
                nh60.b((wd4) obj6, (Function1) obj5, (Function1) obj3, (o7l) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 10:
                ((Integer) obj2).getClass();
                xd4.b((rd4) obj6, (Function0) obj3, (Function0) obj5, (o7l) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 11:
                ((Integer) obj2).getClass();
                wq60.d((String) obj6, (tfg) obj5, (Function2) obj3, (o7l) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 12:
                ((Integer) obj2).getClass();
                pjf.e((ArrayList) obj6, (Function1) obj5, (Function1) obj3, (o7l) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 13:
                o7l o7lVar2 = (o7l) obj4;
                Function1 function7 = (Function1) obj6;
                x1a x1aVar = (x1a) obj5;
                nq4 nq4Var = (nq4) obj3;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    ka3 ka3Var = jy9.g;
                    o7l o7lVarN = yg8.n(jq6.n(1.0f, o7lVar2, false), ((ufx) function7.invoke(x1aVar)).a(wceVar4, 0).a, pwt.a);
                    mok mokVarC2 = rj3.c(ka3Var, false);
                    int iHashCode4 = Long.hashCode(wceVar4.T);
                    q2q q2qVarP4 = wceVar4.p();
                    o7l o7lVarF5 = e78.F(wceVar4, o7lVarN);
                    jk5.j0.getClass();
                    vuh vuhVar3 = ik5.b;
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(vuhVar3);
                    } else {
                        wceVar4.U0();
                    }
                    h7z.f(wceVar4, mokVarC2, ik5.g);
                    h7z.f(wceVar4, q2qVarP4, ik5.f);
                    h7z.b(wceVar4, Integer.valueOf(iHashCode4), ik5.j);
                    h7z.e(wceVar4, ik5.k);
                    h7z.f(wceVar4, o7lVarF5, ik5.d);
                    ofj ofjVar = ofj.p;
                    x8g source = nq4Var.getSource();
                    m8g m8gVar = m8g.Small;
                    mx8 mx8Var2 = zfx.a;
                    ofjVar.o(source, null, null, m8gVar, l29.d, wceVar4, 3120, 4);
                    wceVar4.w(true);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 14:
                CommunityFeedPagesFragment communityFeedPagesFragment = (CommunityFeedPagesFragment) obj6;
                w5x w5xVar = (w5x) obj5;
                w5x w5xVar2 = (w5x) obj3;
                w5x w5xVar3 = (w5x) obj4;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                s2l s2lVar = CommunityFeedPagesFragment.B;
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    boolean z5 = ((Boolean) w5xVar.getValue()).booleanValue() || ((u1o) w5xVar2.getValue()).c;
                    o7l o7lVarJ0 = ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, 36.0f, 7);
                    i1r i1rVar = (i1r) w5xVar3.getValue();
                    i75 i75VarC0 = communityFeedPagesFragment.c0();
                    boolean zJ = wceVar5.j(i75VarC0);
                    Object objO7 = wceVar5.o0();
                    if (zJ || objO7 == pk5Var) {
                        objO7 = new jg2(0, i75VarC0, i75.class, "onRetryConnectionClicked", "onRetryConnectionClicked()V", 0, (byte) 16);
                        wceVar5.R0(objO7);
                    }
                    dfh dfhVar = ((u1o) w5xVar2.getValue()).b ? (dfh) objO7 : null;
                    i75 i75VarC1 = communityFeedPagesFragment.c0();
                    boolean zJ2 = wceVar5.j(i75VarC1);
                    Object objO8 = wceVar5.o0();
                    if (zJ2 || objO8 == pk5Var) {
                        objO8 = new ft4(1, i75VarC1, i75.class, "onOfflineNotificationShown", "onOfflineNotificationShown(Z)V", 0, (byte) 5);
                        wceVar5.R0(objO8);
                    }
                    dfh dfhVar2 = (dfh) objO8;
                    boolean zJ3 = wceVar5.j(communityFeedPagesFragment);
                    Object objO9 = wceVar5.o0();
                    if (zJ3 || objO9 == pk5Var) {
                        objO9 = new w65(communityFeedPagesFragment, b2);
                        wceVar5.R0(objO9);
                    }
                    tsi.h(z5, (Function0) objO9, o7lVarJ0, false, i1rVar, (Function0) dfhVar, null, (Function1) dfhVar2, wceVar5, 384, 72);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 15:
                ((Integer) obj2).getClass();
                sao.i((sb9) obj6, (Function0) obj3, (Function0) obj5, (Function0) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 16:
                ((Integer) obj2).getClass();
                sao.y((da9) obj6, (Function0) obj3, (Function0) obj5, (Function0) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 17:
                ba9 ba9Var = (ba9) obj6;
                pz5 pz5Var = (pz5) obj5;
                Function0 function8 = (Function0) obj3;
                Function0 function9 = (Function0) obj4;
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var6;
                if (!wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    wceVar6.w0();
                } else if (ba9Var.c) {
                    wceVar6.F0(1285260590);
                    jy9 jy9Var = jy9.t;
                    zfx.b.getClass();
                    jy9Var.C(ut3.H0(l7l.b, 0.0f, y29.D, 1), null, 0.0f, wceVar6, 0, 6);
                    hvo.b(pz5Var.h, ba9Var.d, function8, function9, wceVar6, 0);
                    wceVar6.w(false);
                } else {
                    wceVar6.F0(1285168768);
                    wceVar6.w(false);
                }
                return Unit.a;
            case 18:
                ((Integer) obj2).getClass();
                ((egc) obj6).n(p45.i0(1), (rk5) obj, (o7l) obj4, (cpy) obj5, (cpy) obj3);
                return Unit.a;
            case 19:
                ((Integer) obj2).getClass();
                iym.f((d17) obj6, (Function0) obj3, (Function0) obj5, (Function1) obj4, (rk5) obj, p45.i0(49));
                return Unit.a;
            case 20:
                ((Integer) obj2).getClass();
                sao.f((n37) obj6, (m37) obj5, (o37) obj3, (Function1) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 21:
                ((Integer) obj2).getClass();
                c5q.c((tfg) obj6, (Function0) obj3, (Function1) obj5, (o7l) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 22:
                ((Integer) obj2).getClass();
                cvt.e((r87) obj6, (h99) obj5, (t77) obj3, (o7l) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 23:
                ((Integer) obj2).getClass();
                tb20.e((t87) obj6, (i6r) obj5, (t77) obj3, (o7l) obj4, (rk5) obj, p45.i0(65));
                return Unit.a;
            case 24:
                ((Integer) obj2).getClass();
                hj30.f((w5x) obj6, (Function0) obj3, (Function1) obj5, (gh5) obj4, (rk5) obj, p45.i0(3073));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                rj7 rj7Var = (rj7) obj6;
                w5x w5xVar4 = (w5x) obj5;
                lf7 lf7Var = (lf7) obj3;
                Function1 function10 = (Function1) obj4;
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    gn1.h(rj7Var, w5xVar4, lf7Var, function10, null, wceVar7, 0);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Integer) obj2).getClass();
                gn1.f((ag7) obj6, (w5x) obj5, (Function0) obj3, (o7l) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Integer) obj2).getClass();
                gn1.z((Function1) obj6, (tfg) obj5, (rj7) obj3, (o7l) obj4, (rk5) obj, p45.i0(3079));
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Integer) obj2).getClass();
                gn1.g((rj7) obj6, (uj7) obj5, (f8x) obj3, (o7l) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            default:
                ((Integer) obj2).getClass();
                gn1.j((gh5) obj6, (gh5) obj5, (o7l) obj4, (o7l) obj3, (rk5) obj, p45.i0(3127));
                return Unit.a;
        }
    }

    public /* synthetic */ oa(egc egcVar, o7l o7lVar, cpy cpyVar, cpy cpyVar2, int i) {
        this.b = (byte) 18;
        this.c = egcVar;
        this.f = o7lVar;
        this.d = cpyVar;
        this.e = cpyVar2;
    }

    public /* synthetic */ oa(o7l o7lVar, Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.f = o7lVar;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ oa(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ oa(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ oa(Object obj, Function0 function0, b4e b4eVar, Object obj2, int i, byte b) {
        this.b = b;
        this.c = obj;
        this.e = function0;
        this.d = b4eVar;
        this.f = obj2;
    }
}
