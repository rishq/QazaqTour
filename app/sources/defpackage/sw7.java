package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sw7 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ Function1 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sw7(byte b, Continuation continuation, Function1 function1) {
        super(2, continuation);
        this.h = b;
        this.j = function1;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Function1 function1 = this.j;
        switch (b) {
            case 0:
                sw7 sw7Var = new sw7((byte) 0, continuation, function1);
                sw7Var.i = obj;
                return sw7Var;
            case 1:
                sw7 sw7Var2 = new sw7((byte) 1, continuation, function1);
                sw7Var2.i = obj;
                return sw7Var2;
            default:
                sw7 sw7Var3 = new sw7((byte) 2, continuation, function1);
                sw7Var3.i = obj;
                return sw7Var3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((sw7) create((cqp) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((sw7) create((cqp) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((sw7) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Function1 function1 = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                cqp cqpVar = (cqp) this.i;
                cqpVar.getClass();
                return function1.invoke(cqpVar.d());
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                cqp cqpVar2 = (cqp) this.i;
                cqpVar2.getClass();
                return function1.invoke(cqpVar2.d());
            default:
                Object obj2 = this.i;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function1.invoke((zs00) obj2);
                return Unit.a;
        }
    }
}
