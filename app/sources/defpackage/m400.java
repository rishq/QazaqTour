package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m400 extends lwx implements Function1 {
    public final /* synthetic */ byte h = 0;
    public final /* synthetic */ n500 i;
    public final /* synthetic */ long j;
    public boolean k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m400(n500 n500Var, long j, boolean z, Continuation continuation) {
        super(1, continuation);
        this.i = n500Var;
        this.j = j;
        this.k = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        switch (this.h) {
            case 0:
                return new m400(this.i, this.j, continuation);
            default:
                return new m400(this.i, this.j, this.k, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
        }
        return ((m400) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        long j = this.j;
        n500 n500Var = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.k;
                if (z) {
                    if (z) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                ze00 ze00Var = n500Var.n;
                this.k = true;
                Object objE = ze00Var.e(j, this);
                return objE == vo6Var ? vo6Var : objE;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                n500Var.B6(j, this.k);
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m400(n500 n500Var, long j, Continuation continuation) {
        super(1, continuation);
        this.i = n500Var;
        this.j = j;
    }
}
