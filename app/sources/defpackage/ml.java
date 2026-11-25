package defpackage;

import android.content.Context;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.alltrails.R;
import com.alltrails.shared.tooltips.domain.Tooltip;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ml implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ml(trw trwVar, Function0 function0, Function0 function1, boolean z) {
        this.b = (byte) 8;
        this.f = trwVar;
        this.d = function0;
        this.e = function1;
        this.c = z;
    }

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
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z;
        boolean z2;
        float f;
        byte b = this.b;
        byte b2 = 18;
        l7l l7lVar = l7l.b;
        boolean z3 = this.c;
        pk5 pk5Var = qk5.a;
        byte b3 = 16;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.f;
        switch (b) {
            case 0:
                Function0 function0 = (Function0) obj5;
                ncr ncrVar = (ncr) obj6;
                Function0 function1 = (Function0) obj4;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ja3 ja3Var = jy9.m;
                    zfx.b.getClass();
                    idu iduVarA = hdu.a(new j42(y29.D, true, new b31((byte) 25)), ja3Var, wceVar, 48);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarC = l7l.b;
                    o7l o7lVarF = e78.F(wceVar, o7lVarC);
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
                    rzi.i(0, wceVar, null, function0, z3);
                    if (!((Boolean) wceVar.n(jog.a)).booleanValue()) {
                        o7lVarC = c4z.c(o7lVarC, a.c(Tooltip.Activity.ProfileMoved.INSTANCE), new f4z(), null, false, 12);
                    }
                    szi.j(ncrVar, function1, o7lVarC, null, wceVar, 0);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                wu5 wu5Var = (wu5) obj4;
                Function0 function2 = (Function0) obj5;
                uhl uhlVar = (uhl) obj6;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    vu5 vu5Var = wu5Var instanceof vu5 ? (vu5) wu5Var : null;
                    bpy bpyVar = vu5Var != null ? vu5Var.a : null;
                    if (bpyVar == null) {
                        wceVar2.F0(17360338);
                        wceVar2.w(false);
                    } else {
                        wceVar2.F0(17360339);
                        Object objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            objO0 = u.d(wceVar2);
                        }
                        lgl lglVar = (lgl) objO0;
                        cso csoVar = new cso(16.0f, 16.0f, 16.0f, 16.0f);
                        boolean zI = wceVar2.i(z3) | wceVar2.h(function2);
                        Object objO1 = wceVar2.o0();
                        if (zI || objO1 == pk5Var) {
                            objO1 = new rb2(z3, function2, uhlVar, (byte) 1);
                            wceVar2.R0(objO1);
                        }
                        k71.b((Function0) objO1, null, false, csoVar, lglVar, szr.K(-653699518, wceVar2, new pu5(bpyVar, (byte) 0)), wceVar2, 224256, 6);
                        wceVar2.w(false);
                    }
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 2:
                tn5 tn5Var = (tn5) obj6;
                Function0 function3 = (Function0) obj5;
                Function0 function4 = (Function0) obj4;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((ek3) obj).getClass();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    float f2 = y29.G;
                    l7l l7lVar2 = l7l.b;
                    o7l o7lVarJ0 = ut3.J0(l7lVar2, f2, f2, f2, 0.0f, 8);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar3, 0);
                    int iHashCode2 = Long.hashCode(wceVar3.T);
                    q2q q2qVarP2 = wceVar3.p();
                    o7l o7lVarF2 = e78.F(wceVar3, o7lVarJ0);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar3.J0();
                    if (wceVar3.S) {
                        wceVar3.o(vuhVar2);
                    } else {
                        wceVar3.U0();
                    }
                    h7z.f(wceVar3, x05VarA, ik5.g);
                    h7z.f(wceVar3, q2qVarP2, ik5.f);
                    h7z.b(wceVar3, Integer.valueOf(iHashCode2), ik5.j);
                    h7z.e(wceVar3, ik5.k);
                    h7z.f(wceVar3, o7lVarF2, ik5.d);
                    o7l o7lVarJ1 = ut3.J0(l7lVar2, 0.0f, 0.0f, 0.0f, y29.H, 7);
                    sn5 sn5Var = tn5Var.e;
                    tfg tfgVar = tn5Var.c;
                    v5g.k(sn5Var.getTextColor(), tn5Var.f, o7lVarJ1, this.c, wceVar3, 0, 0);
                    wceVar3.F0(-572222367);
                    int i = 0;
                    for (Object obj7 : tfgVar.b) {
                        int i2 = i + 1;
                        if (i < 0) {
                            iz4.p();
                            throw null;
                        }
                        rn5 rn5Var = (rn5) obj7;
                        oy2.j(rn5Var, rn5Var instanceof qn5, function3, tn5Var.e, wceVar3, 0);
                        if (i < tfgVar.b.size() - 1) {
                            wceVar3.F0(94666507);
                            oy2.m(wceVar3, 0);
                            wceVar3.w(false);
                        } else {
                            wceVar3.F0(94713596);
                            wceVar3.w(false);
                        }
                        i = i2;
                    }
                    wceVar3.w(false);
                    b39.a(sao.z((Context) wceVar3.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(750090780, wceVar3, new lk7(tn5Var, function4, b2)), wceVar3, 3120, 4);
                    wceVar3.w(true);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 3:
                tfg tfgVar2 = (tfg) obj5;
                uab uabVar = (uab) obj4;
                Integer num = (Integer) obj6;
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((s6w) obj).getClass();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    WeakHashMap weakHashMap = p530.x;
                    float fA = uq50.j(wsy.a(wceVar4).e, wceVar4).a();
                    l7l l7lVar3 = l7l.b;
                    o7l o7lVarX = p45.X(ut3.J0(l7lVar3, 0.0f, 0.0f, 0.0f, fA, 7), hbb.b, null);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode3 = Long.hashCode(wceVar4.T);
                    q2q q2qVarP3 = wceVar4.p();
                    o7l o7lVarF3 = e78.F(wceVar4, o7lVarX);
                    jk5.j0.getClass();
                    vuh vuhVar3 = ik5.b;
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(vuhVar3);
                    } else {
                        wceVar4.U0();
                    }
                    h7z.f(wceVar4, mokVarC, ik5.g);
                    h7z.f(wceVar4, q2qVarP3, ik5.f);
                    h7z.b(wceVar4, Integer.valueOf(iHashCode3), ik5.j);
                    h7z.e(wceVar4, ik5.k);
                    h7z.f(wceVar4, o7lVarF3, ik5.d);
                    hbb.b(tfgVar2, uabVar, this.c, null, wceVar4, 0);
                    boolean zJ = wceVar4.j(uabVar);
                    Object objO2 = wceVar4.o0();
                    if (zJ || objO2 == pk5Var) {
                        z7b z7bVar = new z7b(0, uabVar, uab.class, "onShowTrailsCtaClicked", "onShowTrailsCtaClicked()V", 0, (byte) 3);
                        wceVar4.R0(z7bVar);
                        objO2 = z7bVar;
                    }
                    hbb.m(num, (Function0) ((dfh) objO2), fk3.a.a(l7lVar3, jy9.j), wceVar4, 0);
                    wceVar4.w(true);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 4:
                bpy bpyVar2 = (bpy) obj4;
                pm9 pm9Var = (pm9) obj6;
                Function0 function5 = (Function0) obj5;
                rk5 rk5Var5 = (rk5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    String strC = bpyVar2.c(wceVar5, 0);
                    l7l l7lVar4 = l7l.b;
                    if (z3) {
                        wceVar5.F0(352203064);
                        mx8 mx8Var = zfx.a;
                        py8 py8Var = py8.d;
                        a8g a8gVar = a8g.MEDIUM;
                        zfx.b.getClass();
                        o7l o7lVarX2 = isg.X(ut3.J0(l7lVar4, 0.0f, 0.0f, 0.0f, y29.E, 7), 4.0f, pwt.a, false, 28);
                        boolean zH = wceVar5.h(strC);
                        Object objO3 = wceVar5.o0();
                        if (zH || objO3 == pk5Var) {
                            objO3 = new uk(strC, (byte) 29);
                            wceVar5.R0(objO3);
                        }
                        yg8.f(pm9Var, py8Var, a8gVar, function5, e78.T(yhv.c(o7lVarX2, true, (Function1) objO3), "downloadAreaButton"), false, wceVar5, 384, 32);
                        wceVar5.w(false);
                    } else {
                        wceVar5.F0(352912344);
                        zfx.a.getClass();
                        mx8 mx8Var2 = mx8.a;
                        dx8 dx8Var = dx8.r;
                        zfx.b.getClass();
                        pjf.o(dx8Var, strC, function5, e78.T(ut3.J0(l7lVar4, 0.0f, 0.0f, 0.0f, y29.E, 7), "downloadAreaButton"), false, wceVar5, 24576, 0);
                        wceVar5.w(false);
                    }
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 5:
                o7l o7lVar = (o7l) obj4;
                bpy bpyVar3 = (bpy) obj6;
                Function0 function6 = (Function0) obj5;
                rk5 rk5Var6 = (rk5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ex8 ex8Var = ex8.i;
                ofj ofjVar = ofj.p;
                ((iwh) obj).getClass();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    ja3 ja3Var2 = jy9.m;
                    o7l o7lVarE = phw.e(o7lVar, 1.0f);
                    zfx.b.getClass();
                    o7l o7lVarJ2 = ut3.J0(o7lVarE, 0.0f, y29.E, 0.0f, 0.0f, 13);
                    idu iduVarA2 = hdu.a(al6.b, ja3Var2, wceVar6, 48);
                    int iHashCode4 = Long.hashCode(wceVar6.T);
                    q2q q2qVarP4 = wceVar6.p();
                    o7l o7lVarF4 = e78.F(wceVar6, o7lVarJ2);
                    jk5.j0.getClass();
                    vuh vuhVar4 = ik5.b;
                    wceVar6.J0();
                    if (wceVar6.S) {
                        wceVar6.o(vuhVar4);
                    } else {
                        wceVar6.U0();
                    }
                    h7z.f(wceVar6, iduVarA2, ik5.g);
                    h7z.f(wceVar6, q2qVarP4, ik5.f);
                    h7z.b(wceVar6, Integer.valueOf(iHashCode4), ik5.j);
                    h7z.e(wceVar6, ik5.k);
                    h7z.f(wceVar6, o7lVarF4, ik5.d);
                    vlf.u.y(bpyVar3, new uvh(1.0f, true), null, null, riy.Size200, null, null, 0, 0, null, wceVar6, 24576, 0, 1004);
                    if (z3) {
                        wceVar6.F0(588863247);
                        l7l l7lVar5 = l7l.b;
                        if (function6 != null) {
                            wceVar6.F0(588934826);
                            zfx.a.getClass();
                            mx8 mx8Var3 = mx8.a;
                            z = false;
                            ofjVar.o(ex8Var, uq50.d0(wceVar6, R.string.button_more_info_content_description), e78.T(b.c(l7lVar5, false, null, new put(0), function6, 11), "GridMenu.InfoButton"), m8g.ExtraSmall, null, wceVar6, 3072, 16);
                            wceVar6.w(false);
                        } else {
                            wceVar6.F0(589444621);
                            zfx.a.getClass();
                            mx8 mx8Var4 = mx8.a;
                            ofjVar.o(ex8Var, null, a930.k(l7lVar5, 0.0f), m8g.ExtraSmall, null, wceVar6, 3504, 16);
                            z = false;
                            wceVar6.w(false);
                        }
                        wceVar6.w(z);
                    } else {
                        wceVar6.F0(589724303);
                        wceVar6.w(false);
                    }
                    wceVar6.w(true);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 6:
                Function0 function7 = (Function0) obj5;
                Function0 function8 = (Function0) obj4;
                uhl uhlVar2 = (uhl) obj6;
                rk5 rk5Var7 = (rk5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    boolean z4 = this.c;
                    boolean zI2 = wceVar7.i(z4) | wceVar7.h(function7) | wceVar7.h(function8);
                    Object objO4 = wceVar7.o0();
                    if (zI2 || objO4 == pk5Var) {
                        objO4 = new ke7((byte) 1, function8, function7, uhlVar2, z4);
                        wceVar7.R0(objO4);
                    }
                    k71.b((Function0) objO4, null, false, null, null, szr.K(-344417979, wceVar7, new u6f(z4, (byte) 0)), wceVar7, 196608, 30);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 7:
                Function1 function9 = (Function1) obj5;
                a1o a1oVar = (a1o) obj4;
                mex mexVar = (mex) obj6;
                rk5 rk5Var8 = (rk5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    syi.l(new apy("Mapbox Debug Tools"), null, false, false, szr.K(1422248859, wceVar8, new mdk(function9, z3)), wceVar8, 24960, 10);
                    syi.l(new apy("Offline Map Data"), null, false, false, szr.K(833409924, wceVar8, new voh(a1oVar, function9, b2)), wceVar8, 24960, 10);
                    syi.l(new apy("Map Styles and Tilesets"), null, false, false, szr.K(-1750906525, wceVar8, new voh(mexVar, function9, (byte) 19)), wceVar8, 24960, 10);
                    syi.l(new apy("Other Map Tools"), null, false, false, szr.K(-40255678, wceVar8, new de(function9, b3)), wceVar8, 24960, 10);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case 8:
                trw trwVar = (trw) obj6;
                Function0 function10 = (Function0) obj5;
                Function0 function11 = (Function0) obj4;
                rk5 rk5Var9 = (rk5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((agd) obj).getClass();
                wce wceVar9 = (wce) rk5Var9;
                if (wceVar9.t0(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    jy9 jy9Var = jy9.r;
                    bpy bpyVar4 = new bpy(R.string.cancel);
                    bpy bpyVar5 = new bpy(R.string.cancel);
                    boolean zH2 = wceVar9.h(trwVar) | wceVar9.h(function10);
                    Object objO5 = wceVar9.o0();
                    if (zH2 || objO5 == pk5Var) {
                        objO5 = new ybv(trwVar, function10, (byte) 0);
                        wceVar9.R0(objO5);
                    }
                    jy9Var.y(bpyVar5, bpyVar4, (Function0) objO5, null, null, false, false, null, null, 0, 0, wceVar9, 0, 4088);
                    bpy bpyVar6 = new bpy(R.string.button_done);
                    bpy bpyVar7 = new bpy(R.string.button_done);
                    boolean zH3 = wceVar9.h(trwVar) | wceVar9.h(function11);
                    Object objO6 = wceVar9.o0();
                    if (zH3 || objO6 == pk5Var) {
                        objO6 = new ybv(trwVar, function11, (byte) 1);
                        wceVar9.R0(objO6);
                    }
                    jy9Var.y(bpyVar7, bpyVar6, (Function0) objO6, null, null, this.c, false, null, null, 0, 0, wceVar9, 0, 4056);
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
            case 9:
                Function1 function12 = (Function1) obj5;
                List<ww8> list = (List) obj4;
                Function1 function13 = (Function1) obj6;
                rk5 rk5Var10 = (rk5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar10 = (wce) rk5Var10;
                if (wceVar10.t0(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    syi.p(new apy("Show Denali Overlay"), this.c, function12, null, wceVar10, 0, 8);
                    vlf.u.I(new apy("Showcases for DenaliComposeComponent implementations."), null, null, null, null, 0, 0, null, null, null, wceVar10, 0, 0, 1022);
                    for (ww8 ww8Var : list) {
                        jy9 jy9Var2 = jy9.r;
                        o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                        apy apyVar = new apy(ww8Var.getTitle());
                        boolean zH4 = wceVar10.h(function13) | wceVar10.j(ww8Var);
                        Object objO7 = wceVar10.o0();
                        if (zH4 || objO7 == pk5Var) {
                            objO7 = new hny((Object) function13, (Object) ww8Var, (byte) 1);
                            wceVar10.R0(objO7);
                        }
                        jy9Var2.y(apyVar, null, (Function0) objO7, o7lVarE2, null, false, false, null, null, 0, 0, wceVar10, 3120, 4080);
                    }
                } else {
                    wceVar10.w0();
                }
                return Unit.a;
            case 10:
                List list2 = (List) obj4;
                g4z g4zVar = (g4z) obj6;
                o7l o7lVarF5 = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVarF5.getClass();
                wce wceVar11 = (wce) ((rk5) obj2);
                wceVar11.F0(-1105136080);
                Object[] objArr = {obj5};
                Object objO8 = wceVar11.o0();
                if (objO8 == pk5Var) {
                    objO8 = new e3z((byte) 2);
                    wceVar11.R0(objO8);
                }
                uhl uhlVar3 = (uhl) al6.M0(objArr, (Function0) objO8, wceVar11, 48);
                y3z y3zVar = (y3z) wceVar11.n(c4z.a);
                if (!z3) {
                    z2 = false;
                    if (!((Boolean) uhlVar3.getValue()).booleanValue()) {
                        boolean zH5 = wceVar11.h(uhlVar3) | wceVar11.j(y3zVar) | wceVar11.j(list2) | wceVar11.j(g4zVar);
                        Object objO9 = wceVar11.o0();
                        if (zH5 || objO9 == pk5Var) {
                            wbl wblVar = new wbl(y3zVar, list2, g4zVar, uhlVar3, (byte) 22);
                            wceVar11.R0(wblVar);
                            objO9 = wblVar;
                        }
                        o7lVarF5 = eo1.F(o7lVarF5, (Function1) objO9);
                        z2 = false;
                    }
                } else if (((Boolean) uhlVar3.getValue()).booleanValue()) {
                    z2 = false;
                    uhlVar3.setValue(Boolean.FALSE);
                    y3zVar.C(list2);
                } else {
                    z2 = false;
                }
                wceVar11.w(z2);
                return o7lVarF5;
            case 11:
                vnz vnzVar = (vnz) obj5;
                Function2 function14 = (Function2) obj4;
                Function1 function15 = (Function1) obj6;
                ik3 ik3Var = (ik3) obj;
                rk5 rk5Var11 = (rk5) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ik3Var.getClass();
                if ((iIntValue11 & 6) == 0) {
                    iIntValue11 |= ((wce) rk5Var11).h(ik3Var) ? 4 : 2;
                }
                wce wceVar12 = (wce) rk5Var11;
                if (wceVar12.t0(iIntValue11 & 1, (iIntValue11 & 19) != 18)) {
                    float fC = ik3Var.c() / 2.0f;
                    xp3 xp3Var = xp3.MEDIUM;
                    znz znzVar = ((unz) vnzVar).a;
                    ynz ynzVar = znzVar.a;
                    String strD0 = uq50.d0(wceVar12, znzVar.b.a);
                    mx8 mx8Var5 = zfx.a;
                    ioy ioyVarR = vlf.R(null, l29.d, ujy.b, xp3Var.getTextSize(), new tbi(0, qbi.b, 0), null, 1, wceVar12, 196998);
                    float fMo568getMeasurementD9Ej5fM = m8g.Small.mo568getMeasurementD9Ej5fM();
                    zfx.b.getClass();
                    float fM672getPaddingHorizontalD9Ej5fM = (xp3Var.m672getPaddingHorizontalD9Ej5fM() * 2.0f) + xp3Var.m672getPaddingHorizontalD9Ej5fM() + ((j39) wceVar12.n(lm5.h)).p0((int) (lny.a(f9j.z(wceVar12), strD0, ioyVarR, 0, 0L, 1020).c >> 32)) + fMo568getMeasurementD9Ej5fM + y29.D;
                    if (fp9.a(fM672getPaddingHorizontalD9Ej5fM, fC) > 0) {
                        fM672getPaddingHorizontalD9Ej5fM = fC;
                    }
                    o7l o7lVarE3 = phw.e(l7lVar, 1.0f);
                    idu iduVarA3 = hdu.a(new j42(y29.C, true, new e42(jy9.p, (byte) 0)), jy9.m, wceVar12, 48);
                    int iHashCode5 = Long.hashCode(wceVar12.T);
                    q2q q2qVarP5 = wceVar12.p();
                    o7l o7lVarF6 = e78.F(wceVar12, o7lVarE3);
                    jk5.j0.getClass();
                    vuh vuhVar5 = ik5.b;
                    wceVar12.J0();
                    if (wceVar12.S) {
                        wceVar12.o(vuhVar5);
                    } else {
                        wceVar12.U0();
                    }
                    h7z.f(wceVar12, iduVarA3, ik5.g);
                    h7z.f(wceVar12, q2qVarP5, ik5.f);
                    h7z.b(wceVar12, Integer.valueOf(iHashCode5), ik5.j);
                    h7z.e(wceVar12, ik5.k);
                    h7z.f(wceVar12, o7lVarF6, ik5.d);
                    byte b4 = 24;
                    if (ynzVar instanceof wnz) {
                        wceVar12.F0(623824020);
                        boolean zH6 = wceVar12.h(vnzVar) | wceVar12.h(function14);
                        f = Float.MAX_VALUE;
                        Object objO10 = wceVar12.o0();
                        if (zH6 || objO10 == pk5Var) {
                            objO10 = new xmz(vnzVar, function14);
                            wceVar12.R0(objO10);
                        }
                        ymz.a(ynzVar, (Function0) objO10, phw.s(e78.T(l7lVar, "trail_details_download_button"), fC, ik3Var.c() - fM672getPaddingHorizontalD9Ej5fM), ynzVar.c, wceVar12, 0, 0);
                        wceVar12.w(false);
                    } else {
                        f = Float.MAX_VALUE;
                        if (!(ynzVar instanceof xnz)) {
                            throw yjx.p(wceVar12, -1503899650, false);
                        }
                        wceVar12.F0(625035190);
                        o7l o7lVarT = e78.T(l7lVar, "trail_details_download_button");
                        if (1.0f <= 0.0d) {
                            emg.a("invalid weight; must be greater than zero");
                        }
                        o7l o7lVarS = phw.s(o7lVarT.d(new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true)), fC, ik3Var.c() - fM672getPaddingHorizontalD9Ej5fM);
                        efr efrVar = new efr(new bpy(ynzVar.a), ((xnz) ynzVar).g, ynzVar.d, 24);
                        boolean zH7 = wceVar12.h(function14) | wceVar12.h(vnzVar);
                        Object objO11 = wceVar12.o0();
                        if (zH7 || objO11 == pk5Var) {
                            objO11 = new xmz(function14, vnzVar);
                            wceVar12.R0(objO11);
                        }
                        r2j.m(efrVar, (Function0) objO11, o7lVarS, wceVar12, 8);
                        wceVar12.w(false);
                    }
                    wnz wnzVar = znzVar.b;
                    boolean zH8 = wceVar12.h(function15) | wceVar12.h(vnzVar);
                    Object objO12 = wceVar12.o0();
                    if (zH8 || objO12 == pk5Var) {
                        objO12 = new hny((Object) function15, (Object) vnzVar, (byte) 8);
                        wceVar12.R0(objO12);
                    }
                    Function0 function16 = (Function0) objO12;
                    o7l o7lVarS2 = phw.s(l7lVar, fM672getPaddingHorizontalD9Ej5fM, fC);
                    if (1.0f <= 0.0d) {
                        emg.a("invalid weight; must be greater than zero");
                    }
                    ymz.a(wnzVar, function16, yg8.Q(o7lVarS2.d(new uvh(1.0f > f ? f : 1.0f, true)), z3, new o1r(b4), wceVar12, 0), false, wceVar12, 0, 8);
                    wceVar12.w(true);
                } else {
                    wceVar12.w0();
                }
                return Unit.a;
            default:
                dv00 dv00Var = (dv00) obj6;
                Function0 function17 = (Function0) obj5;
                Function0 function18 = (Function0) obj4;
                rk5 rk5Var12 = (rk5) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar13 = (wce) rk5Var12;
                if (wceVar13.t0(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    zfx.b.getClass();
                    pv00.a(dv00Var, this.c, function17, function18, ut3.H0(l7lVar, 0.0f, y29.H, 1), wceVar13, 0);
                } else {
                    wceVar13.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ ml(wu5 wu5Var, boolean z, Function0 function0, uhl uhlVar) {
        this.b = (byte) 1;
        this.e = wu5Var;
        this.c = z;
        this.d = function0;
        this.f = uhlVar;
    }

    public /* synthetic */ ml(tfg tfgVar, uab uabVar, boolean z, Integer num) {
        this.b = (byte) 3;
        this.d = tfgVar;
        this.e = uabVar;
        this.c = z;
        this.f = num;
    }

    public /* synthetic */ ml(o7l o7lVar, bpy bpyVar, boolean z, Function0 function0) {
        this.b = (byte) 5;
        this.e = o7lVar;
        this.f = bpyVar;
        this.c = z;
        this.d = function0;
    }

    public /* synthetic */ ml(byte b, b4e b4eVar, Object obj, Object obj2, boolean z) {
        this.b = b;
        this.c = z;
        this.d = b4eVar;
        this.e = obj;
        this.f = obj2;
    }

    public /* synthetic */ ml(bpy bpyVar, boolean z, pm9 pm9Var, Function0 function0) {
        this.b = (byte) 4;
        this.e = bpyVar;
        this.c = z;
        this.f = pm9Var;
        this.d = function0;
    }

    public /* synthetic */ ml(vnz vnzVar, Function2 function2, Function1 function1, boolean z) {
        this.b = (byte) 11;
        this.d = vnzVar;
        this.e = function2;
        this.f = function1;
        this.c = z;
    }

    public /* synthetic */ ml(Object obj, boolean z, List list, g4z g4zVar) {
        this.b = (byte) 10;
        this.d = obj;
        this.c = z;
        this.e = list;
        this.f = g4zVar;
    }

    public /* synthetic */ ml(Object obj, boolean z, Function0 function0, Function0 function1, byte b) {
        this.b = b;
        this.f = obj;
        this.c = z;
        this.d = function0;
        this.e = function1;
    }

    public /* synthetic */ ml(boolean z, Function0 function0, ncr ncrVar, Function0 function1) {
        this.b = (byte) 0;
        this.c = z;
        this.d = function0;
        this.f = ncrVar;
        this.e = function1;
    }
}
