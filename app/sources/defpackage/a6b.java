package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a6b extends lwx implements Function1 {
    public final /* synthetic */ byte h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a6b(byte b) {
        super(1, null);
        this.h = b;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        switch (this.h) {
            case 0:
                return new a6b(1, continuation, (byte) 0);
            case 1:
                return new a6b(1, continuation, (byte) 1);
            case 2:
                return new a6b(1, continuation, (byte) 2);
            case 3:
                return new a6b(1, continuation, (byte) 3);
            default:
                return new a6b(1, continuation, (byte) 4);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                return ((a6b) create(continuation)).invokeSuspend(Unit.a);
            case 1:
                return ((a6b) create(continuation)).invokeSuspend(Unit.a);
            case 2:
                return ((a6b) create(continuation)).invokeSuspend(Unit.a);
            case 3:
                return ((a6b) create(continuation)).invokeSuspend(Unit.a);
            default:
                ((a6b) create(continuation)).invokeSuspend(Unit.a);
                return Boolean.FALSE;
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Unit.a;
            default:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.FALSE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a6b(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }
}
