package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p34 implements PointerInputEventHandler {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public p34(uhl uhlVar, vf1 vf1Var, Function2 function2) {
        this.b = (byte) 2;
        this.d = uhlVar;
        this.c = vf1Var;
        this.e = function2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(wsq wsqVar, Continuation continuation) {
        byte b = this.b;
        byte b2 = HttpConstants.CR;
        Object obj = this.e;
        Object obj2 = this.c;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                Object objE = sdy.e(wsqVar, null, new lr((h44) obj2, (uhl) obj3, (uhl) obj, b2), continuation, 7);
                return objE == vo6.COROUTINE_SUSPENDED ? objE : Unit.a;
            case 1:
                yth ythVar = (yth) obj2;
                byte b3 = 27;
                Object objI = tq9.i(wsqVar, new uxd(ythVar, (Function0) obj3, b3), new y2e(ythVar, (Function2) obj, b3), new sog(0, ythVar, yth.class, "cancel", "cancel()V", 0, (byte) 21), new pbf(ythVar, b2), continuation);
                return objI == vo6.COROUTINE_SUSPENDED ? objI : Unit.a;
            default:
                Object objE2 = sdy.e(wsqVar, null, new qks((uhl) obj3, (vf1) obj2, (Function2) obj, (byte) 24), continuation, 7);
                return objE2 == vo6.COROUTINE_SUSPENDED ? objE2 : Unit.a;
        }
    }

    public /* synthetic */ p34(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
