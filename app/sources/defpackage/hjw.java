package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hjw extends lwx implements y3e {
    public /* synthetic */ float h;
    public final /* synthetic */ uhl i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hjw(uhl uhlVar, Continuation continuation) {
        super(3, continuation);
        this.i = uhlVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj2).floatValue();
        hjw hjwVar = new hjw(this.i, (Continuation) obj3);
        hjwVar.h = fFloatValue;
        return hjwVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        float f = this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        ((Function1) this.i.getValue()).invoke(new Float(f));
        return Unit.a;
    }
}
