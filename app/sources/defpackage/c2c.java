package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c2c extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ q3c i;
    public final /* synthetic */ long j;
    public final /* synthetic */ String k;
    public final /* synthetic */ lqq l;
    public final /* synthetic */ double m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2c(q3c q3cVar, Continuation continuation, long j, String str, lqq lqqVar, double d) {
        super(2, continuation);
        this.i = q3cVar;
        this.j = j;
        this.k = str;
        this.l = lqqVar;
        this.m = d;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new c2c(this.i, continuation, this.j, this.k, this.l, this.m);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((c2c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            wzb wzbVar = new wzb(this.m, this.j, this.l, this.k);
            y.a("ExploreViewModel", "Sending " + wzbVar);
            sm3 sm3Var = this.i.N1;
            this.h = true;
            if (sm3Var.send(wzbVar, this) == vo6Var) {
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
