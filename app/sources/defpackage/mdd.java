package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mdd extends lwx implements Function1 {
    public boolean h;
    public final /* synthetic */ add i;
    public final /* synthetic */ els j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mdd(add addVar, els elsVar, Continuation continuation) {
        super(1, continuation);
        this.i = addVar;
        this.j = elsVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new mdd(this.i, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((mdd) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        els elsVar = this.j;
        if (!z) {
            hzg.W(obj);
            pq8 pq8Var = o41.c;
            Object obj2 = elsVar.b;
            if (obj2 == pq8Var) {
                obj2 = null;
            }
            this.h = true;
            if (this.i.emit(obj2, this) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        elsVar.b = null;
        return Unit.a;
    }
}
