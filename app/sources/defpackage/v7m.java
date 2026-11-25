package defpackage;

import android.util.DisplayMetrics;
import com.alltrails.alltrails.ui.navigator.NavigatorComposeFragment;
import com.mapbox.maps.MapView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v7m extends lwx implements y3e {
    public /* synthetic */ MapView h;
    public final /* synthetic */ NavigatorComposeFragment i;
    public final /* synthetic */ DisplayMetrics j;
    public final /* synthetic */ float k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v7m(NavigatorComposeFragment navigatorComposeFragment, DisplayMetrics displayMetrics, float f, Continuation continuation) {
        super(3, continuation);
        this.i = navigatorComposeFragment;
        this.j = displayMetrics;
        this.k = f;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DisplayMetrics displayMetrics = this.j;
        float f = this.k;
        v7m v7mVar = new v7m(this.i, displayMetrics, f, (Continuation) obj3);
        v7mVar.h = (MapView) obj2;
        return v7mVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        MapView mapView = this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        NavigatorComposeFragment navigatorComposeFragment = this.i;
        l8i viewLifecycleOwner = navigatorComposeFragment.getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        un8 un8Var = new un8(viewLifecycleOwner);
        e1s e1sVar = navigatorComposeFragment.u0().t;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new u7m(un8Var, k7i.RESUMED, e1sVar, (Continuation) null, navigatorComposeFragment, this.j, this.k, mapView), 3);
        return Unit.a;
    }
}
