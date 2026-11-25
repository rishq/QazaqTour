package defpackage;

import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.StyleDataLoaded;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wbk extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ ack j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wbk(ack ackVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = ackVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ack ackVar = this.j;
        switch (b) {
            case 0:
                wbk wbkVar = new wbk(ackVar, continuation, (byte) 0);
                wbkVar.i = obj;
                return wbkVar;
            case 1:
                wbk wbkVar2 = new wbk(ackVar, continuation, (byte) 1);
                wbkVar2.i = obj;
                return wbkVar2;
            default:
                wbk wbkVar3 = new wbk(ackVar, continuation, (byte) 2);
                wbkVar3.i = obj;
                return wbkVar3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        StyleDataLoaded styleDataLoaded = (StyleDataLoaded) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((wbk) create(styleDataLoaded, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        ack ackVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                MapboxLogger.logD("MapStyleNode", ackVar + " - styleDataLoaded: " + ((StyleDataLoaded) this.i));
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                MapboxLogger.logD("MapStyleNode", ackVar + " - styleSourcesLoaded: " + ((StyleDataLoaded) this.i));
                break;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                MapboxLogger.logD("MapStyleNode", ackVar + " - styleSpritesLoaded: " + ((StyleDataLoaded) this.i));
                break;
        }
        return Unit.a;
    }
}
