package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ojw implements PointerInputEventHandler {
    public final /* synthetic */ lgl b;
    public final /* synthetic */ lgl c;
    public final /* synthetic */ w5x d;
    public final /* synthetic */ w5x e;
    public final /* synthetic */ uhl f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ float h;
    public final /* synthetic */ uhl i;

    public ojw(lgl lglVar, lgl lglVar2, fqw fqwVar, fqw fqwVar2, uhl uhlVar, boolean z, float f, uhl uhlVar2) {
        this.b = lglVar;
        this.c = lglVar2;
        this.d = fqwVar;
        this.e = fqwVar2;
        this.f = uhlVar;
        this.g = z;
        this.h = f;
        this.i = uhlVar2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(wsq wsqVar, Continuation continuation) {
        lgl lglVar = this.b;
        lgl lglVar2 = this.c;
        w5x w5xVar = this.d;
        w5x w5xVar2 = this.e;
        uhl uhlVar = this.f;
        Object objA0 = al6.a0(new njw(wsqVar, this.g, this.h, new zt9(lglVar, lglVar2, w5xVar, w5xVar2, uhlVar), this.d, this.i, this.e, uhlVar, null), continuation);
        return objA0 == vo6.COROUTINE_SUSPENDED ? objA0 : Unit.a;
    }
}
