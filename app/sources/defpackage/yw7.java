package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yw7 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ Function1 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yw7(Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 2;
        this.k = function1;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                yw7 yw7Var = new yw7((byte) 0, continuation, this.k);
                yw7Var.j = obj;
                return yw7Var;
            case 1:
                yw7 yw7Var2 = new yw7((byte) 1, continuation, this.k);
                yw7Var2.j = obj;
                return yw7Var2;
            default:
                yw7 yw7Var3 = new yw7(this.k, continuation);
                yw7Var3.j = obj;
                return yw7Var3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((yw7) create((cqp) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((yw7) create((cqp) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((yw7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Function1 function1 = this.k;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (z) {
                    if (z) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                this.i = true;
                Object objInvoke = function1.invoke(this);
                return objInvoke == vo6Var ? vo6Var : objInvoke;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (z2) {
                    if (z2) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                this.i = true;
                Object objInvoke2 = function1.invoke(this);
                return objInvoke2 == vo6Var2 ? vo6Var2 : objInvoke2;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    if (((to6) this.j).getCoroutineContext().get(sn00.c) != null) {
                        this.i = true;
                        Object objInvoke3 = function1.invoke(this);
                        return objInvoke3 == vo6Var3 ? vo6Var3 : objInvoke3;
                    }
                    k530.f("Expected a TransactionElement in the CoroutineContext but none was found.");
                } else {
                    if (z3) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yw7(byte b, Continuation continuation, Function1 function1) {
        super(2, continuation);
        this.h = b;
        this.k = function1;
    }
}
