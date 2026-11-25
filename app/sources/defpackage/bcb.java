package defpackage;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.alltrails.ui.homepage.hybrid.compose.ExploreFragment;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bcb implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ e1i c;
    public final /* synthetic */ ExploreFragment d;
    public final /* synthetic */ uhl e;
    public final /* synthetic */ w5x f;

    public /* synthetic */ bcb(e1i e1iVar, ExploreFragment exploreFragment, uhl uhlVar, w5x w5xVar, byte b) {
        this.b = b;
        this.c = e1iVar;
        this.d = exploreFragment;
        this.e = uhlVar;
        this.f = w5xVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                dgh[] dghVarArr = ExploreFragment.O;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k8 k8VarZ = sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
                    nn3.Companion.getClass();
                    nn3 nn3VarA = mn3.a();
                    nn3 nn3Var = nn3.Prod;
                    b39.b(k8VarZ, false, new phy(!(nn3VarA == nn3Var), !(mn3.a() == nn3Var)), szr.K(325329080, wceVar, new bcb(this.c, this.d, this.e, this.f, (byte) 1)), wceVar, 3072, 2);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ExploreFragment exploreFragment = this.d;
                xvh xvhVar = exploreFragment.G;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                dgh[] dghVarArr2 = ExploreFragment.O;
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    k7w k7wVar = (k7w) this.e.getValue();
                    whb whbVar = (whb) this.f.getValue();
                    Object objO0 = wceVar2.o0();
                    pk5 pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        xmb xmbVar = new xmb(exploreFragment.W(), exploreFragment.V(), exploreFragment.X(), exploreFragment.Y(), (vzf) exploreFragment.l.getValue(), (ekb) exploreFragment.o.getValue(), (tmw) exploreFragment.p.getValue(), (m230) exploreFragment.d.getValue(), (q5z) exploreFragment.f.getValue(), (q5z) exploreFragment.g.getValue());
                        wceVar2.R0(xmbVar);
                        objO0 = xmbVar;
                    }
                    xmb xmbVar2 = (xmb) objO0;
                    Object objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        s9 s9Var = (s9) exploreFragment.U().f;
                        s9Var.getClass();
                        ws10 ws10Var = s9Var.a.k;
                        ws10Var.getClass();
                        objO1 = Boolean.valueOf(ws10Var.u());
                        wceVar2.R0(objO1);
                    }
                    boolean zBooleanValue = ((Boolean) objO1).booleanValue();
                    Object objO2 = wceVar2.o0();
                    if (objO2 == pk5Var) {
                        yvb yvbVar = new yvb((p8o) exploreFragment.L.getValue(), (zgz) xvhVar.getValue(), new acb(exploreFragment, (byte) 25));
                        zgz zgzVar = (zgz) xvhVar.getValue();
                        acb acbVar = new acb(exploreFragment, (byte) 26);
                        lse lseVar = (lse) exploreFragment.U().j;
                        k1d k1dVar = (k1d) exploreFragment.U().q;
                        Resources resources = exploreFragment.getResources();
                        resources.getClass();
                        ylb ylbVar = new ylb(zgzVar, acbVar, lseVar, k1dVar, resources, (n8b) exploreFragment.U().F);
                        qjb qjbVar = new qjb((gdb) exploreFragment.I.getValue(), (bhz) exploreFragment.H.getValue(), (r6p) exploreFragment.J.getValue(), (pz1) exploreFragment.K.getValue(), (lse) exploreFragment.U().j, new acb(exploreFragment, (byte) 27));
                        rhb rhbVar = new rhb((String) exploreFragment.U().d, (t7k) exploreFragment.U().B, exploreFragment.getTelemetry(), (un8) exploreFragment.U().t, new acb(exploreFragment, (byte) 28), new acb(exploreFragment, (byte) 29), new ccb(exploreFragment, (byte) 0));
                        iz7 iz7Var = (iz7) exploreFragment.U().D;
                        Object value = ((xvh) exploreFragment.U().M).getValue();
                        value.getClass();
                        objO2 = new vmb(yvbVar, ylbVar, qjbVar, rhbVar, iz7Var, (ene) value, exploreFragment.F, new ccb(exploreFragment, (byte) 1), new ccb(exploreFragment, (byte) 3), zBooleanValue);
                        wceVar2.R0(objO2);
                    }
                    vmb vmbVar = (vmb) objO2;
                    Object objO3 = wceVar2.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new umb(new xvb(new z7b(0, exploreFragment.a0(), ogb.class, "onRecenterMapButtonClick", "onRecenterMapButtonClick()V", 0, HttpConstants.CR), new jv1(2, exploreFragment, ExploreFragment.class, "onCustomRouteClick", "onCustomRouteClick(II)V", 0, (byte) 21), new ybb(exploreFragment, (byte) 9), new ybb(exploreFragment, HttpConstants.CR), new uu1(exploreFragment, (byte) 19)), new qtb(new adb(1, exploreFragment, ExploreFragment.class, "onAppliedFilterChipClearClick", "onAppliedFilterChipClearClick(Ljava/lang/String;)V", 0, (byte) 0), new acb(exploreFragment, (byte) 21), new acb(exploreFragment, (byte) 22), new z7b(0, exploreFragment, ExploreFragment.class, "expandResultsBottomSheetFromCollapsedState", "expandResultsBottomSheetFromCollapsedState()V", 0, (byte) 23), new vi7(1, exploreFragment, ExploreFragment.class, "resultsSheetScrollPositionChange", "resultsSheetScrollPositionChange(Z)V", 0, (byte) 22), new z7b(0, exploreFragment, ExploreFragment.class, "onNlsInfoIconClick", "onNlsInfoIconClick()V", 0, (byte) 11), new b7a((byte) 14), new ybb(exploreFragment, (byte) 14)), new qhb(new jv1(2, exploreFragment.V(), hvb.class, "onNewSheetScopeState", "onNewSheetScopeState(Lcom/alltrails/denali/compose/foundation/sheet/SheetBehaviorScope;F)V", 0, (byte) 20), new acb(exploreFragment, (byte) 23), new ybb(exploreFragment, (byte) 15), new z7b(0, exploreFragment.Z(), tfb.class, "createFlexMapBoundsChangeFlow", "createFlexMapBoundsChangeFlow()Lkotlinx/coroutines/flow/Flow;", 0, (byte) 12), new vi7(1, exploreFragment.W(), q3c.class, "showLandBoundariesDetailSheet", "showLandBoundariesDetailSheet(Lcom/alltrails/overlays/ui/landboundaries/details/LandBoundariesDetailsSheetViewState$Show;)V", 0, (byte) 23), new vi7(1, exploreFragment.e0(), pub.class, "hideResultsBottomSheet", "hideResultsBottomSheet(Z)V", 0, (byte) 24), new acb(exploreFragment, (byte) 24), new ybb(exploreFragment, (byte) 10), new z7b(0, exploreFragment.a0(), ogb.class, "on2dClick", "on2dClick()V", 0, (byte) 14), new z7b(0, exploreFragment.a0(), ogb.class, "on3dClick", "on3dClick()V", 0, (byte) 15), new z7b(0, exploreFragment.a0(), ogb.class, "onCompassButtonClicked", "onCompassButtonClicked()V", 0, (byte) 16), new acb(exploreFragment, (byte) 15), new vi7(1, exploreFragment.W(), q3c.class, "setIamDismissingAction", "setIamDismissingAction(Lcom/alltrails/alltrails/util/analytics/AnalyticsEnumerations$IAMDismissingActionValues;)V", 0, (byte) 25), new ybb(exploreFragment, (byte) 11), new vi7(1, exploreFragment, ExploreFragment.class, "onOverlayCardShowingChange", "onOverlayCardShowingChange(Z)V", 0, (byte) 26)), new jkb(new z7b(0, exploreFragment, ExploreFragment.class, "showOfflineMapsUpsell", "showOfflineMapsUpsell()V", 0, (byte) 17), new z7b(0, exploreFragment, ExploreFragment.class, "navigateToDownloads", "navigateToDownloads()V", 0, (byte) 18), new z7b(0, exploreFragment, ExploreFragment.class, "getSearchOrigin", "getSearchOrigin()Lcom/alltrails/alltrails/util/analytics/AnalyticsEnumerations$SearchOriginValues;", 0, (byte) 19), new acb(exploreFragment, (byte) 16), new vi7(1, exploreFragment, ExploreFragment.class, "onAppliedFilterChipClearClick", "onAppliedFilterChipClearClick(Ljava/lang/String;)V", 0, (byte) 27), new acb(exploreFragment, (byte) 18), new vi7(1, exploreFragment, ExploreFragment.class, "onSortOptionSelected", "onSortOptionSelected(Lcom/alltrails/filters/ui/sort/ExploreSortOptionId;)V", 0, (byte) 28), new acb(exploreFragment, (byte) 19), new ybb(exploreFragment, (byte) 12), new z7b(0, exploreFragment, ExploreFragment.class, "handleDistanceAwayLocationPermission", "handleDistanceAwayLocationPermission()V", 0, (byte) 20)), new z7b(0, exploreFragment.c0(), qkb.class, "setHeatmapOverlayState", "setHeatmapOverlayState()V", 0, (byte) 21), new acb(exploreFragment, (byte) 20), new vi7(1, exploreFragment, ExploreFragment.class, "onAppliedFilterChipClearClick", "onAppliedFilterChipClearClick(Ljava/lang/String;)V", 0, (byte) 29), new z7b(0, exploreFragment, ExploreFragment.class, "getSearchOrigin", "getSearchOrigin()Lcom/alltrails/alltrails/util/analytics/AnalyticsEnumerations$SearchOriginValues;", 0, (byte) 22));
                        wceVar2.R0(objO3);
                    }
                    uub.a(k7wVar, whbVar, this.c, xmbVar2, vmbVar, (umb) objO3, wceVar2, (xmb.k << 9) | 32768);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
