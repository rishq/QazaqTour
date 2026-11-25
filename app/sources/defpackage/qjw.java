package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qjw implements PointerInputEventHandler {
    public final /* synthetic */ boolean b;
    public final /* synthetic */ float c;
    public final /* synthetic */ uhl d;
    public final /* synthetic */ w5x e;
    public final /* synthetic */ to6 f;
    public final /* synthetic */ qr9 g;
    public final /* synthetic */ uhl h;

    public qjw(boolean z, float f, uhl uhlVar, w5x w5xVar, to6 to6Var, qr9 qr9Var, uhl uhlVar2) {
        this.b = z;
        this.c = f;
        this.d = uhlVar;
        this.e = w5xVar;
        this.f = to6Var;
        this.g = qr9Var;
        this.h = uhlVar2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(wsq wsqVar, Continuation continuation) {
        Object objE = sdy.e(wsqVar, new pjw(this.b, this.c, this.d, this.e, null), new qks(this.f, this.g, this.h, (byte) 19), continuation, 3);
        return objE == vo6.COROUTINE_SUSPENDED ? objE : Unit.a;
    }
}
