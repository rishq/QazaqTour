package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yw5 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ s0f j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yw5(Continuation continuation, s0f s0fVar, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = s0fVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        s0f s0fVar = this.j;
        switch (b) {
            case 0:
                yw5 yw5Var = new yw5(continuation, s0fVar, (byte) 0);
                yw5Var.i = obj;
                return yw5Var;
            case 1:
                yw5 yw5Var2 = new yw5(continuation, s0fVar, (byte) 1);
                yw5Var2.i = obj;
                return yw5Var2;
            default:
                yw5 yw5Var3 = new yw5(continuation, s0fVar, (byte) 2);
                yw5Var3.i = obj;
                return yw5Var3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((yw5) create(obj, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        s0f s0fVar = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((v7b) s0fVar.c).f(new j1((hrj) obj2, (byte) 2));
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((v7b) s0fVar.c).f(new j1((i43) obj2, (byte) 3));
                break;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                h0k h0kVar = (h0k) obj2;
                if (h0kVar instanceof h0k) {
                    ((v7b) s0fVar.c).f(new j1(h0kVar, (byte) 4));
                }
                break;
        }
        return Unit.a;
    }
}
