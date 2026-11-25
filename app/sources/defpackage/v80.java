package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v80 implements PointerInputEventHandler {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function0 c;

    public /* synthetic */ v80(Function0 function0, byte b) {
        this.b = b;
        this.c = function0;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(wsq wsqVar, Continuation continuation) {
        byte b = this.b;
        Function0 function0 = this.c;
        switch (b) {
            case 0:
                Object objE = sdy.e(wsqVar, null, new qk(function0, (byte) 1), continuation, 7);
                return objE == vo6.COROUTINE_SUSPENDED ? objE : Unit.a;
            case 1:
                Object objE2 = sdy.e(wsqVar, null, new qk(function0, (byte) 5), continuation, 7);
                return objE2 == vo6.COROUTINE_SUSPENDED ? objE2 : Unit.a;
            case 2:
                Object objE3 = sdy.e(wsqVar, null, new zik(function0, (byte) 3), continuation, 7);
                return objE3 == vo6.COROUTINE_SUSPENDED ? objE3 : Unit.a;
            default:
                Object objC1 = ((uwx) wsqVar).c1(new vbe(function0, null, (byte) 1), continuation);
                return objC1 == vo6.COROUTINE_SUSPENDED ? objC1 : Unit.a;
        }
    }
}
