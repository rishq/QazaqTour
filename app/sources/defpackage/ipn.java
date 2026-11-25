package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ipn extends lwx implements c4e {
    public boolean h;
    public /* synthetic */ boolean i;
    public /* synthetic */ boolean j;
    public /* synthetic */ boolean k;
    public /* synthetic */ cpn l;
    public final /* synthetic */ wpn m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ipn(wpn wpnVar, Continuation continuation) {
        super(5, continuation);
        this.m = wpnVar;
    }

    @Override // defpackage.c4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
        ipn ipnVar = new ipn(this.m, (Continuation) obj5);
        ipnVar.i = zBooleanValue;
        ipnVar.j = zBooleanValue2;
        ipnVar.k = zBooleanValue3;
        ipnVar.l = (cpn) obj4;
        return ipnVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        boolean z = this.i;
        boolean z2 = this.j;
        boolean z3 = this.k;
        cpn cpnVar = this.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z4 = this.h;
        if (z4) {
            if (z4) {
                hzg.W(obj);
                return obj;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        this.l = null;
        this.i = z;
        this.j = z2;
        this.k = z3;
        this.h = true;
        Object objB6 = this.m.B6(z, z2, z3, cpnVar, this);
        return objB6 == vo6Var ? vo6Var : objB6;
    }
}
