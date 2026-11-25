package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fb1 extends lwx implements Function1 {
    public final /* synthetic */ hb1 h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb1(hb1 hb1Var, Object obj, Continuation continuation) {
        super(1, continuation);
        this.h = hb1Var;
        this.i = obj;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new fb1(this.h, this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((fb1) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        hb1 hb1Var = this.h;
        hb1Var.d();
        Object objC = hb1Var.c(this.i);
        ((nqw) hb1Var.c.c).setValue(objC);
        ((nqw) hb1Var.e).setValue(objC);
        return Unit.a;
    }
}
