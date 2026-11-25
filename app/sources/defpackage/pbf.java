package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.alltrails.ui.contentlist.components.alertdialog.ListActionModalDialogFragment;
import com.alltrails.alltrails.ui.contentlist.listmapview.ListMapViewComposeFragment;
import com.alltrails.alltrails.ui.hiketogether.HikeTogetherEventActivity;
import com.alltrails.alltrails.ui.map.layermenu.MapLayerMenuSheetFragment;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsConfirmationDialogFragment;
import com.alltrails.alltrails.ui.record.liveshare.LiveShareSettingsFragment;
import com.alltrails.alltrails.ui.trail.MapAlreadyDownloadedDialog;
import com.alltrails.infra.ui.compose.map.layer.menu.component.dialog.LayerMenuErrorDialog;
import com.alltrails.infra.ui.compose.map.layer.menu.component.dialog.LayerMenuOfflineDialog;
import com.alltrails.infra.ui.compose.map.layer.menu.component.dialog.LayerMenuWifiOnlyDownloadDialog;
import com.alltrails.navigator.liveshare.ui.LiveShareExtendEndTimeDialog;
import com.alltrails.navigator.liveshare.ui.LiveShareNoConnectionDialog;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class pbf implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pbf(Object obj, byte b) {
        this.b = b;
        this.c = obj;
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
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        Continuation continuation = null;
        boolean z = false;
        byte b2 = 1;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                faf fafVar = (faf) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uf30.l(null, new o05(fafVar.b.b.a), wceVar, 0);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                String str = (String) obj;
                String str2 = (String) obj2;
                str.getClass();
                str2.getClass();
                ((uxd) obj3).invoke(new zaf(0L, new kaf(null, str, str2, 7)));
                return Unit.a;
            case 2:
                bkf bkfVar = (bkf) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    Object objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        objO0 = u.d(wceVar2);
                    }
                    b39.b((k8) wceVar2.n(b39.b), false, null, szr.K(-301477959, wceVar2, new ydc(objO0, (Object) bkfVar, (byte) 19)), wceVar2, 3072, 6);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 3:
                HikeTogetherEventActivity hikeTogetherEventActivity = (HikeTogetherEventActivity) obj3;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                int i = HikeTogetherEventActivity.t;
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    uhl uhlVarU = hvo.u(hikeTogetherEventActivity.H().h, wceVar3, 0);
                    e1s e1sVar = hikeTogetherEventActivity.H().j;
                    boolean zJ = wceVar3.j(hikeTogetherEventActivity);
                    Object objO1 = wceVar3.o0();
                    if (zJ || objO1 == pk5Var) {
                        objO1 = new jrf(hikeTogetherEventActivity, continuation, z ? (byte) 1 : (byte) 0);
                        wceVar3.R0(objO1);
                    }
                    v5g.j(e1sVar, (Function2) objO1, wceVar3, 0);
                    e1s e1sVar2 = ((fs6) hikeTogetherEventActivity.s.getValue()).i;
                    boolean zJ2 = wceVar3.j(hikeTogetherEventActivity);
                    Object objO2 = wceVar3.o0();
                    if (zJ2 || objO2 == pk5Var) {
                        objO2 = new jrf(hikeTogetherEventActivity, continuation, b2);
                        wceVar3.R0(objO2);
                    }
                    v5g.j(e1sVar2, (Function2) objO2, wceVar3, 0);
                    b39.a(sao.z((Context) wceVar3.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(604906756, wceVar3, new ydc((Object) hikeTogetherEventActivity, (Object) uhlVarU, (byte) 21)), wceVar3, 3072, 6);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 4:
                ((Integer) obj2).getClass();
                mwr.n((htf) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 5:
                bo20 bo20Var = (bo20) obj3;
                ouf oufVar = (ouf) obj;
                ouf oufVar2 = (ouf) obj2;
                oufVar.getClass();
                oufVar2.getClass();
                if (zvz.K(bo20Var, oufVar.a, h1j.PREPEND)) {
                    oufVar.a = bo20Var;
                    oufVar.b.a(bo20Var);
                }
                if (zvz.K(bo20Var, oufVar2.a, h1j.APPEND)) {
                    oufVar2.a = bo20Var;
                    oufVar2.b.a(bo20Var);
                }
                return Unit.a;
            case 6:
                ((Integer) obj2).getClass();
                ((gkg) obj3).a((rk5) obj, p45.i0(1));
                return Unit.a;
            case 7:
                ((Integer) obj2).getClass();
                p510.w((gqg) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 8:
                ls1 ls1Var = (ls1) obj3;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    vlf.u.I(ls1Var.getDisplayText(), null, null, null, null, 0, 0, null, null, null, wceVar4, 0, 0, 1022);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 9:
                ((Integer) obj2).getClass();
                ((LayerMenuErrorDialog) obj3).d0((rk5) obj, p45.i0(1));
                return Unit.a;
            case 10:
                ((Integer) obj2).getClass();
                ((LayerMenuOfflineDialog) obj3).d0((rk5) obj, p45.i0(1));
                return Unit.a;
            case 11:
                ((Integer) obj2).getClass();
                ((LayerMenuWifiOnlyDownloadDialog) obj3).d0((rk5) obj, p45.i0(1));
                return Unit.a;
            case 12:
                ((Integer) obj2).getClass();
                sm30.k((k4k) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 13:
                yth ythVar = (yth) obj3;
                ssq ssqVar = (ssq) obj;
                ssqVar.getClass();
                ssqVar.a();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (((z1o) obj2).a & 4294967295L));
                fqw fqwVar = ythVar.e;
                fqwVar.h(ixr.c(fqwVar.g() + fIntBitsToFloat, 0.0f, (ythVar.b - 1) * ythVar.a));
                return Unit.a;
            case 14:
                ((Integer) obj2).getClass();
                ((ListActionModalDialogFragment) obj3).d0((rk5) obj, p45.i0(1));
                return Unit.a;
            case 15:
                ((Integer) obj2).getClass();
                ((ListMapViewComposeFragment) obj3).Content((rk5) obj, p45.i0(1));
                return Unit.a;
            case 16:
                List list = (List) obj;
                List list2 = (List) obj2;
                list.getClass();
                list2.getClass();
                ArrayList arrayList = new ArrayList(list);
                arrayList.addAll(list2);
                ((hvp) obj3).e("zip complete");
                return arrayList;
            case 17:
                ((Integer) obj2).getClass();
                tqi.b((z110) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 18:
                Pair pair = (Pair) obj;
                pair.getClass();
                return ((o1r) obj3).invoke(pair.b, pair.c, obj2);
            case 19:
                ((Integer) obj2).getClass();
                ((LiveShareExtendEndTimeDialog) obj3).d0((rk5) obj, p45.i0(1));
                return Unit.a;
            case 20:
                ((Integer) obj2).getClass();
                ((LiveShareNoConnectionDialog) obj3).d0((rk5) obj, p45.i0(1));
                return Unit.a;
            case 21:
                ((Integer) obj2).getClass();
                ((LiveShareSettingsFragment) obj3).Content((rk5) obj, p45.i0(1));
                return Unit.a;
            case 22:
                ((aky) obj3).d(((z1o) obj2).a);
                return Unit.a;
            case 23:
                ((Integer) obj2).getClass();
                ((MapAlreadyDownloadedDialog) obj3).d0((rk5) obj, p45.i0(1));
                return Unit.a;
            case 24:
                ((Integer) obj2).getClass();
                ((MapLayerMenuSheetFragment) obj3).Content((rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj2).getClass();
                ((MapOptionsConfirmationDialogFragment) obj3).d0((rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Integer) obj2).getClass();
                x9j.m((oqk) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                nnx nnxVar = (nnx) obj3;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    h1r h1rVar = i1r.Companion;
                    i1r i1rVarZ = chj.Z(nnxVar);
                    h1rVar.getClass();
                    h1r.a(i1rVarZ).a(phw.n(l7l.b, 20.0f), wceVar5, 6);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    wceVar6.F0(118749005);
                    wceVar6.w(false);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            default:
                Long l = (Long) obj;
                l.getClass();
                Integer num = (Integer) obj2;
                num.getClass();
                ((jv1) ((tuc) obj3).c).invoke(l, num);
                return Unit.a;
        }
    }

    public /* synthetic */ pbf(Object obj, int i, byte b) {
        this.b = b;
        this.c = obj;
    }
}
