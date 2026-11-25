package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class z6k extends lwx implements Function1 {
    public final /* synthetic */ f7k h;
    public final /* synthetic */ aho i;
    public final /* synthetic */ qlo j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z6k(f7k f7kVar, aho ahoVar, qlo qloVar, Continuation continuation) {
        super(1, continuation);
        this.h = f7kVar;
        this.i = ahoVar;
        this.j = qloVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new z6k(this.h, this.i, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((z6k) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        this.h.f.b(new gho(((ygo) this.i).getPaywallTrigger(), this.j));
        return Unit.a;
    }
}
