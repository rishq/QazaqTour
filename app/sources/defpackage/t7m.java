package defpackage;

import android.util.DisplayMetrics;
import com.alltrails.alltrails.ui.navigator.NavigatorComposeFragment;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class t7m extends lwx implements Function2 {
    public final /* synthetic */ byte h = 1;
    public /* synthetic */ Object i;
    public final /* synthetic */ NavigatorComposeFragment j;
    public final /* synthetic */ DisplayMetrics k;
    public final /* synthetic */ float l;
    public final /* synthetic */ MapView m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t7m(NavigatorComposeFragment navigatorComposeFragment, DisplayMetrics displayMetrics, float f, MapView mapView, Continuation continuation) {
        super(2, continuation);
        this.j = navigatorComposeFragment;
        this.k = displayMetrics;
        this.l = f;
        this.m = mapView;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                t7m t7mVar = new t7m(continuation, this.j, this.k, this.l, this.m);
                t7mVar.i = obj;
                return t7mVar;
            default:
                t7m t7mVar2 = new t7m(this.j, this.k, this.l, this.m, continuation);
                t7mVar2.i = obj;
                return t7mVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((t7m) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((t7m) create((tqq) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        NavigatorComposeFragment navigatorComposeFragment = this.j;
        switch (b) {
            case 0:
                Object obj2 = this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                uum uumVar = (uum) obj2;
                if (uumVar == null) {
                    k530.a();
                    return null;
                }
                pv5 pv5Var = navigatorComposeFragment.C;
                if (pv5Var == null) {
                    Intrinsics.l("panToSelectionIfOutOfViewUseCase");
                    throw null;
                }
                Point pointR = tsi.R(uumVar.a);
                this.k.getClass();
                pv5Var.j(this.l, this.k, this.m, pointR, new y5h(navigatorComposeFragment, uumVar, (byte) 16));
                return Unit.a;
            default:
                tqq tqqVar = (tqq) this.i;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (tqqVar != null) {
                    if (tqqVar instanceof rqq) {
                        pv5 pv5Var2 = navigatorComposeFragment.C;
                        if (pv5Var2 == null) {
                            Intrinsics.l("panToSelectionIfOutOfViewUseCase");
                            throw null;
                        }
                        Point pointR2 = tsi.R(((rqq) tqqVar).a.g);
                        DisplayMetrics displayMetrics = this.k;
                        displayMetrics.getClass();
                        pv5Var2.j(this.l, displayMetrics, this.m, pointR2, new xfi((Object) navigatorComposeFragment, (Object) tqqVar, (byte) 29));
                    } else if (tqqVar instanceof qqq) {
                        navigatorComposeFragment.t0().R(new f68(((qqq) tqqVar).a));
                    } else if (tqqVar instanceof sqq) {
                        sqq sqqVar = (sqq) tqqVar;
                        navigatorComposeFragment.s0().U(String.valueOf(sqqVar.a), sqqVar.b);
                    }
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t7m(Continuation continuation, NavigatorComposeFragment navigatorComposeFragment, DisplayMetrics displayMetrics, float f, MapView mapView) {
        super(2, continuation);
        this.j = navigatorComposeFragment;
        this.k = displayMetrics;
        this.l = f;
        this.m = mapView;
    }
}
