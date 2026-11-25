package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gdn extends lwx implements Function2 {
    public long h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ v8n k;
    public final /* synthetic */ hdn l;
    public final /* synthetic */ hr10 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gdn(v8n v8nVar, hdn hdnVar, hr10 hr10Var, Continuation continuation) {
        super(2, continuation);
        this.k = v8nVar;
        this.l = hdnVar;
        this.m = hr10Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        gdn gdnVar = new gdn(this.k, this.l, this.m, continuation);
        gdnVar.j = obj;
        return gdnVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((gdn) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        long j;
        Object fctVar;
        hdn hdnVar = this.l;
        fdn fdnVar = hdnVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        hr10 hr10Var = this.m;
        if (!z) {
            hzg.W(obj);
            long j2 = this.k.b.b.a;
            try {
                ect ectVar = gct.c;
                fdnVar.a(new f36.b(j2));
                y.a("NotificationsViewModel", "Updating connection to user " + j2 + ", " + hr10Var);
                cdo cdoVar = hdnVar.h;
                this.j = null;
                this.h = j2;
                this.i = true;
                obj = cdoVar.i(j2, hr10Var, this);
                if (obj == vo6Var) {
                    return vo6Var;
                }
                j = j2;
            } catch (Throwable th) {
                th = th;
                j = j2;
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = this.h;
            try {
                hzg.W(obj);
            } catch (Throwable th2) {
                th = th2;
                ect ectVar3 = gct.c;
                fctVar = new fct(th);
            }
        }
        fctVar = (g36) obj;
        ect ectVar4 = gct.c;
        Throwable thB = gct.b(fctVar);
        if (thB == null) {
            g36 g36Var = (g36) fctVar;
            y.a("NotificationsViewModel", "Updated connection to user " + j + ", " + g36Var.b);
            fdnVar.a(new f36.c(g36Var.b));
        } else {
            y.i("NotificationsViewModel", "Problem updating connection: " + hr10Var, thB);
        }
        return Unit.a;
    }
}
