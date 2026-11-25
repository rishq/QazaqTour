package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ebc implements PointerInputEventHandler {
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ fqw d;
    public final /* synthetic */ uhl e;

    public ebc(float f, float f2, fqw fqwVar, uhl uhlVar) {
        this.b = f;
        this.c = f2;
        this.d = fqwVar;
        this.e = uhlVar;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(wsq wsqVar, Continuation continuation) {
        Object objE = sdy.e(wsqVar, null, new dbc(this.b, this.c, this.d, this.e), continuation, 7);
        return objE == vo6.COROUTINE_SUSPENDED ? objE : Unit.a;
    }
}
