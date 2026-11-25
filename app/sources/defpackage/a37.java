package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a37 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ ov9 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a37(ov9 ov9Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = ov9Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ov9 ov9Var = this.j;
        switch (b) {
            case 0:
                return new a37(ov9Var, continuation, (byte) 0);
            case 1:
                return new a37(ov9Var, continuation, (byte) 1);
            default:
                return new a37(ov9Var, continuation, (byte) 2);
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
        return ((a37) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        ov9 ov9Var = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    ppv ppvVar = (ppv) ov9Var.f;
                    this.i = true;
                    obj = ppvVar.a(this);
                    if (obj == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                tfj.i(((ofy) ov9Var.h).a(), "SubscriptionManagementRepositoryImpl", rr4.j(((lbt) obj).b, "Cancel recurly subscription response: "), null, 12);
                return obj;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    ppv ppvVar2 = (ppv) ov9Var.f;
                    this.i = true;
                    obj = ppvVar2.b(this);
                    if (obj == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                tfj.i(((ofy) ov9Var.h).a(), "SubscriptionManagementRepositoryImpl", rr4.j(((lbt) obj).b, "Subscription response: "), null, 12);
                return obj;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    ppv ppvVar3 = (ppv) ov9Var.f;
                    this.i = true;
                    obj = ppvVar3.c(this);
                    if (obj == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                tfj.i(((ofy) ov9Var.h).a(), "SubscriptionManagementRepositoryImpl", rr4.j(((lbt) obj).b, "Recurly resubscribe response: "), null, 12);
                return obj;
        }
    }
}
