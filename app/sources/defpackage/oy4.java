package defpackage;

import com.mapbox.maps.MapView;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class oy4 extends lwx implements y3e {
    public /* synthetic */ MapView h;
    public final /* synthetic */ ArrayList i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oy4(ArrayList arrayList, Continuation continuation) {
        super(3, continuation);
        this.i = arrayList;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        oy4 oy4Var = new oy4(this.i, (Continuation) obj3);
        oy4Var.h = (MapView) obj2;
        return oy4Var.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        MapView mapView = this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        mapView.getMapboxMapDeprecated().getStyle(new ny4(this.i, (byte) 0));
        return Unit.a;
    }
}
