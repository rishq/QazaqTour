package defpackage;

import com.mapbox.maps.MapView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jjp extends lwx implements y3e {
    public /* synthetic */ MapView h;
    public final /* synthetic */ njp i;
    public final /* synthetic */ uex j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jjp(njp njpVar, uex uexVar, Continuation continuation) {
        super(3, continuation);
        this.i = njpVar;
        this.j = uexVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        jjp jjpVar = new jjp(this.i, this.j, (Continuation) obj3);
        jjpVar.h = (MapView) obj2;
        return jjpVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        MapView mapView = this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        mapView.getMapboxMapDeprecated().getStyle(new he(this.i, this.j));
        return Unit.a;
    }
}
