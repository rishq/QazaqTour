package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class njw extends lwx implements Function2 {
    public boolean h;
    public /* synthetic */ Object i;
    public final /* synthetic */ wsq j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ float l;
    public final /* synthetic */ zt9 m;
    public final /* synthetic */ w5x n;
    public final /* synthetic */ uhl o;
    public final /* synthetic */ w5x p;
    public final /* synthetic */ uhl q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public njw(wsq wsqVar, boolean z, float f, zt9 zt9Var, w5x w5xVar, uhl uhlVar, w5x w5xVar2, uhl uhlVar2, Continuation continuation) {
        super(2, continuation);
        this.j = wsqVar;
        this.k = z;
        this.l = f;
        this.m = zt9Var;
        this.n = w5xVar;
        this.o = uhlVar;
        this.p = w5xVar2;
        this.q = uhlVar2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        njw njwVar = new njw(this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, continuation);
        njwVar.i = obj;
        return njwVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((njw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        to6 to6Var = (to6) this.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            mjw mjwVar = new mjw(this.k, this.l, this.m, this.n, to6Var, this.o, this.p, this.q, null);
            this.i = null;
            this.h = true;
            if (bb20.j(this.j, mjwVar, this) == vo6Var) {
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
