package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b0j extends lwx implements Function2 {
    public final /* synthetic */ c0j h;
    public final /* synthetic */ long i;
    public final /* synthetic */ long j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0j(c0j c0jVar, long j, long j2, Continuation continuation) {
        super(2, continuation);
        this.h = c0jVar;
        this.i = j;
        this.j = j2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0j(this.h, this.i, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((b0j) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        c0j c0jVar = this.h;
        ly10 ly10Var = c0jVar.a;
        long j = this.i;
        long j2 = this.j;
        fy10 fy10VarC = ly10Var.c(j, j2);
        if (fy10VarC == null) {
            lr6.h("Could not get user list from local db with remote ID ".concat(l220.d(j2)));
            return null;
        }
        return c0jVar.c.a0(fy10VarC, ((a120) c0jVar.b).c(fy10VarC.getLocalId()), (12 & 4) == 0, false);
    }
}
