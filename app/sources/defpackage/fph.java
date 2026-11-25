package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fph extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ uhl i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fph(uhl uhlVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = uhlVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        uhl uhlVar = this.i;
        switch (b) {
            case 0:
                return new fph(uhlVar, continuation, (byte) 0);
            case 1:
                return new fph(uhlVar, continuation, (byte) 1);
            case 2:
                return new fph(uhlVar, continuation, (byte) 2);
            default:
                return new fph(uhlVar, continuation, (byte) 3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((fph) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((fph) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((fph) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((fph) create(Float.valueOf(((Number) obj).floatValue()), (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        uhl uhlVar = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                uhlVar.setValue(Boolean.TRUE);
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                float f = uks.a;
                uhlVar.setValue(Boolean.TRUE);
                break;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                uhlVar.setValue(x6q.a);
                break;
            default:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                uhlVar.setValue(Boolean.TRUE);
                break;
        }
        return Unit.a;
    }
}
