package defpackage;

import com.mapbox.maps.MapView;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ctj extends lwx implements y3e {
    public /* synthetic */ MapView h;
    public final /* synthetic */ q9d i;
    public final /* synthetic */ uhl j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ctj(q9d q9dVar, uhl uhlVar, Continuation continuation) {
        super(3, continuation);
        this.i = q9dVar;
        this.j = uhlVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ctj ctjVar = new ctj(this.i, this.j, (Continuation) obj3);
        ctjVar.h = (MapView) obj2;
        return ctjVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        MapView mapView = this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        Set set = (Set) this.j.getValue();
        if (set != null && (!set.isEmpty())) {
            q9d q9dVar = this.i;
            if (!q9dVar.a.isEmpty()) {
                mapView.getMapboxMapDeprecated().getStyle(new cc5(q9dVar, (byte) 4));
                return Unit.a;
            }
        }
        return Unit.a;
    }
}
