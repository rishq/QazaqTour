package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.qazaqtour.invalid.localmunity.service.privacy.PrivacyPreferenceType;
import com.qazaqtour.invalid.localmunity.service.privacy.a;
import com.qazaqtour.qazaqtour.ui.map.layermenu.MapLayerMenuSheetFragment;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsConfirmationDialogFragment;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorComposeFragment;
import com.qazaqtour.qazaqtour.ui.saved.SavedActivity;
import com.qazaqtour.qazaqtour.ui.settings.privacy.chooser.PrivacyPreferenceChooserBottomSheetFragment;
import com.qazaqtour.qazaqtour.ui.sharing.BaseShareFragment;
import com.qazaqtour.qazaqtour.ui.sharing.MapShareFragment;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.qazaqtour.shared.privacy.level.domain.android.PrivacyPreferenceChooserConfiguration;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ewj extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ewj(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = obj;
        this.j = obj2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                return new ewj((gxj) this.i, (List) obj2, continuation, (byte) 0);
            case 1:
                ewj ewjVar = new ewj(continuation, (MapLayerMenuSheetFragment) obj2);
                ewjVar.i = obj;
                return ewjVar;
            case 2:
                ewj ewjVar2 = new ewj((g4k) obj2, continuation, (byte) 2);
                ewjVar2.i = obj;
                return ewjVar2;
            case 3:
                return new ewj((g4k) this.i, (w23) obj2, continuation, (byte) 3);
            case 4:
                ewj ewjVar3 = new ewj((nad) obj2, continuation, (byte) 4);
                ewjVar3.i = obj;
                return ewjVar3;
            case 5:
                ewj ewjVar4 = new ewj((nad) obj2, continuation, (byte) 5);
                ewjVar4.i = obj;
                return ewjVar4;
            case 6:
                ewj ewjVar5 = new ewj((nad) obj2, continuation, (byte) 6);
                ewjVar5.i = obj;
                return ewjVar5;
            case 7:
                ewj ewjVar6 = new ewj((nad) obj2, continuation, (byte) 7);
                ewjVar6.i = obj;
                return ewjVar6;
            case 8:
                ewj ewjVar7 = new ewj((nad) obj2, continuation, (byte) 8);
                ewjVar7.i = obj;
                return ewjVar7;
            case 9:
                ewj ewjVar8 = new ewj((nad) obj2, continuation, (byte) 9);
                ewjVar8.i = obj;
                return ewjVar8;
            case 10:
                ewj ewjVar9 = new ewj((nad) obj2, continuation, (byte) 10);
                ewjVar9.i = obj;
                return ewjVar9;
            case 11:
                ewj ewjVar10 = new ewj((nad) obj2, continuation, (byte) 11);
                ewjVar10.i = obj;
                return ewjVar10;
            case 12:
                ewj ewjVar11 = new ewj((nad) obj2, continuation, (byte) 12);
                ewjVar11.i = obj;
                return ewjVar11;
            case 13:
                return new ewj((MapShareFragment) this.i, (a) obj2, continuation, HttpConstants.CR);
            case 14:
                ewj ewjVar12 = new ewj((xck) obj2, continuation, (byte) 14);
                ewjVar12.i = obj;
                return ewjVar12;
            case 15:
                ewj ewjVar13 = new ewj((k3l) obj2, continuation, (byte) 15);
                ewjVar13.i = obj;
                return ewjVar13;
            case 16:
                ewj ewjVar14 = new ewj((vl40) obj2, continuation, (byte) 16);
                ewjVar14.i = obj;
                return ewjVar14;
            case 17:
                return new ewj((Function1) this.i, (r1w) obj2, continuation, (byte) 17);
            case 18:
                return new ewj((Function1) this.i, (t1w) obj2, continuation, (byte) 18);
            case 19:
                return new ewj((Function1) this.i, (s1w) obj2, continuation, (byte) 19);
            case 20:
                ewj ewjVar15 = new ewj((s9l) obj2, continuation, (byte) 20);
                ewjVar15.i = obj;
                return ewjVar15;
            case 21:
                ewj ewjVar16 = new ewj((ch10) obj2, continuation, (byte) 21);
                ewjVar16.i = obj;
                return ewjVar16;
            case 22:
                return new ewj((xil) this.i, (String) obj2, continuation, (byte) 22);
            case 23:
                return new ewj((ArrayList) this.i, (SnapshotStateList) obj2, continuation, (byte) 23);
            case 24:
                return new ewj((f5m) this.i, (Function1) obj2, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ewj ewjVar17 = new ewj((p5m) obj2, continuation, (byte) 25);
                ewjVar17.i = obj;
                return ewjVar17;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new ewj((NavigatorComposeFragment) this.i, (ViewGroup) obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new ewj((NavigatorComposeFragment) this.i, (List) obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ewj ewjVar18 = new ewj((com.qazaqtour.qazaqtour.ui.navigator.a) obj2, continuation, (byte) 28);
                ewjVar18.i = obj;
                return ewjVar18;
            default:
                return new ewj((pgm) this.i, (List) obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((ewj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((ewj) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((ewj) create((i1r) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((ewj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((ewj) create((irj) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((ewj) create((irj) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((ewj) create((irj) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((ewj) create((s4k) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((ewj) create((v4k) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((ewj) create((y4k) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((ewj) create((c5k) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((ewj) create((f5k) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((ewj) create((g5k) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((ewj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((ewj) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((ewj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((ewj) create((owk) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((ewj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((ewj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((ewj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((ewj) create((xgg) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((ewj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((ewj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((ewj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((ewj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((ewj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((ewj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((ewj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((ewj) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((ewj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        Object value2;
        h4k h4kVarF6;
        Object fctVar;
        xgg xggVar;
        byte b = this.h;
        boolean z = true;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar = ((gxj) this.i).I;
                List list = (List) obj2;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, hxj.a((hxj) value, false, null, null, null, null, list, false, false, null, 2015)));
                return Unit.a;
            case 1:
                MapLayerMenuSheetFragment mapLayerMenuSheetFragment = (MapLayerMenuSheetFragment) obj2;
                Object obj3 = this.i;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                d6k d6kVar = (d6k) obj3;
                if (d6kVar != null) {
                    if (d6kVar instanceof z5k) {
                        xh xhVar = mapLayerMenuSheetFragment.i;
                        if (xhVar == null) {
                            Intrinsics.l("mapOptionsDialogConnection");
                            throw null;
                        }
                        z5k z5kVar = (z5k) d6kVar;
                        long j = z5kVar.b;
                        ntk ntkVar = z5kVar.a;
                        String str = z5kVar.c;
                        y50.Companion.getClass();
                        y50 y50VarB = k50.b(str);
                        xhVar.I(new MapOptionsConfirmationDialogFragment.Parameters.DeleteMapDownload(j, ntkVar, str, y50VarB != null ? k50.a().contains(y50VarB) : false));
                    } else if (d6kVar instanceof a6k) {
                        xh xhVar2 = mapLayerMenuSheetFragment.i;
                        if (xhVar2 == null) {
                            Intrinsics.l("mapOptionsDialogConnection");
                            throw null;
                        }
                        a6k a6kVar = (a6k) d6kVar;
                        xhVar2.I(new MapOptionsConfirmationDialogFragment.Parameters.CancelMapDownload(a6kVar.a, a6kVar.b));
                    } else if (d6kVar instanceof b6k) {
                        xh xhVar3 = mapLayerMenuSheetFragment.i;
                        if (xhVar3 == null) {
                            Intrinsics.l("mapOptionsDialogConnection");
                            throw null;
                        }
                        xhVar3.I(new MapOptionsConfirmationDialogFragment.Parameters.CancelParkDownload(((b6k) d6kVar).a));
                    } else if (d6kVar instanceof c6k) {
                        xh xhVar4 = mapLayerMenuSheetFragment.i;
                        if (xhVar4 == null) {
                            Intrinsics.l("mapOptionsDialogConnection");
                            throw null;
                        }
                        c6k c6kVar = (c6k) d6kVar;
                        xhVar4.I(new MapOptionsConfirmationDialogFragment.Parameters.DeleteParkDownload(c6kVar.b, c6kVar.a));
                    } else if (d6kVar instanceof y5k) {
                        xh xhVar5 = mapLayerMenuSheetFragment.i;
                        if (xhVar5 == null) {
                            Intrinsics.l("mapOptionsDialogConnection");
                            throw null;
                        }
                        y5k y5kVar = (y5k) d6kVar;
                        xhVar5.I(new MapOptionsConfirmationDialogFragment.Parameters.DeleteAreaDownload(y5kVar.a, y5kVar.b));
                    } else if (d6kVar instanceof x5k) {
                        Context context = mapLayerMenuSheetFragment.getContext();
                        if (context != null) {
                            int i = SavedActivity.y1;
                            u8h u8hVar = mapLayerMenuSheetFragment.c;
                            if (u8hVar == null) {
                                Intrinsics.l("json");
                                throw null;
                            }
                            mapLayerMenuSheetFragment.startActivity(sju.h(context, u8hVar, new itl(qnl.Areas, null)));
                        }
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case 2:
                i1r i1rVar = (i1r) this.i;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                g4k g4kVar = (g4k) obj2;
                b6x b6xVar = g4kVar.c;
                b6xVar.getClass();
                e6x e6xVar2 = b6xVar.c;
                do {
                    value2 = e6xVar2.getValue();
                    j4k j4kVar = g4kVar.e;
                    h4kVarF6 = g4kVar.U4();
                    j4kVar.getClass();
                    h4kVarF6.getClass();
                } while (!e6xVar2.k(value2, h4k.d(h4kVarF6, null, 0, false, false, i1rVar, null, null, null, null, false, null, null, false, null, 65503)));
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Set set = g4k.K;
                ((g4k) this.i).Q6((w23) obj2);
                return Unit.a;
            case 4:
                irj irjVar = (irj) this.i;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((nad) obj2).invoke(irjVar);
                return Unit.a;
            case 5:
                irj irjVar2 = (irj) this.i;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((nad) obj2).invoke(irjVar2);
                return Unit.a;
            case 6:
                irj irjVar3 = (irj) this.i;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((nad) obj2).invoke(irjVar3);
                return Unit.a;
            case 7:
                s4k s4kVar = (s4k) this.i;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((nad) obj2).invoke(s4kVar);
                return Unit.a;
            case 8:
                v4k v4kVar = (v4k) this.i;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((nad) obj2).invoke(v4kVar);
                return Unit.a;
            case 9:
                y4k y4kVar = (y4k) this.i;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((nad) obj2).invoke(y4kVar);
                return Unit.a;
            case 10:
                c5k c5kVar = (c5k) this.i;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((nad) obj2).invoke(c5kVar);
                return Unit.a;
            case 11:
                f5k f5kVar = (f5k) this.i;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((nad) obj2).invoke(f5kVar);
                return Unit.a;
            case 12:
                g5k g5kVar = (g5k) this.i;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((nad) obj2).invoke(g5kVar);
                return Unit.a;
            case 13:
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                MapShareFragment mapShareFragment = (MapShareFragment) this.i;
                mapShareFragment.p0();
                b40 b40Var = mapShareFragment.B;
                long localId = b40Var != null ? b40Var.getLocalId() : 0L;
                b40 b40Var2 = mapShareFragment.B;
                Long l = b40Var2 != null ? new Long(b40Var2.getRemoteId()) : null;
                a aVar = (a) obj2;
                aVar.getClass();
                PrivacyPreferenceType.Map map = new PrivacyPreferenceType.Map(localId);
                if (l != null) {
                    localId = l.longValue();
                }
                PrivacyPreferenceChooserConfiguration.Default r8 = new PrivacyPreferenceChooserConfiguration.Default(map, aVar, Long.valueOf(localId));
                q qVarRequireActivity = mapShareFragment.requireActivity();
                qVarRequireActivity.getClass();
                y childFragmentManager = mapShareFragment.getChildFragmentManager();
                childFragmentManager.getClass();
                if (!qVarRequireActivity.isFinishing() && !qVarRequireActivity.isDestroyed() && childFragmentManager.F("PrivacyPreferenceChooserBottomSheetFragment") == null) {
                    androidx.fragment.app.a aVar2 = new androidx.fragment.app.a(childFragmentManager);
                    dgh[] dghVarArr = BaseShareFragment.r;
                    PrivacyPreferenceChooserBottomSheetFragment.w.getClass();
                    aVar2.j(0, us5.i(r8), "PrivacyPreferenceChooserBottomSheetFragment", 1);
                    aVar2.h(true, true);
                }
                return Unit.a;
            case 14:
                String str2 = (String) this.i;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar3 = ((xck) obj2).c;
                str2.getClass();
                zck zckVar = new zck(str2);
                e6xVar3.getClass();
                e6xVar3.m(null, zckVar);
                return Unit.a;
            case 15:
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                k3l k3lVar = (k3l) obj2;
                try {
                    ect ectVar = gct.c;
                    fctVar = ((nu50) k3lVar.f).a();
                    break;
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                return new gct(fctVar);
            case 16:
                owk owkVar = (owk) this.i;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((e6x) ((vl40) obj2).g).l(owkVar);
                return Unit.a;
            case 17:
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Function1 function1 = (Function1) this.i;
                r1w r1wVar = (r1w) obj2;
                int size = r1wVar.a.b.size();
                oyk oykVar = r1wVar.d;
                tfg tfgVar = r1wVar.a;
                if (tfgVar == null || !tfgVar.b.isEmpty()) {
                    Iterator it = tfgVar.b.iterator();
                    while (it.hasNext()) {
                        if (((gb4) it.next()) instanceof ab4) {
                        }
                    }
                    z = false;
                } else {
                    z = false;
                }
                function1.invoke(new pzv(new zxk(size, oykVar, z)));
                function1.invoke(rzv.a);
                return Unit.a;
            case 18:
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((Function1) this.i).invoke(new pzv(new ayk(((t1w) obj2).d)));
                return Unit.a;
            case 19:
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Function1 function2 = (Function1) this.i;
                function2.invoke(b0w.a);
                function2.invoke(new pzv(new wxk(((s1w) obj2).f)));
                return Unit.a;
            case 20:
                xgg xggVar2 = (xgg) this.i;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                s9l s9lVar = (s9l) obj2;
                UpsellTrigger upsellTrigger = s9lVar.f;
                upsellTrigger.getClass();
                if (upsellTrigger instanceof UpsellTrigger.Feature) {
                    xggVar = xgg.PaywallUpsell;
                } else if (upsellTrigger == UpsellTrigger.Generic.PostAuth) {
                    xggVar = xgg.PostAuthUpsell;
                } else {
                    xggVar = upsellTrigger == UpsellTrigger.Behavioral.SecondPageView ? xgg.NavigationUpsell : xgg.OtherUpsell;
                }
                if (xggVar2 == xggVar) {
                    dl20 dl20Var = s9lVar.d;
                    qxa qxaVar = dl20Var.c;
                    z8l z8lVar = z8l.a;
                    if (qxaVar != null) {
                        ((p8b) qxaVar).b(z8lVar);
                    }
                    ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) z8lVar, (Continuation) (objArr == true ? 1 : 0), (byte) 29), 3);
                }
                return Unit.a;
            case 21:
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                to6 to6Var = (to6) this.i;
                ch10 ch10Var = (ch10) obj2;
                c6x c6xVar = ch10Var.i;
                if (c6xVar != null) {
                    ln1.f0(to6Var, null, null, new w8l((Object) c6xVar, (Object) ch10Var, (Continuation) (objArr2 == true ? 1 : 0), (byte) 6), 3);
                }
                return Unit.a;
            case 22:
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                xil xilVar = (xil) this.i;
                File file = (File) xilVar.d.get(new vi20((String) obj2));
                if (file == null) {
                    return null;
                }
                xilVar.a.getClass();
                zt9 zt9VarA = uil.a(file);
                if (zt9VarA == null) {
                    return null;
                }
                mj6 mj6Var = til.a;
                ch10 ch10Var2 = (ch10) zt9VarA.c;
                ch10Var2.getClass();
                j61.J();
                LinkedHashMap linkedHashMap = til.b;
                File file2 = ch10Var2.c;
                ch10 ch10Var3 = (ch10) linkedHashMap.get(file2.getAbsolutePath());
                if (ch10Var3 != null) {
                    m7h m7hVar = (m7h) til.c.remove(file2.getAbsolutePath());
                    if (m7hVar != null) {
                        m7hVar.a(null);
                    }
                    dt8 dt8Var = ch10Var3.h;
                    if (dt8Var != null) {
                        ((u7h) dt8Var).a(null);
                    }
                    linkedHashMap.remove(ch10Var3.c.getAbsolutePath());
                    lwi.V(ch10Var2);
                }
                til.b();
                y1x y1xVar = (y1x) zt9VarA.e;
                if (y1xVar != null) {
                    cn3.x(y1xVar, "user requested cancel", null);
                }
                return Unit.a;
            case 23:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ArrayList arrayList = (ArrayList) this.i;
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj2;
                int size2 = arrayList.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    if (arrayList.get(i2) != null) {
                        rbc.f();
                        return null;
                    }
                    if (!snapshotStateList.contains(null)) {
                        snapshotStateList.add(null);
                    }
                }
                return Unit.a;
            case 24:
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                f5m f5mVar = (f5m) this.i;
                if (f5mVar != null) {
                    ((Function1) obj2).invoke(new n3m(f5mVar));
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                to6 to6Var2 = (to6) this.i;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                p5m p5mVar = (p5m) obj2;
                ln1.f0(to6Var2, p5mVar.h, null, new wdj((Object) p5mVar, (Continuation) (objArr3 == true ? 1 : 0), (byte) 14), 2);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                NavigatorComposeFragment navigatorComposeFragment = (NavigatorComposeFragment) this.i;
                dsm dsmVar = (dsm) navigatorComposeFragment.T1.getValue();
                ViewGroup viewGroup = (ViewGroup) obj2;
                l8i viewLifecycleOwner = navigatorComposeFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                dsmVar.getClass();
                viewGroup.getContext().getClass();
                li3 li3Var = new li3(new trm(dsmVar, (byte) 0), new ga6());
                hpk hpkVar = dsmVar.A;
                j3h j3hVar = dsmVar.B;
                yuf yufVar = dsmVar.y;
                List listJ = iz4.j(li3Var, new ji3(hpkVar, j3hVar, yufVar), new ki3(dsmVar.C, dsmVar.z, yufVar));
                listJ.getClass();
                opv opvVar = new opv();
                opvVar.b = viewGroup;
                opvVar.c = listJ;
                opvVar.d = viewLifecycleOwner;
                opvVar.e = new HashMap();
                dsmVar.x = opvVar;
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                NavigatorComposeFragment navigatorComposeFragment2 = (NavigatorComposeFragment) this.i;
                com.qazaqtour.qazaqtour.ui.navigator.a aVarR0 = navigatorComposeFragment2.r0();
                List list2 = (List) obj2;
                ln1.f0(a930.G(aVarR0), null, null, new sdm(aVarR0, list2.contains(qlo.HeatmapOverlay), null), 3);
                ((g0k) navigatorComposeFragment2.y1.getValue()).B6(list2);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                List list3 = (List) this.i;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                htm htmVar = new htm(list3);
                dgh[] dghVarArr2 = com.qazaqtour.qazaqtour.ui.navigator.a.q2;
                ((com.qazaqtour.qazaqtour.ui.navigator.a) obj2).L6(htmVar);
                return Unit.a;
            default:
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                pgm pgmVar = (pgm) this.i;
                List list4 = (List) obj2;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, list4));
                Iterator it2 = list4.iterator();
                while (it2.hasNext()) {
                    phd.g(((v30) it2.next()).a, arrayList2);
                }
                dc8 dc8Var = pgmVar.c;
                long[] jArrN0 = CollectionsKt.N0(arrayList2);
                List<qa8> listK = dc8Var.K(Arrays.copyOf(jArrN0, jArrN0.length));
                ArrayList arrayList3 = new ArrayList();
                for (qa8 qa8Var : listK) {
                    Long l2 = qa8Var.f;
                    Pair pair = l2 != null ? new Pair(Long.valueOf(qa8Var.b), Long.valueOf(l2.longValue())) : null;
                    if (pair != null) {
                        arrayList3.add(pair);
                    }
                }
                Map mapL = sjk.l(arrayList3);
                Set setF = nuv.f(CollectionsKt.Q0(arrayList2), mapL.keySet());
                if (!setF.isEmpty()) {
                    tfj.h(pgmVar.d, "NavigatorMapFeaturesDownloaderImpl", "Could not find map ids for trail ids: " + setF, null, null, null, 28);
                }
                List listM0 = CollectionsKt.M0(mapL.values());
                ArrayList arrayList4 = new ArrayList(jz4.q(10, listM0));
                Iterator it3 = listM0.iterator();
                while (it3.hasNext()) {
                    arrayList4.add(new r30(((Number) it3.next()).longValue()));
                }
                return arrayList4;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ewj(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ewj(Continuation continuation, MapLayerMenuSheetFragment mapLayerMenuSheetFragment) {
        super(2, continuation);
        this.h = (byte) 1;
        this.j = mapLayerMenuSheetFragment;
    }
}
