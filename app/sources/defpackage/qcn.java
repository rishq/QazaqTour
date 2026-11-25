package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qcn extends lwx implements Function2 {
    public /* synthetic */ double h;
    public final /* synthetic */ rcn i;
    public final /* synthetic */ t7n j;
    public final /* synthetic */ t7n k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qcn(rcn rcnVar, t7n t7nVar, t7n t7nVar2, boolean z, boolean z2, boolean z3, int i, Continuation continuation) {
        super(2, continuation);
        this.i = rcnVar;
        this.j = t7nVar;
        this.k = t7nVar2;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = i;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        qcn qcnVar = new qcn(this.i, this.j, this.k, this.l, this.m, this.n, this.o, continuation);
        qcnVar.h = ((ixa) obj).a;
        return qcnVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        double d = ((ixa) obj).a;
        boolean z = this.n;
        int i = this.o;
        qcn qcnVar = new qcn(this.i, this.j, this.k, this.l, this.m, z, i, (Continuation) obj2);
        qcnVar.h = d;
        return qcnVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        double d = this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        this.i.a.b(new w85(this.j != null, this.k != null, this.l, this.m, this.n, this.o, gmk.c(d)));
        return Unit.a;
    }
}
