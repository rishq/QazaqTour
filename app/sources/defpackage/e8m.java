package defpackage;

import android.content.Context;
import androidx.fragment.app.q;
import com.alltrails.alltrails.ui.navigator.NavigatorAction$RequestSheetAtState;
import com.alltrails.alltrails.ui.navigator.NavigatorComposeFragment;
import com.alltrails.alltrails.ui.navigator.a;
import com.alltrails.byot.ui.CustomRouteEditorActivity;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import com.alltrails.ugc.filter.ui.ReportAndBlockPostConfirmationDialogFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e8m extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ NavigatorComposeFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e8m(byte b, NavigatorComposeFragment navigatorComposeFragment, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.j = navigatorComposeFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        NavigatorComposeFragment navigatorComposeFragment = this.j;
        switch (b) {
            case 0:
                e8m e8mVar = new e8m((byte) 0, navigatorComposeFragment, continuation);
                e8mVar.i = obj;
                return e8mVar;
            case 1:
                e8m e8mVar2 = new e8m((byte) 1, navigatorComposeFragment, continuation);
                e8mVar2.i = obj;
                return e8mVar2;
            case 2:
                e8m e8mVar3 = new e8m((byte) 2, navigatorComposeFragment, continuation);
                e8mVar3.i = obj;
                return e8mVar3;
            default:
                e8m e8mVar4 = new e8m((byte) 3, navigatorComposeFragment, continuation);
                e8mVar4.i = obj;
                return e8mVar4;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((e8m) create(obj, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        NavigatorComposeFragment navigatorComposeFragment = this.j;
        Object obj2 = null;
        Object obj3 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!Intrinsics.f((k07) obj3, k07.a)) {
                    k530.a();
                    return null;
                }
                baw bawVarX0 = navigatorComposeFragment.x0();
                q qVarRequireActivity = navigatorComposeFragment.requireActivity();
                qVarRequireActivity.getClass();
                ((car) bawVarX0).c(qVarRequireActivity, UpsellTrigger.Feature.Paywall.RouteDirectionsNavigatorMenuCta, null);
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                zay zayVar = (zay) obj3;
                if (Intrinsics.f(zayVar, yay.a)) {
                    baw bawVarX1 = navigatorComposeFragment.x0();
                    q qVarRequireActivity2 = navigatorComposeFragment.requireActivity();
                    qVarRequireActivity2.getClass();
                    ((car) bawVarX1).c(qVarRequireActivity2, UpsellTrigger.Feature.Paywall.TapAnywhereMenuTakeMeThereCta, navigatorComposeFragment.V1);
                } else if (Intrinsics.f(zayVar, xay.a)) {
                    baw bawVarX2 = navigatorComposeFragment.x0();
                    q qVarRequireActivity3 = navigatorComposeFragment.requireActivity();
                    qVarRequireActivity3.getClass();
                    ((car) bawVarX2).c(qVarRequireActivity3, UpsellTrigger.Feature.Paywall.TapAnywhereMenuBuildCustomRouteCta, navigatorComposeFragment.W1);
                } else if (zayVar instanceof say) {
                    int i = CustomRouteEditorActivity.z;
                    Context contextRequireContext = navigatorComposeFragment.requireContext();
                    contextRequireContext.getClass();
                    mg0 mg0Var = mg0.TapAnywhereMenu;
                    u8h u8hVar = navigatorComposeFragment.N;
                    if (u8hVar == null) {
                        Intrinsics.l("json");
                        throw null;
                    }
                    navigatorComposeFragment.startActivity(vs5.i(contextRequireContext, mg0Var, u8hVar, ((say) zayVar).a, 16));
                } else if (zayVar instanceof ray) {
                    a aVarR0 = navigatorComposeFragment.r0();
                    vie vieVar = ((ray) zayVar).a;
                    vieVar.getClass();
                    ln1.f0(a930.G(aVarR0), null, null, new hdm(aVarR0, vieVar, my0.TapAnywhereMenu, null), 3);
                } else if (Intrinsics.f(zayVar, tay.a)) {
                    navigatorComposeFragment.w0().E6();
                    navigatorComposeFragment.r0().U3();
                } else if (zayVar instanceof uay) {
                    navigatorComposeFragment.u0().D6(null);
                    erq.F6(navigatorComposeFragment.w0(), ((uay) zayVar).a, gqq.b, null, null, null, 28);
                    navigatorComposeFragment.r0().B6(new NavigatorAction$RequestSheetAtState(f7w.MidExpanded));
                } else if (zayVar instanceof way) {
                    a aVarR1 = navigatorComposeFragment.r0();
                    h50 h50VarN1 = aVarR1.h.n1(((way) zayVar).a);
                    if (h50VarN1 != null) {
                        aVarR1.P(h50VarN1, aVarR1.Q6(h50VarN1), false);
                        aVarR1.A5(h50VarN1, gy0.Navigator, my0.TapAnywhereMenu);
                        aVarR1.B6(new dzl(h50VarN1));
                        aVarR1.B6(new NavigatorAction$RequestSheetAtState(f7w.MidExpanded));
                    }
                } else {
                    if (!(zayVar instanceof vay)) {
                        k530.a();
                        return null;
                    }
                    zum zumVarU0 = navigatorComposeFragment.u0();
                    for (Object obj4 : ((tum) navigatorComposeFragment.u0().p.b.getValue()).e.b) {
                        if (n9g.a(((gf00) obj4).c(), ((vay) zayVar).a)) {
                            obj2 = obj4;
                            zumVarU0.D6((gf00) obj2);
                        }
                    }
                    zumVarU0.D6((gf00) obj2);
                }
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                hho hhoVar = (hho) obj3;
                if (hhoVar != null) {
                    if (hhoVar instanceof gho) {
                        gho ghoVar = (gho) hhoVar;
                        baw bawVarX3 = navigatorComposeFragment.x0();
                        q qVarRequireActivity4 = navigatorComposeFragment.requireActivity();
                        qVarRequireActivity4.getClass();
                        ((car) bawVarX3).c(qVarRequireActivity4, ghoVar.a, (yj) navigatorComposeFragment.Z1.get(ghoVar.b));
                    } else if (hhoVar instanceof eho) {
                        navigatorComposeFragment.k0(((eho) hhoVar).a);
                    } else if (hhoVar instanceof fho) {
                        navigatorComposeFragment.j0(kotlin.collections.a.c(((fho) hhoVar).a));
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            default:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (Intrinsics.f((lho) obj3, lho.a)) {
                    new ReportAndBlockPostConfirmationDialogFragment().b0(navigatorComposeFragment.getChildFragmentManager(), "ReportAndBlockPostConfirmationDialogFragment");
                    return Unit.a;
                }
                k530.a();
                return null;
        }
    }
}
