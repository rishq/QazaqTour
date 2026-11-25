package defpackage;

import com.qazaqtour.qazaqtour.ui.map.util.MapDisplayFragment;
import com.mapbox.maps.StyleLoaded;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vuj extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ MapDisplayFragment i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vuj(MapDisplayFragment mapDisplayFragment, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = mapDisplayFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        MapDisplayFragment mapDisplayFragment = this.i;
        switch (b) {
            case 0:
                return new vuj(mapDisplayFragment, continuation, (byte) 0);
            default:
                return new vuj(mapDisplayFragment, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((vuj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((vuj) create((StyleLoaded) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        MapDisplayFragment mapDisplayFragment = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                mapDisplayFragment.orderContentLayersAboveOverlay();
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                mapDisplayFragment.orderContentLayersAboveOverlay();
                break;
        }
        return Unit.a;
    }
}
