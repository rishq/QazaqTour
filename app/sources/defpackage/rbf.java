package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rbf extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Function1 i;
    public final /* synthetic */ w5x j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rbf(Function1 function1, w5x w5xVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = function1;
        this.j = w5xVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        w5x w5xVar = this.j;
        Function1 function1 = this.i;
        switch (b) {
            case 0:
                return new rbf(function1, w5xVar, continuation, (byte) 0);
            case 1:
                return new rbf(function1, w5xVar, continuation, (byte) 1);
            default:
                return new rbf(function1, w5xVar, continuation, (byte) 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((rbf) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        w5x w5xVar = this.j;
        Function1 function1 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function1.invoke((List) w5xVar.getValue());
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Boolean bool = (Boolean) w5xVar.getValue();
                bool.booleanValue();
                function1.invoke(bool);
                break;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function1.invoke(((Boolean) w5xVar.getValue()).booleanValue() ? tqz.a : rqz.a);
                break;
        }
        return Unit.a;
    }
}
