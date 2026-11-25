package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yl9 extends lwx implements Function2 {
    public final /* synthetic */ double h;
    public final /* synthetic */ double i;
    public final /* synthetic */ acb j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yl9(double d, double d2, acb acbVar, Continuation continuation) {
        super(2, continuation);
        this.h = d;
        this.i = d2;
        this.j = acbVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new yl9(this.h, this.i, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((yl9) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        if (this.h < this.i) {
            this.j.invoke();
        }
        return Unit.a;
    }
}
