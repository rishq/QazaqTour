package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zo extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ n640 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zo(n640 n640Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = n640Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new zo(this.j, continuation, (byte) 0);
            default:
                return new zo(this.j, continuation, (byte) 1);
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
        return ((zo) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objB;
        Object objB2;
        byte b = this.h;
        n640 n640Var = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    yza yzaVar = (yza) n640Var.e;
                    yo yoVar = new yo(n640Var, null, (byte) 0);
                    this.i = true;
                    objB = yzaVar.b(yoVar, this);
                    if (objB == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objB = ((gct) obj).b;
                }
                Throwable thB = gct.b(objB);
                if (thB != null) {
                    tfj.k(((ofy) n640Var.f).a(), "AdaChatbotDataSource", "Unable to load Ada metadata.", thB, null, null, 24);
                }
                return new gct(objB);
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    yza yzaVar2 = (yza) n640Var.e;
                    yo yoVar2 = new yo(n640Var, null, (byte) 1);
                    this.i = true;
                    objB2 = yzaVar2.b(yoVar2, this);
                    if (objB2 == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objB2 = ((gct) obj).b;
                }
                Throwable thB2 = gct.b(objB2);
                if (thB2 != null) {
                    tfj.k(((ofy) n640Var.f).a(), "AdaChatbotDataSource", "Unable to load Ada token.", thB2, null, null, 24);
                }
                return new gct(objB2);
        }
    }
}
