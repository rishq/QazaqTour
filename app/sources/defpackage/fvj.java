package defpackage;

import com.alltrails.alltrails.ui.map.util.MapDisplayFragment;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.coroutine.MapboxMapExtKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fvj extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ MapDisplayFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fvj(MapDisplayFragment mapDisplayFragment, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = mapDisplayFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        MapDisplayFragment mapDisplayFragment = this.j;
        switch (b) {
            case 0:
                return new fvj(mapDisplayFragment, continuation, (byte) 0);
            default:
                return new fvj(mapDisplayFragment, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((fvj) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        ycd styleLoadedEvents;
        byte b = this.h;
        MapDisplayFragment mapDisplayFragment = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    g1s g1sVar = mapDisplayFragment.getViewModel().X;
                    avj avjVar = new avj(mapDisplayFragment, (byte) 4);
                    this.i = true;
                    if (g1sVar.b.collect(avjVar, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    MapboxMap mapboxMap = mapDisplayFragment.getMapboxMap();
                    if (mapboxMap != null && (styleLoadedEvents = MapboxMapExtKt.getStyleLoadedEvents(mapboxMap)) != null) {
                        vuj vujVar = new vuj(mapDisplayFragment, null, (byte) 1);
                        this.i = true;
                        if (uq50.r(styleLoadedEvents, vujVar, this) == vo6Var2) {
                            return vo6Var2;
                        }
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
