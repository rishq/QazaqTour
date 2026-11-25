package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ihv extends lwx implements y3e {
    public boolean h;
    public /* synthetic */ add i;
    public /* synthetic */ Throwable j;
    public final /* synthetic */ jhv k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ihv(jhv jhvVar, Continuation continuation) {
        super(3, continuation);
        this.k = jhvVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ihv ihvVar = new ihv(this.k, (Continuation) obj3);
        ihvVar.i = (add) obj;
        ihvVar.j = (Throwable) obj2;
        return ihvVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        add addVar = this.i;
        Throwable th = this.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            jhv jhvVar = this.k;
            tfj.k(((ofy) jhvVar.c.n).a(), "SelfManagedEmbeddedUpsellViewModel", "Failed to resolve embedded upsell for " + jhvVar.i, th, null, null, 24);
            this.i = null;
            this.j = null;
            this.h = true;
            if (addVar.emit(null, this) == vo6Var) {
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
    }
}
