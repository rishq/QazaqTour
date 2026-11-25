package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jwl extends lwx implements d4e {
    public /* synthetic */ r4m h;
    public /* synthetic */ boolean i;
    public /* synthetic */ boolean j;
    public /* synthetic */ boolean k;
    public /* synthetic */ boolean l;
    public final /* synthetic */ kwl m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jwl(kwl kwlVar, Continuation continuation) {
        super(6, continuation);
        this.m = kwlVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        r4m r4mVar = this.h;
        boolean z = this.i;
        boolean z2 = this.j;
        boolean z3 = this.k;
        boolean z4 = this.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        this.m.p.m(null, Boolean.valueOf(z2));
        return new gwl(r4mVar.b, r4mVar.a, z, z2, z3, z4);
    }

    @Override // defpackage.d4e
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
        boolean zBooleanValue4 = ((Boolean) obj5).booleanValue();
        jwl jwlVar = new jwl(this.m, (Continuation) obj6);
        jwlVar.h = (r4m) obj;
        jwlVar.i = zBooleanValue;
        jwlVar.j = zBooleanValue2;
        jwlVar.k = zBooleanValue3;
        jwlVar.l = zBooleanValue4;
        return jwlVar.invokeSuspend(Unit.a);
    }
}
