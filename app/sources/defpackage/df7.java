package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class df7 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ w5x i;
    public final /* synthetic */ uhl j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ df7(w5x w5xVar, uhl uhlVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = w5xVar;
        this.j = uhlVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        uhl uhlVar = this.j;
        w5x w5xVar = this.i;
        switch (b) {
            case 0:
                return new df7(w5xVar, uhlVar, continuation, (byte) 0);
            case 1:
                return new df7(w5xVar, uhlVar, continuation, (byte) 1);
            default:
                return new df7(w5xVar, uhlVar, continuation, (byte) 2);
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
        return ((df7) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        w5x w5xVar = this.i;
        uhl uhlVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                kf7 kf7Var = (kf7) w5xVar.getValue();
                kf7Var.getClass();
                uhlVar.setValue(Boolean.valueOf(!(kf7Var instanceof ff7)));
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Boolean bool = (Boolean) w5xVar.getValue();
                bool.booleanValue();
                uhlVar.setValue(bool);
                break;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                i9b i9bVar = (i9b) w5xVar.getValue();
                i9bVar.getClass();
                uhlVar.setValue(Boolean.valueOf(!(i9bVar instanceof h9b)));
                break;
        }
        return Unit.a;
    }
}
