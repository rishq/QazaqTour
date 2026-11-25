package defpackage;

import com.mapbox.maps.MapView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class btj extends lwx implements y3e {
    public /* synthetic */ MapView h;
    public final /* synthetic */ Function1 i;
    public final /* synthetic */ uhl j;
    public final /* synthetic */ uhl k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public btj(Function1 function1, uhl uhlVar, uhl uhlVar2, Continuation continuation) {
        super(3, continuation);
        this.i = function1;
        this.j = uhlVar;
        this.k = uhlVar2;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        uhl uhlVar = this.j;
        uhl uhlVar2 = this.k;
        btj btjVar = new btj(this.i, uhlVar, uhlVar2, (Continuation) obj3);
        btjVar.h = (MapView) obj2;
        return btjVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        MapView mapView = this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        mapView.getMapboxMapDeprecated().getStyle(new njd(this.i, this.j, this.k, (byte) 1));
        return Unit.a;
    }
}
