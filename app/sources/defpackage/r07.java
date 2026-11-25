package defpackage;

import android.content.Context;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.ui.guides.GuideActivity;
import com.qazaqtour.qazaqtour.ui.homepage.hybrid.ExploreOfflineDialog;
import com.qazaqtour.qazaqtour.ui.navigator.GetDirectionsToTrailModalDialog;
import com.qazaqtour.qazaqtour.ui.record.dialog.EnableNotificationsDialog;
import com.qazaqtour.byot.ui.CustomRouteEditorActivity;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r07 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ r07(ccl cclVar, Object obj) {
        this.b = (byte) 26;
        this.c = obj;
    }

    /* JADX WARN: Code duplicated, block: B:159:0x0516  */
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
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        byte b = this.b;
        l7l l7lVar = l7l.b;
        pk5 pk5Var = qk5.a;
        byte b2 = 2;
        byte b3 = 1;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                iym.g((f07) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 1:
                ((Integer) obj2).getClass();
                sao.u((f47) obj4, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 2:
                final CustomRouteEditorActivity customRouteEditorActivity = (CustomRouteEditorActivity) obj4;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i = CustomRouteEditorActivity.z;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    customRouteEditorActivity.y = ghj.P(new vwl[0], wceVar);
                    final uhl uhlVarU = hvo.u(customRouteEditorActivity.v().W, wceVar, 0);
                    final uhl uhlVarU2 = hvo.u(customRouteEditorActivity.v().Y, wceVar, 0);
                    final uhl uhlVarU3 = hvo.u(customRouteEditorActivity.v().Z, wceVar, 0);
                    final uhl uhlVarU4 = hvo.u(customRouteEditorActivity.v().i1, wceVar, 0);
                    final uhl uhlVarU5 = hvo.u(customRouteEditorActivity.v().a2, wceVar, 0);
                    final uhl uhlVarU6 = hvo.u((g1s) customRouteEditorActivity.v().d.k, wceVar, 0);
                    final uhl uhlVarU7 = hvo.u(customRouteEditorActivity.v().C1, wceVar, 0);
                    final uhl uhlVarU8 = hvo.u(customRouteEditorActivity.v().D1, wceVar, 0);
                    final uhl uhlVarU9 = hvo.u(customRouteEditorActivity.v().I1, wceVar, 0);
                    final uhl uhlVarU10 = hvo.u((g1s) customRouteEditorActivity.v().c.j, wceVar, 0);
                    final uhl uhlVarU11 = hvo.u(customRouteEditorActivity.v().J1, wceVar, 0);
                    final uhl uhlVarU12 = hvo.u(customRouteEditorActivity.v().K1, wceVar, 0);
                    final uhl uhlVarU13 = hvo.u(customRouteEditorActivity.v().L1, wceVar, 0);
                    final uhl uhlVarU14 = hvo.u(customRouteEditorActivity.v().f.e, wceVar, 0);
                    final uhl uhlVarU15 = hvo.u(customRouteEditorActivity.v().f.g, wceVar, 0);
                    final uhl uhlVarU16 = hvo.u(customRouteEditorActivity.v().g2, wceVar, 0);
                    final uhl uhlVarU17 = hvo.u((g1s) customRouteEditorActivity.v().R.i, wceVar, 0);
                    final uhl uhlVarU18 = hvo.u((g1s) customRouteEditorActivity.v().S.e, wceVar, 0);
                    final uhl uhlVarU19 = hvo.u((g1s) customRouteEditorActivity.v().n.h, wceVar, 0);
                    final uhl uhlVarU20 = hvo.u((g1s) customRouteEditorActivity.v().n.n, wceVar, 0);
                    final uhl uhlVarU21 = hvo.u(customRouteEditorActivity.v().T1, wceVar, 0);
                    final uhl uhlVarU22 = hvo.u((g1s) customRouteEditorActivity.v().p.c, wceVar, 0);
                    final uhl uhlVarU23 = hvo.u((g1s) customRouteEditorActivity.v().R.k, wceVar, 0);
                    Object objO0 = wceVar.o0();
                    Object obj5 = objO0;
                    if (objO0 == pk5Var) {
                        yq7 yq7VarV = customRouteEditorActivity.v();
                        wceVar.R0(yq7VarV);
                        obj5 = yq7VarV;
                    }
                    final yq7 yq7Var = (yq7) obj5;
                    final uhl uhlVarU24 = hvo.u(customRouteEditorActivity.v().M.d, wceVar, 0);
                    final uhl uhlVarU25 = hvo.u(customRouteEditorActivity.v().P1, wceVar, 0);
                    final uhl uhlVarU26 = hvo.u(customRouteEditorActivity.v().Q1, wceVar, 0);
                    final uhl uhlVarU27 = hvo.u(customRouteEditorActivity.v().W1, wceVar, 0);
                    final uhl uhlVarU28 = hvo.u(customRouteEditorActivity.v().B1, wceVar, 0);
                    final uhl uhlVarU29 = hvo.u(customRouteEditorActivity.v().e2, wceVar, 0);
                    final uhl uhlVarU30 = hvo.u(customRouteEditorActivity.v().g.d, wceVar, 0);
                    final uhl uhlVarU31 = hvo.u(customRouteEditorActivity.v().V1, wceVar, 0);
                    uhl uhlVarU32 = hvo.u((g1s) customRouteEditorActivity.v().i.e, wceVar, 0);
                    final uhl uhlVarU33 = hvo.u(customRouteEditorActivity.v().m.f, wceVar, 0);
                    boolean zIsSatelliteLayer = ((l4k) hvo.u(customRouteEditorActivity.u().h.e, wceVar, 0).getValue()).a.isSatelliteLayer();
                    final uhl uhlVarU34 = hvo.u(customRouteEditorActivity.v().k.e, wceVar, 0);
                    final uhl uhlVarU35 = hvo.u(customRouteEditorActivity.v().R1, wceVar, 0);
                    final boolean z = ((p7k) hvo.u(customRouteEditorActivity.u().g.c, wceVar, 0).getValue()).e;
                    w5x w5xVarM = waj.M(customRouteEditorActivity.u().g.c, wceVar);
                    uhl uhlVarU36 = hvo.u(customRouteEditorActivity.v().l.d, wceVar, 0);
                    boolean zH = wceVar.h((List) w5xVarM.getValue()) | wceVar.h((cr1) uhlVarU36.getValue());
                    Object objO1 = wceVar.o0();
                    if (zH || objO1 == pk5Var) {
                        objO1 = new xq1((List) w5xVarM.getValue(), (cr1) uhlVarU36.getValue(), customRouteEditorActivity.v(), new ge7(customRouteEditorActivity, false ? (byte) 1 : (byte) 0), new ge7(customRouteEditorActivity, b3), new kd7(customRouteEditorActivity, b3), new jd7(customRouteEditorActivity, b3));
                        wceVar.R0(objO1);
                    }
                    final xq1 xq1Var = (xq1) objO1;
                    boolean zContains = ((Set) uhlVarU32.getValue()).contains(qlo.FallFoliageOverlay);
                    uhl uhlVarT = hvo.t(customRouteEditorActivity.u().g.d, null, null, null, null, wceVar, 48, 14);
                    List list = nac.e.a;
                    Boolean boolValueOf = Boolean.valueOf(zContains);
                    boolean zI = wceVar.i(zContains) | wceVar.j(customRouteEditorActivity);
                    Object objO2 = wceVar.o0();
                    Object obj6 = objO2;
                    if (zI || objO2 == pk5Var) {
                        ep5 ep5Var = new ep5(zContains, customRouteEditorActivity, null);
                        wceVar.R0(ep5Var);
                        obj6 = ep5Var;
                    }
                    Function2 function2 = (Function2) obj6;
                    Object objO3 = wceVar.o0();
                    Object obj7 = objO3;
                    if (objO3 == pk5Var) {
                        kqw kqwVarD = b.d(list, vlf.t);
                        wceVar.R0(kqwVarD);
                        obj7 = kqwVarD;
                    }
                    uhl uhlVar = (uhl) obj7;
                    boolean zJ = wceVar.j(function2);
                    Object objO4 = wceVar.o0();
                    Object obj8 = objO4;
                    if (zJ || objO4 == pk5Var) {
                        qqw qqwVar = new qqw(function2, uhlVar, null, (byte) 1);
                        wceVar.R0(qqwVar);
                        obj8 = qqwVar;
                    }
                    isg.k(wceVar, boolValueOf, (Function2) obj8);
                    qac qacVar = customRouteEditorActivity.n;
                    if (qacVar == null) {
                        Intrinsics.l("fallFoliageStyleProvider");
                        throw null;
                    }
                    uhl uhlVarU37 = hvo.u(qacVar.g, wceVar, 0);
                    qac qacVar2 = customRouteEditorActivity.n;
                    if (qacVar2 == null) {
                        Intrinsics.l("fallFoliageStyleProvider");
                        throw null;
                    }
                    uhl uhlVarU38 = hvo.u(qacVar2.e, wceVar, 0);
                    uhl uhlVarT2 = hvo.t(customRouteEditorActivity.u().g.e, new cmf(), null, null, null, wceVar, 0, 14);
                    bgg bggVarD0 = isg.d0((Set) uhlVarU32.getValue());
                    String str = customRouteEditorActivity.o;
                    if (str == null) {
                        Intrinsics.l("overlayBaseUrl");
                        throw null;
                    }
                    t7k t7kVar = customRouteEditorActivity.l;
                    if (t7kVar == null) {
                        Intrinsics.l("mapOverlayTimeFactory");
                        throw null;
                    }
                    ofy ofyVar = customRouteEditorActivity.k;
                    if (ofyVar == null) {
                        Intrinsics.l("telemetry");
                        throw null;
                    }
                    final ejo ejoVar = new ejo(bggVarD0, zIsSatelliteLayer, ofyVar, str, t7kVar, ((ioh) uhlVarU34.getValue()).f, new mac((uac) uhlVarT.getValue(), (List) uhlVar.getValue(), (t9c) uhlVarU37.getValue(), (Long) uhlVarU38.getValue()), (cmf) uhlVarT2.getValue());
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-845489192, wceVar, new Function2() { // from class: nd7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj9, Object obj10) {
                            byte b4;
                            rk5 rk5Var2 = (rk5) obj9;
                            int iIntValue2 = ((Integer) obj10).intValue();
                            int i2 = CustomRouteEditorActivity.z;
                            byte b5 = 0;
                            byte b6 = 2;
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                Object objO5 = wceVar2.o0();
                                pk5 pk5Var2 = qk5.a;
                                if (objO5 == pk5Var2) {
                                    objO5 = b.d(null, vlf.t);
                                    wceVar2.R0(objO5);
                                }
                                uhl uhlVar2 = (uhl) objO5;
                                o7l o7lVarD = phw.d(l7l.b, 1.0f);
                                mok mokVarC = rj3.c(jy9.c, false);
                                int iHashCode = Long.hashCode(wceVar2.T);
                                q2q q2qVarP = wceVar2.p();
                                o7l o7lVarF = e78.F(wceVar2, o7lVarD);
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
                                CustomRouteEditorActivity customRouteEditorActivity2 = customRouteEditorActivity;
                                dol dolVar = customRouteEditorActivity2.y;
                                if (dolVar == null) {
                                    Intrinsics.l("navController");
                                    throw null;
                                }
                                rj7 rj7Var = (rj7) uhlVarU6.getValue();
                                ii7 ii7Var = (ii7) uhlVarU7.getValue();
                                foq foqVar = (foq) uhlVarU12.getValue();
                                du20 du20Var = (du20) uhlVarU30.getValue();
                                uad uadVarU = customRouteEditorActivity2.u();
                                br7 br7Var = (br7) uhlVarU.getValue();
                                boolean zBooleanValue = ((Boolean) uhlVarU31.getValue()).booleanValue();
                                boolean zBooleanValue2 = ((Boolean) uhlVarU2.getValue()).booleanValue();
                                boolean zBooleanValue3 = ((Boolean) uhlVarU3.getValue()).booleanValue();
                                boolean zBooleanValue4 = ((Boolean) uhlVarU4.getValue()).booleanValue();
                                vh7 vh7Var = (vh7) uhlVarU5.getValue();
                                wf7 wf7Var = (wf7) uhlVarU8.getValue();
                                oh7 oh7Var = (oh7) uhlVarU24.getValue();
                                zd8 zd8Var = customRouteEditorActivity2.f;
                                if (zd8Var == null) {
                                    Intrinsics.l("dateFormatUtils");
                                    throw null;
                                }
                                boolean zJ2 = wceVar2.j(customRouteEditorActivity2);
                                Object objO6 = wceVar2.o0();
                                if (zJ2 || objO6 == pk5Var2) {
                                    h87 h87Var = new h87(0, customRouteEditorActivity2, CustomRouteEditorActivity.class, "onPoiImageBackClick", "onPoiImageBackClick()V", 0, (byte) 15);
                                    wceVar2.R0(h87Var);
                                    objO6 = h87Var;
                                }
                                dfh dfhVar = (dfh) objO6;
                                boolean zBooleanValue5 = ((Boolean) uhlVarU29.getValue()).booleanValue();
                                e2v e2vVar = (e2v) customRouteEditorActivity2.w.getValue();
                                o6v o6vVar = (o6v) customRouteEditorActivity2.x.getValue();
                                yq7 yq7VarV2 = customRouteEditorActivity2.v();
                                boolean zH2 = wceVar2.h(yq7VarV2);
                                Object objO7 = wceVar2.o0();
                                if (zH2 || objO7 == pk5Var2) {
                                    objO7 = new h87(0, yq7VarV2, yq7.class, "closeSearchScreen", "closeSearchScreen()V", 0, (byte) 16);
                                    wceVar2.R0(objO7);
                                }
                                dfh dfhVar2 = (dfh) objO7;
                                yho yhoVar = (yho) uhlVarU33.getValue();
                                yq7 yq7VarV3 = customRouteEditorActivity2.v();
                                boolean zH3 = wceVar2.h(yq7VarV3);
                                Object objO8 = wceVar2.o0();
                                if (zH3 || objO8 == pk5Var2) {
                                    objO8 = new h87(0, yq7VarV3, yq7.class, "showLandManagerSelectionSheet", "showLandManagerSelectionSheet()V", 0, (byte) 17);
                                    wceVar2.R0(objO8);
                                }
                                dfh dfhVar3 = (dfh) objO8;
                                boolean zJ3 = wceVar2.j(customRouteEditorActivity2);
                                Object objO9 = wceVar2.o0();
                                if (zJ3 || objO9 == pk5Var2) {
                                    objO9 = new kd7(customRouteEditorActivity2, b5);
                                    wceVar2.R0(objO9);
                                }
                                Function1 function1 = (Function1) objO9;
                                Function0 function0 = (Function0) dfhVar3;
                                w5x w5xVar = uhlVarU25;
                                boolean zH4 = wceVar2.h(w5xVar);
                                Object objO10 = wceVar2.o0();
                                if (zH4 || objO10 == pk5Var2) {
                                    objO10 = new rd1(w5xVar, b6);
                                    wceVar2.R0(objO10);
                                }
                                Function0 function3 = (Function0) objO10;
                                w5x w5xVar2 = uhlVarU26;
                                boolean zH5 = wceVar2.h(w5xVar2);
                                Object objO11 = wceVar2.o0();
                                if (zH5 || objO11 == pk5Var2) {
                                    objO11 = new rd1(w5xVar2, (byte) 3);
                                    wceVar2.R0(objO11);
                                }
                                Function0 function4 = (Function0) objO11;
                                w5x w5xVar3 = uhlVarU27;
                                boolean zH6 = wceVar2.h(w5xVar3);
                                Object objO12 = wceVar2.o0();
                                if (zH6 || objO12 == pk5Var2) {
                                    objO12 = new rd1(w5xVar3, (byte) 4);
                                    wceVar2.R0(objO12);
                                }
                                Function0 function5 = (Function0) objO12;
                                Function0 function6 = (Function0) dfhVar;
                                Object objO13 = wceVar2.o0();
                                byte b7 = 15;
                                if (objO13 == pk5Var2) {
                                    objO13 = new ys6(b7);
                                    wceVar2.R0(objO13);
                                }
                                Function1 function7 = (Function1) objO13;
                                Function0 function8 = (Function0) dfhVar2;
                                Object objO14 = wceVar2.o0();
                                if (objO14 == pk5Var2) {
                                    objO14 = new vf(uhlVar2, b7);
                                    wceVar2.R0(objO14);
                                }
                                Function1 function9 = (Function1) objO14;
                                int i3 = uad.t;
                                r6v r6vVar = o6v.m;
                                w5x w5xVar4 = uhlVarU10;
                                w5x w5xVar5 = uhlVarU16;
                                w5x w5xVar6 = uhlVarU17;
                                w5x w5xVar7 = uhlVarU18;
                                w5x w5xVar8 = uhlVarU22;
                                w5x w5xVar9 = uhlVarU23;
                                w5x w5xVar10 = uhlVarU11;
                                w5x w5xVar11 = uhlVarU9;
                                lf7 lf7Var = yq7Var;
                                e250.f(dolVar, w5xVar4, rj7Var, ii7Var, w5xVar5, w5xVar6, w5xVar7, w5xVar8, w5xVar9, w5xVar10, w5xVar11, foqVar, du20Var, lf7Var, uadVarU, br7Var, uhlVarU13, uhlVarU14, zBooleanValue, uhlVarU15, ejoVar, yhoVar, function1, uhlVarU35, function0, zBooleanValue2, zBooleanValue3, zBooleanValue4, vh7Var, wf7Var, oh7Var, zd8Var, function3, function4, function5, function6, function7, zBooleanValue5, e2vVar, o6vVar, function8, function9, xq1Var, z, wceVar2, 0);
                                k330 k330Var = (k330) uhlVar2.getValue();
                                if (k330Var == null) {
                                    wceVar2.F0(1569157188);
                                    wceVar2.w(false);
                                    b4 = 0;
                                } else {
                                    wceVar2.F0(1569157189);
                                    Object objO15 = wceVar2.o0();
                                    if (objO15 == pk5Var2) {
                                        objO15 = new b97((byte) 10);
                                        wceVar2.R0(objO15);
                                    }
                                    Function0 function10 = (Function0) objO15;
                                    b4 = 0;
                                    waj.x(function10, new vd9(39, 0), false, szr.K(-503923337, wceVar2, new ld7(k330Var, uhlVar2, b4)), wceVar2, 3510, 0);
                                    Unit unit = Unit.a;
                                    wceVar2.w(false);
                                }
                                customRouteEditorActivity2.s(((ioh) uhlVarU34.getValue()).d, wceVar2, b4);
                                customRouteEditorActivity2.t((uxt) uhlVarU28.getValue(), wceVar2, b4);
                                pgj.n((v5u) uhlVarU20.getValue(), uhlVarU19, lf7Var, wceVar2, 384);
                                thj.p((abu) uhlVarU21.getValue(), lf7Var, wceVar2, 48);
                                wceVar2.w(true);
                            } else {
                                wceVar2.w0();
                            }
                            return Unit.a;
                        }
                    }), wceVar, 3072, 6);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 3:
                ((Integer) obj2).getClass();
                z0v.h((se8) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 4:
                ((Integer) obj2).getClass();
                ((ye8) obj4).a((rk5) obj, p45.i0(1));
                return Unit.a;
            case 5:
                ((Integer) obj2).getClass();
                wce wceVar2 = (wce) ((rk5) obj);
                wceVar2.F0(666084174);
                String str2 = ((ljy) obj4).b;
                wceVar2.w(false);
                return str2;
            case 6:
                ((Integer) obj2).getClass();
                e250.h((Pair) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 7:
                wo9 wo9Var = (wo9) obj4;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var2;
                if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    vlf vlfVar = vlf.u;
                    bpy bpyVar = new bpy(wo9Var.getLabel());
                    uiy uiyVar = uiy.Size200;
                    mx8 mx8Var = zfx.a;
                    l29 l29Var = l29.d;
                    zfx.b.getClass();
                    vlfVar.I(bpyVar, ut3.J0(l7l.b, y29.D, 0.0f, 0.0f, 0.0f, 14), null, l29Var, uiyVar, 0, 0, null, null, null, wceVar3, 24576, 0, 996);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 8:
                xp9 xp9Var = (xp9) obj4;
                ssq ssqVar = (ssq) obj;
                ssqVar.getClass();
                ssqVar.a();
                long j = ((z1o) obj2).a;
                e1i e1iVar = xp9Var.b;
                fqw fqwVar = xp9Var.e;
                fqwVar.h(Float.intBitsToFloat((int) (j & 4294967295L)) + fqwVar.g());
                uhl uhlVar2 = xp9Var.d;
                Integer num = (Integer) ((nqw) uhlVar2).getValue();
                if (num != null) {
                    int iIntValue3 = num.intValue();
                    t0i t0iVar = xp9Var.g;
                    if (t0iVar != null) {
                        float fG = fqwVar.g() + t0iVar.o;
                        float fG2 = fqwVar.g() + t0iVar.o + t0iVar.p;
                        float fA = cy3.a(fG2, fG, 2.0f, fG);
                        Iterator it = e1iVar.h().k.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object next = it.next();
                                t0i t0iVar2 = (t0i) next;
                                int i2 = t0iVar2.o;
                                int i3 = t0iVar2.p + i2;
                                byte b4 = b3;
                                int i4 = (int) fA;
                                if (i2 > i4 || i4 > i3 || t0iVar.a == t0iVar2.a || !(t0iVar2.l instanceof mr9)) {
                                    b3 = b4;
                                } else {
                                    obj3 = next;
                                }
                            } else {
                                obj3 = null;
                            }
                        }
                        t0i t0iVar3 = (t0i) obj3;
                        if (t0iVar3 != null) {
                            Object obj9 = t0iVar3.l;
                            obj9.getClass();
                            int i5 = ((mr9) obj9).a;
                            xp9Var.c.invoke(num, Integer.valueOf(i5));
                            ((nqw) uhlVar2).setValue(Integer.valueOf(i5));
                            fqwVar.h(fqwVar.g() + (t0iVar.o - t0iVar3.o));
                            xp9Var.g = t0iVar3;
                        } else {
                            float f = fG - e1iVar.h().l;
                            float f2 = fG2 - e1iVar.h().m;
                            if (f < 0.0f) {
                                if (f > 0.0f) {
                                    f = 0.0f;
                                }
                            } else if (f2 > 0.0f) {
                                if (f2 < 0.0f) {
                                    f2 = 0.0f;
                                }
                                f = f2;
                            } else {
                                f = 0.0f;
                            }
                            if (f != 0.0f && iIntValue3 != 0 && iIntValue3 != xp9Var.a - 1) {
                                xp9Var.f.mo44trySendJP2dKIU(Float.valueOf(f));
                            }
                        }
                    }
                }
                return Unit.a;
            case 9:
                ((Integer) obj2).getClass();
                p510.m((b1a) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 10:
                ((Integer) obj2).getClass();
                ((EnableNotificationsDialog) obj4).d0((rk5) obj, p45.i0(1));
                return Unit.a;
            case 11:
                ((Integer) obj2).getClass();
                p510.t((j4b) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 12:
                p5b p5bVar = (p5b) obj4;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var3;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    idu iduVarA = hdu.a(al6.b, jy9.m, wceVar4, 48);
                    int iHashCode = Long.hashCode(wceVar4.T);
                    q2q q2qVarP = wceVar4.p();
                    o7l o7lVarF = e78.F(wceVar4, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(vuhVar);
                    } else {
                        wceVar4.U0();
                    }
                    h7z.f(wceVar4, iduVarA, ik5.g);
                    h7z.f(wceVar4, q2qVarP, ik5.f);
                    h7z.b(wceVar4, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar4, ik5.k);
                    h7z.f(wceVar4, o7lVarF, ik5.d);
                    vlf.u.I(new toy(rzi.Z(p5bVar)), null, null, null, null, 0, 0, null, null, null, wceVar4, 0, 0, 1022);
                    if (p5bVar.e) {
                        wceVar4.F0(557342416);
                        tb20.a(wceVar4, 0);
                        wceVar4.w(false);
                    } else {
                        wceVar4.F0(557424101);
                        wceVar4.w(false);
                    }
                    wceVar4.w(true);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 13:
                ((Integer) obj2).getClass();
                kf60.n((zis) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 14:
                ((Integer) obj2).getClass();
                gn1.n((w6d) obj4, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 15:
                ((Integer) obj2).getClass();
                ((ExploreOfflineDialog) obj4).d0((rk5) obj, p45.i0(1));
                return Unit.a;
            case 16:
                ((l9c) obj4).a.invoke(Double.valueOf(((afr) obj).a));
                return Unit.a;
            case 17:
                fac facVar = (fac) obj4;
                j7i j7iVar = (j7i) obj2;
                ((l8i) obj).getClass();
                j7iVar.getClass();
                int i6 = bac.a[j7iVar.ordinal()];
                if (i6 == 1 || i6 == 2) {
                    facVar.B6();
                } else if (i6 == 3) {
                    facVar.B6();
                    e6x e6xVar = facVar.d;
                    e6xVar.getClass();
                    e6xVar.m(null, hac.a);
                    facVar.c.a.l(null);
                }
                return Unit.a;
            case 18:
                ((Integer) obj2).getClass();
                hj30.s((aa3) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 19:
                ((Integer) obj2).getClass();
                ((mhc) obj4).a((rk5) obj, p45.i0(7));
                return Unit.a;
            case 20:
                ((Integer) obj2).getClass();
                wv7.l((eic) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 21:
                lr10 lr10Var = (lr10) obj;
                dy10 dy10Var = (dy10) obj2;
                lr10Var.getClass();
                dy10Var.getClass();
                ((d7o) obj4).a(lr10Var, dy10Var);
                return Unit.a;
            case 22:
                hzc hzcVar = (hzc) obj4;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var4;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    float f3 = y29.D;
                    o7l o7lVarI0 = ut3.I0(l7lVar, y29.E, f3, f3, f3);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode2 = Long.hashCode(wceVar5.T);
                    q2q q2qVarP2 = wceVar5.p();
                    o7l o7lVarF2 = e78.F(wceVar5, o7lVarI0);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar5.J0();
                    if (wceVar5.S) {
                        wceVar5.o(vuhVar2);
                    } else {
                        wceVar5.U0();
                    }
                    h7z.f(wceVar5, mokVarC, ik5.g);
                    h7z.f(wceVar5, q2qVarP2, ik5.f);
                    h7z.b(wceVar5, Integer.valueOf(iHashCode2), ik5.j);
                    h7z.e(wceVar5, ik5.k);
                    h7z.f(wceVar5, o7lVarF2, ik5.d);
                    if (hzcVar != null) {
                        if (hzcVar instanceof gzc) {
                            wceVar5.F0(-743239086);
                            khg.l(wceVar5, 0);
                            wceVar5.w(false);
                        } else if (hzcVar instanceof ezc) {
                            wceVar5.F0(-743118248);
                            khg.c(((ezc) hzcVar).b, wceVar5, 0);
                            wceVar5.w(false);
                        }
                        wceVar5.w(true);
                    }
                    throw yjx.p(wceVar5, -1686545352, false);
                }
                wceVar5.w0();
                return Unit.a;
            case 23:
                syc sycVar = (syc) obj4;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var5;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    vlf vlfVar2 = vlf.u;
                    apy apyVar = sycVar.a;
                    mx8 mx8Var2 = zfx.a;
                    vlfVar2.I(apyVar, null, null, l29.d, uiy.Size200, 0, 0, null, null, null, wceVar6, 24576, 0, 998);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 24:
                t0d t0dVar = (t0d) obj4;
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                wce wceVar7 = (wce) rk5Var6;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    uhl uhlVarD0 = ut3.d0(t0dVar.f.b, wceVar7, 0);
                    boolean zH2 = wceVar7.h((cf6) uhlVarD0.getValue());
                    Object objO5 = wceVar7.o0();
                    if (zH2 || objO5 == pk5Var) {
                        cf6 cf6Var = (cf6) uhlVarD0.getValue();
                        cpy cpyVar = cf6Var.a;
                        p2v p2vVar = new p2v(cpyVar, cf6Var.b, cpyVar, cpyVar, null, SyslogConstants.LOG_ALERT);
                        wceVar7.R0(p2vVar);
                        objO5 = p2vVar;
                    }
                    b39.a(sao.z((Context) wceVar7.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(267929833, wceVar7, new ydc(objO5, (Object) t0dVar, (byte) 5)), wceVar7, 3072, 6);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj2).getClass();
                oie.m((jm10) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                wce wceVar8 = (wce) rk5Var7;
                if (wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    oie.e.invoke(obj4, wceVar8, 0);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Integer) obj2).getClass();
                ((GetDirectionsToTrailModalDialog) obj4).d0((rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                GuideActivity guideActivity = (GuideActivity) obj4;
                rk5 rk5Var8 = (rk5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                int i7 = GuideActivity.C;
                wce wceVar9 = (wce) rk5Var8;
                if (wceVar9.t0(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar9.n(AndroidCompositionLocals_androidKt.b)), true, null, szr.K(-272005690, wceVar9, new zfc(guideActivity, ut3.d0(guideActivity.H().c.d, wceVar9, 0), ut3.d0(guideActivity.H().o, wceVar9, 0), b2)), wceVar9, 3120, 4);
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
            default:
                ((Integer) obj2).getClass();
                p510.s((vbf) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
        }
    }

    public /* synthetic */ r07(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    public /* synthetic */ r07(Object obj, int i, byte b) {
        this.b = b;
        this.c = obj;
    }
}
