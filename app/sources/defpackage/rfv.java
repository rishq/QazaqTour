package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rfv implements PointerInputEventHandler {
    public final /* synthetic */ byte b;
    public final /* synthetic */ aky c;

    public /* synthetic */ rfv(aky akyVar, byte b) {
        this.b = b;
        this.c = akyVar;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(wsq wsqVar, Continuation continuation) {
        switch (this.b) {
            case 0:
                Object objM = fti.M(wsqVar, this.c, continuation);
                return objM == vo6.COROUTINE_SUSPENDED ? objM : Unit.a;
            default:
                Object objM2 = fti.M(wsqVar, this.c, continuation);
                return objM2 == vo6.COROUTINE_SUSPENDED ? objM2 : Unit.a;
        }
    }
}
