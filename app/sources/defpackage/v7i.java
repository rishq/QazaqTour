package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v7i extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ w7i j;
    public final /* synthetic */ Function2 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v7i(w7i w7iVar, Function2 function2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = w7iVar;
        this.k = function2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Function2 function2 = this.k;
        w7i w7iVar = this.j;
        switch (b) {
            case 0:
                return new v7i(w7iVar, function2, continuation, (byte) 0);
            default:
                return new v7i(w7iVar, function2, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((v7i) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        w7i w7iVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    m7i m7iVar = w7iVar.b;
                    this.i = true;
                    k7i k7iVar = k7i.RESUMED;
                    pi9 pi9Var = pi9.a;
                    if (ln1.K0(boj.a.e, new esp(m7iVar, k7iVar, this.k, null, (byte) 0), this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    m7i m7iVar2 = w7iVar.b;
                    this.i = true;
                    k7i k7iVar2 = k7i.STARTED;
                    pi9 pi9Var2 = pi9.a;
                    if (ln1.K0(boj.a.e, new esp(m7iVar2, k7iVar2, this.k, null, (byte) 0), this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
