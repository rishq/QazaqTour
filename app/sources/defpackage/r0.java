package defpackage;

import android.content.Context;
import android.graphics.RectF;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.alltrails.community.activitytabs.ActivityTabsFragment;
import com.alltrails.alltrails.ui.areas.AreaTrailListActivity;
import com.alltrails.alltrails.ui.list.createactivity.collablists.actiondialog.CollabListActionModalDialogFragment;
import com.alltrails.cmty.collab.lists.ui.collaboratorsdrawer.CollaboratorsDrawerFragment;
import com.alltrails.cmty.collab.lists.ui.decisiondrawer.CollabListDecisionDrawerFragment;
import com.alltrails.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogFragment;
import com.alltrails.shared.device.integration.ui.settings.ConnectedDeviceSettingsFragment;
import com.mapbox.maps.MapView;
import com.mapbox.maps.interactions.FeaturesetFeature;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r0 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ r0(jf4 jf4Var) {
        this.b = (byte) 15;
        this.c = jf4Var;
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
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean zH;
        byte b = this.b;
        Object obj3 = qk5.a;
        l7l l7lVar = l7l.b;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                irq irqVar = (irq) obj4;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    thj.j(irqVar, g4n.a, 0.0f, wceVar, 432);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                rux ruxVar = (rux) obj4;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    l3j.v(ruxVar, null, wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 2:
                ActivityTabsFragment activityTabsFragment = (ActivityTabsFragment) obj4;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    nn1.a(activityTabsFragment.a0(), (jm) activityTabsFragment.g.getValue(), (i75) activityTabsFragment.h.getValue(), (Map) activityTabsFragment.i.getValue(), null, null, wceVar3, 584);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 3:
                ((Integer) obj2).getClass();
                sao.a((ql10) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 4:
                p90 p90Var = (p90) obj4;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    Object objO0 = wceVar4.o0();
                    if (objO0 == obj3) {
                        objO0 = new z9((byte) 21);
                        wceVar4.R0(objO0);
                    }
                    Function1 function1 = (Function1) objO0;
                    Object objO1 = wceVar4.o0();
                    if (objO1 == obj3) {
                        objO1 = new u6((byte) 16);
                        wceVar4.R0(objO1);
                    }
                    Function0 function0 = (Function0) objO1;
                    Object objO2 = wceVar4.o0();
                    if (objO2 == obj3) {
                        objO2 = new u6((byte) 17);
                        wceVar4.R0(objO2);
                    }
                    pjf.b(p90Var, false, function1, function0, (Function0) objO2, phw.e(l7lVar, 1.0f), wceVar4, 224688);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 5:
                zis zisVarD0 = o41.d0((RectF) obj);
                zis zisVarD1 = o41.d0((RectF) obj2);
                switch (((gww) obj4).b) {
                    case 14:
                        zH = zisVarD0.h(zisVarD1);
                        break;
                    default:
                        zH = zisVarD1.a(zisVarD0.c());
                        break;
                }
                return Boolean.valueOf(zH);
            case 6:
                zil zilVar = (zil) obj4;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    elv.i.D(zilVar.d, zilVar.a + " illustration", null, n8g.Medium, null, wceVar5, 3072, 20);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 7:
                AreaTrailListActivity areaTrailListActivity = (AreaTrailListActivity) obj4;
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                int i = AreaTrailListActivity.A;
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar6.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-193046596, wceVar6, new vc(areaTrailListActivity, ut3.d0(((a42) areaTrailListActivity.w.getValue()).c.d, wceVar6, 0), (byte) 22)), wceVar6, 3072, 6);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 8:
                nhg nhgVar = (nhg) obj4;
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    vlf.u.I(dpy.f(nhgVar.getLabel()), null, null, null, null, 0, 0, null, null, null, wceVar7, 0, 0, 1022);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 9:
                Long l = (Long) obj2;
                if (vgv.a((tgv) obj4, l.longValue())) {
                    return l;
                }
                return null;
            case 10:
                ArrayList arrayList = (ArrayList) obj4;
                rk5 rk5Var8 = (rk5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((aq3) it.next()).a.invoke(l7lVar, wceVar8, 6);
                    }
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case 11:
                ((Integer) obj2).getClass();
                x94.b((lcf) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 12:
                ((Integer) obj2).getClass();
                ((y94) obj4).d((rk5) obj, p45.i0(7));
                return Unit.a;
            case 13:
                ((Integer) obj2).getClass();
                nat.f((n030) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 14:
                ((Integer) obj2).getClass();
                xd4.d((fd4) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 15:
                jf4 jf4Var = (jf4) obj4;
                rk5 rk5Var9 = (rk5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                wce wceVar9 = (wce) rk5Var9;
                if (wceVar9.t0(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    o7l o7lVarD = phw.d(l7lVar, 1.0f);
                    zfx.b.getClass();
                    o7l o7lVarI = hzg.i(o7lVarD, pwt.b(y29.m));
                    kf4 kf4Var = jf4Var.a;
                    o7l o7lVarQ = yg8.Q(o7lVarI, false, new if4(false ? (byte) 1 : (byte) 0), wceVar9, 0);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar9, 0);
                    int iHashCode = Long.hashCode(wceVar9.T);
                    q2q q2qVarP = wceVar9.p();
                    o7l o7lVarF = e78.F(wceVar9, o7lVarQ);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar9.J0();
                    if (wceVar9.S) {
                        wceVar9.o(vuhVar);
                    } else {
                        wceVar9.U0();
                    }
                    h7z.f(wceVar9, x05VarA, ik5.g);
                    h7z.f(wceVar9, q2qVarP, ik5.f);
                    h7z.b(wceVar9, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar9, ik5.k);
                    h7z.f(wceVar9, o7lVarF, ik5.d);
                    wceVar9.F0(-677060917);
                    gn1.e(kf4Var, wceVar9, 0);
                    wceVar9.w(false);
                    wceVar9.w(true);
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
            case 16:
                ((Integer) obj2).getClass();
                gn1.e((kf4) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 17:
                ((Integer) obj2).getClass();
                j62.s((wyw) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 18:
                ((Integer) obj2).getClass();
                ((CollabListActionModalDialogFragment) obj4).d0((rk5) obj, p45.i0(1));
                return Unit.a;
            case 19:
                ((Integer) obj2).getClass();
                int i2 = CollabListDecisionDrawerFragment.w;
                ((CollabListDecisionDrawerFragment) obj4).Content((rk5) obj, p45.i0(1));
                return Unit.a;
            case 20:
                ((Integer) obj2).getClass();
                ((CollaboratorActionModalDialogFragment) obj4).d0((rk5) obj, p45.i0(1));
                return Unit.a;
            case 21:
                ((Integer) obj2).getClass();
                int i3 = CollaboratorsDrawerFragment.v;
                ((CollaboratorsDrawerFragment) obj4).Content((rk5) obj, p45.i0(1));
                return Unit.a;
            case 22:
                xb5 xb5Var = (xb5) obj4;
                MapView mapView = (MapView) obj2;
                ((gj9) obj).getClass();
                mapView.getClass();
                xb5Var.a = mapView;
                FeaturesetFeature featuresetFeature = xb5Var.b;
                if (featuresetFeature != null) {
                    xb5Var.a(featuresetFeature, false);
                }
                xb5Var.b = null;
                return new je(mapView.getMapboxMapDeprecated().subscribeStyleLoaded(new f84(xb5Var, (byte) 5)), (byte) 1);
            case 23:
                i60 i60Var = (i60) obj4;
                ((Integer) obj).getClass();
                if (obj2 instanceof sj5) {
                    sj5 sj5Var = (sj5) obj2;
                    ohl ohlVar = (ohl) i60Var.c;
                    if (ohlVar == null) {
                        ohl ohlVar2 = kuu.a;
                        ohlVar = new ohl();
                        i60Var.c = ohlVar;
                    }
                    ohlVar.k(sj5Var);
                    ((cil) i60Var.h).c(sj5Var);
                }
                if (obj2 instanceof uxs) {
                    i60Var.g((uxs) obj2);
                }
                if (obj2 instanceof f6s) {
                    ((f6s) obj2).c();
                }
                return Unit.a;
            case 24:
                ((Integer) obj2).getClass();
                coj.o((dq5) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj2).getClass();
                ((ConnectedDeviceSettingsFragment) obj4).Content((rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                nz5 nz5Var = (nz5) obj4;
                String str = (String) obj;
                hfn hfnVar = (hfn) obj2;
                str.getClass();
                hfnVar.getClass();
                ln1.f0(a930.G(nz5Var), null, null, new p1((Object) nz5Var, (Object) str, (Object) hfnVar, (Continuation) null, (byte) 29), 3);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Integer) obj2).getClass();
                cn3.l((lly) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Integer) obj2).getClass();
                ml6.k((fs6) obj4, l7lVar, (rk5) obj, p45.i0(9));
                return Unit.a;
            default:
                ay6 ay6Var = (ay6) obj4;
                rk5 rk5Var10 = (rk5) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                wce wceVar10 = (wce) rk5Var10;
                if (wceVar10.t0(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    for (b1u b1uVar : ay6Var.a.b) {
                        e0t e0tVar = e0t.d;
                        vie vieVarC = b1uVar.c();
                        boolean zH2 = wceVar10.h(b1uVar);
                        Object objO3 = wceVar10.o0();
                        if (zH2 || objO3 == obj3) {
                            Object x6dVar = new x6d(b1uVar.a(), b1uVar.b(), s7g.CENTER, null, null, null, 504);
                            wceVar10.R0(x6dVar);
                            objO3 = x6dVar;
                        }
                        e0tVar.y(vieVarC, (x6d) objO3, wceVar10, 0);
                    }
                } else {
                    wceVar10.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ r0(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    public /* synthetic */ r0(Object obj, int i, byte b) {
        this.b = b;
        this.c = obj;
    }
}
