package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class szh implements PointerInputEventHandler {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ szh(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(wsq wsqVar, Continuation continuation) {
        byte b = this.b;
        Continuation continuation2 = null;
        Object obj = this.c;
        switch (b) {
            case 0:
                Object objA0 = al6.a0(new c2f((Object) wsqVar, obj, continuation2, (byte) 27), continuation);
                return objA0 == vo6.COROUTINE_SUSPENDED ? objA0 : Unit.a;
            default:
                Object objC1 = ((uwx) wsqVar).c1(new agv((Function1) obj, null), continuation);
                return objC1 == vo6.COROUTINE_SUSPENDED ? objC1 : Unit.a;
        }
    }
}
