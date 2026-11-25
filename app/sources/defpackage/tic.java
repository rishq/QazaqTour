package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tic extends lwx implements Function2 {
    public /* synthetic */ double h;
    public final /* synthetic */ wic i;
    public final /* synthetic */ int j;
    public final /* synthetic */ pz0 k;
    public final /* synthetic */ pc0 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tic(wic wicVar, int i, pz0 pz0Var, pc0 pc0Var, Continuation continuation) {
        super(2, continuation);
        this.i = wicVar;
        this.j = i;
        this.k = pz0Var;
        this.l = pc0Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        tic ticVar = new tic(this.i, this.j, this.k, this.l, continuation);
        ticVar.h = ((ixa) obj).a;
        return ticVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        double d = ((ixa) obj).a;
        pz0 pz0Var = this.k;
        pc0 pc0Var = this.l;
        tic ticVar = new tic(this.i, this.j, pz0Var, pc0Var, (Continuation) obj2);
        ticVar.h = d;
        return ticVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        double d = this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        hz0 hz0Var = this.i.a;
        long j = this.j;
        pz0 pz0Var = this.k;
        hz0Var.b(new r75(this.l.d, j, pz0Var.c, pz0Var.j, new Long(pz0Var.m), new Double(d)));
        return Unit.a;
    }
}
