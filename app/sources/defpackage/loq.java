package defpackage;

import com.mapbox.maps.MapView;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class loq extends lwx implements y3e {
    public /* synthetic */ MapView h;
    public final /* synthetic */ tfg i;
    public final /* synthetic */ xje j;
    public final /* synthetic */ List k;
    public final /* synthetic */ uhl l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public loq(tfg tfgVar, xje xjeVar, List list, uhl uhlVar, Continuation continuation) {
        super(3, continuation);
        this.i = tfgVar;
        this.j = xjeVar;
        this.k = list;
        this.l = uhlVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        List list = this.k;
        uhl uhlVar = this.l;
        loq loqVar = new loq(this.i, this.j, list, uhlVar, (Continuation) obj3);
        loqVar.h = (MapView) obj2;
        return loqVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        MapView mapView = this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        mapView.getMapboxMapDeprecated().getStyle(new qsj(this.i, this.j, this.k, this.l, (byte) 1));
        return Unit.a;
    }
}
