package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class uj00 implements PointerInputEventHandler {
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ uhl e;
    public final /* synthetic */ uhl f;

    public uj00(int i, int i2, int i3, uhl uhlVar, uhl uhlVar2) {
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = uhlVar;
        this.f = uhlVar2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(wsq wsqVar, Continuation continuation) {
        final int i = this.b;
        final int i2 = this.c;
        final int i3 = this.d;
        final uhl uhlVar = this.e;
        final uhl uhlVar2 = this.f;
        Object objH = tq9.h(wsqVar, new y89((byte) 8), new ga9((byte) 15), new ga9((byte) 16), new Function2() { // from class: tj00
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((ssq) obj).getClass();
                uhl uhlVar3 = uhlVar;
                uhlVar3.setValue(new z1o(z1o.b(((z1o) uhlVar3.getValue()).a, 1, ixr.c(Float.intBitsToFloat((int) (((z1o) obj2).a & 4294967295L)) + Float.intBitsToFloat((int) (((z1o) uhlVar3.getValue()).a & 4294967295L)), 0.0f, ((i - i2) - i3) - ((Number) uhlVar2.getValue()).intValue()))));
                return Unit.a;
            }
        }, continuation);
        return objH == vo6.COROUTINE_SUSPENDED ? objH : Unit.a;
    }
}
