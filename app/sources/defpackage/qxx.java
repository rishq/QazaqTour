package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qxx extends lwx implements Function2 {
    public /* synthetic */ Object h;
    public final /* synthetic */ float i;
    public final /* synthetic */ sxx j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qxx(float f, sxx sxxVar, Continuation continuation) {
        super(2, continuation);
        this.i = f;
        this.j = sxxVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        qxx qxxVar = new qxx(this.i, this.j, continuation);
        qxxVar.h = obj;
        return qxxVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((qxx) create((er9) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        ((er9) this.h).a(this.i - this.j.g.g());
        return Unit.a;
    }
}
