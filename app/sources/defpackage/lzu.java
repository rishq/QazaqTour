package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lzu extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ nzu j;
    public /* synthetic */ long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lzu(nzu nzuVar, long j, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = nzuVar;
        this.k = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new lzu(this.j, this.k, continuation, (byte) 0);
            case 1:
                return new lzu(this.j, this.k, continuation, (byte) 1);
            case 2:
                return new lzu(this.j, this.k, continuation, (byte) 2);
            default:
                lzu lzuVar = new lzu(this.j, continuation);
                lzuVar.k = ((z1o) obj).a;
                return lzuVar;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((lzu) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((lzu) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((lzu) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                long j = ((z1o) obj).a;
                lzu lzuVar = new lzu(this.j, (Continuation) obj2);
                lzuVar.k = j;
                return lzuVar.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        nzu nzuVar = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    uzu uzuVar = nzuVar.O;
                    fil filVar = fil.UserInput;
                    kui kuiVar = new kui(this.k, continuation, (byte) 2);
                    this.i = true;
                    if (uzuVar.f(filVar, kuiVar, this) == vo6Var) {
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
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    uzu uzuVar2 = nzuVar.O;
                    long j = this.k;
                    this.i = true;
                    if (uzuVar2.b(j, false, this) == vo6Var2) {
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
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    uzu uzuVar3 = nzuVar.O;
                    long j2 = this.k;
                    this.i = true;
                    if (uzuVar3.b(j2, true, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (z4) {
                    if (z4) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                long j3 = this.k;
                uzu uzuVar4 = nzuVar.O;
                this.i = true;
                Object objB = hzu.b(uzuVar4, j3, this);
                return objB == vo6Var4 ? vo6Var4 : objB;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lzu(nzu nzuVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 3;
        this.j = nzuVar;
    }
}
