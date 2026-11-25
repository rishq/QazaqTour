package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class z4m extends lwx implements c4e {
    public /* synthetic */ boolean h;
    public /* synthetic */ boolean i;
    public /* synthetic */ pp2 j;
    public /* synthetic */ boolean k;
    public final /* synthetic */ a5m l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4m(a5m a5mVar, Continuation continuation) {
        super(5, continuation);
        this.l = a5mVar;
    }

    @Override // defpackage.c4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
        z4m z4mVar = new z4m(this.l, (Continuation) obj5);
        z4mVar.h = zBooleanValue;
        z4mVar.i = zBooleanValue2;
        z4mVar.j = (pp2) obj3;
        z4mVar.k = zBooleanValue3;
        return z4mVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        boolean z = this.h;
        boolean z2 = this.i;
        pp2 pp2Var = this.j;
        boolean z3 = this.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        a5m a5mVar = this.l;
        Object obj2 = null;
        a5mVar.j.m(null, Boolean.valueOf(z));
        a5mVar.i.m(null, Boolean.valueOf(z && z2));
        if (pp2Var instanceof lp2) {
            obj2 = c5m.a;
        } else if ((pp2Var instanceof np2) || z3) {
            obj2 = e5m.a;
        }
        e6x e6xVar = a5mVar.g;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, obj2));
        return Unit.a;
    }
}
