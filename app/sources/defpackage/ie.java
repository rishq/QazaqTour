package defpackage;

import com.mapbox.maps.MapView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ie extends lwx implements y3e {
    public /* synthetic */ MapView h;
    public final /* synthetic */ uex i;
    public final /* synthetic */ uex j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie(uex uexVar, uex uexVar2, Continuation continuation) {
        super(3, continuation);
        this.i = uexVar;
        this.j = uexVar2;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ie ieVar = new ie(this.i, this.j, (Continuation) obj3);
        ieVar.h = (MapView) obj2;
        return ieVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        MapView mapView = this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        mapView.getMapboxMapDeprecated().getStyle(new he(this.i, this.j, (byte) 0));
        return Unit.a;
    }
}
