package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class y03 implements PointerInputEventHandler {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ y03(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(wsq wsqVar, Continuation continuation) {
        Object objE;
        byte b = this.b;
        Continuation continuation2 = null;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                Function1 function1 = (Function1) obj2;
                return (function1 == null || (objE = sdy.e(wsqVar, null, new x03((List) obj, function1, (byte) 0), continuation, 7)) != vo6.COROUTINE_SUSPENDED) ? Unit.a : objE;
            case 1:
                Object objE2 = sdy.e(wsqVar, null, new nb4(obj2, obj, (byte) 3), continuation, 7);
                return objE2 == vo6.COROUTINE_SUSPENDED ? objE2 : Unit.a;
            case 2:
                Object objA0 = al6.a0(new zx5((Object) wsqVar, obj2, obj, (Continuation) null, (byte) 4), continuation);
                return objA0 == vo6.COROUTINE_SUSPENDED ? objA0 : Unit.a;
            case 3:
                Object objE3 = sdy.e(wsqVar, null, new uxd(obj2, obj, (byte) 28), continuation, 7);
                return objE3 == vo6.COROUTINE_SUSPENDED ? objE3 : Unit.a;
            case 4:
                Object objK = ln1.k(wsqVar, (kl8) obj2, (vfv) obj, continuation);
                return objK == vo6.COROUTINE_SUSPENDED ? objK : Unit.a;
            case 5:
                Object objJ = bb20.j(wsqVar, new ijj((rgv) obj2, (ofv) obj, continuation2, (byte) 1), continuation);
                return objJ == vo6.COROUTINE_SUSPENDED ? objJ : Unit.a;
            default:
                Object objJ2 = bb20.j(wsqVar, new gbx((Function1) obj2, (Function1) obj, null), continuation);
                return objJ2 == vo6.COROUTINE_SUSPENDED ? objJ2 : Unit.a;
        }
    }
}
