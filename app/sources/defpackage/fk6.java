package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fk6 implements PointerInputEventHandler {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uhl c;

    public /* synthetic */ fk6(uhl uhlVar, byte b) {
        this.b = b;
        this.c = uhlVar;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(wsq wsqVar, Continuation continuation) {
        byte b = this.b;
        uhl uhlVar = this.c;
        switch (b) {
            case 0:
                Object objI = bb20.I(wsqVar, new s36(new z3r(wsqVar), l99.a, new vf(uhlVar, (byte) 14), null, (byte) 8), continuation);
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                if (objI != vo6Var) {
                    objI = Unit.a;
                }
                return objI == vo6Var ? objI : Unit.a;
            default:
                Object objJ = bb20.j(wsqVar, new vbe(uhlVar, null, (byte) 0), continuation);
                return objJ == vo6.COROUTINE_SUSPENDED ? objJ : Unit.a;
        }
    }
}
