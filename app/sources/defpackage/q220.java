package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q220 extends lwx implements Function2 {
    public boolean h;
    public /* synthetic */ Object i;
    public final /* synthetic */ p320 j;
    public final /* synthetic */ long k;
    public final /* synthetic */ x120 l;
    public final /* synthetic */ long m;
    public final /* synthetic */ long n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q220(p320 p320Var, long j, x120 x120Var, long j2, long j3, Continuation continuation) {
        super(2, continuation);
        this.j = p320Var;
        this.k = j;
        this.l = x120Var;
        this.m = j2;
        this.n = j3;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        q220 q220Var = new q220(this.j, this.k, this.l, this.m, this.n, continuation);
        q220Var.i = obj;
        return q220Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((q220) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object fctVar;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        p320 p320Var = this.j;
        try {
            if (!z) {
                hzg.W(obj);
                long j = this.k;
                x120 x120Var = this.l;
                long j2 = this.m;
                long j3 = this.n;
                ect ectVar = gct.c;
                jpi jpiVar = p320Var.a;
                r020.b bVarA = i120.a(x120Var);
                Long l = new Long(j3);
                bVarA.getClass();
                de5 de5Var = new de5(new zoi(jpiVar, j, j2, bVarA, l), (byte) 1);
                this.i = null;
                this.h = true;
                if (p45.m(de5Var, this) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (!z) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            fctVar = Unit.a;
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        if (!(fctVar instanceof fct)) {
            p320Var.k.c(p2y.ListItemAdded);
        }
        return new gct(fctVar);
    }
}
