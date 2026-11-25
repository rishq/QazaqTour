package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hly extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ lly i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hly(lly llyVar, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.i = llyVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        lly llyVar = this.i;
        switch (b) {
            case 0:
                return new hly(llyVar, continuation, (byte) 0);
            case 1:
                return new hly(llyVar, continuation, (byte) 1);
            case 2:
                return new hly(llyVar, continuation, (byte) 2);
            default:
                return new hly(llyVar, continuation, (byte) 3);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((hly) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        lly llyVar = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                llyVar.B = false;
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                llyVar.c();
                break;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                llyVar.a(llyVar.B);
                break;
            default:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                llyVar.o();
                break;
        }
        return Unit.a;
    }
}
