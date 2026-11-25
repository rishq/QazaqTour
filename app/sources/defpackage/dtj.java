package defpackage;

import com.mapbox.maps.MapView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dtj extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public /* synthetic */ MapView i;
    public final /* synthetic */ Function1 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dtj(byte b, Continuation continuation, Function1 function1) {
        super(3, continuation);
        this.h = b;
        this.j = function1;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MapView mapView = (MapView) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (this.h) {
            case 0:
                dtj dtjVar = new dtj((byte) 0, continuation, this.j);
                dtjVar.i = mapView;
                return dtjVar.invokeSuspend(Unit.a);
            default:
                dtj dtjVar2 = new dtj((byte) 1, continuation, this.j);
                dtjVar2.i = mapView;
                return dtjVar2.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Function1 function1 = this.j;
        MapView mapView = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function1.invoke(mapView);
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function1.invoke(mapView);
                break;
        }
        return Unit.a;
    }
}
