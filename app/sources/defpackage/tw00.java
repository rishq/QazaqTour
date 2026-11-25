package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tw00 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ uw00 j;
    public final /* synthetic */ pz00 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tw00(uw00 uw00Var, pz00 pz00Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = uw00Var;
        this.k = pz00Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new tw00(this.j, this.k, continuation, (byte) 0);
            default:
                return new tw00(this.j, this.k, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((tw00) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objK0;
        oiu niuVar;
        byte b = this.h;
        pz00 pz00Var = this.k;
        uw00 uw00Var = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    unm unmVar = uw00Var.h;
                    this.i = true;
                    objK0 = unmVar.K0(pz00Var, this);
                    if (objK0 == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objK0 = ((gct) obj).b;
                }
                Throwable thB = gct.b(objK0);
                if (thB == null) {
                    j020 j020Var = (j020) objK0;
                    niuVar = new niu(j020Var.e(), j020Var.b());
                } else {
                    tfj.k(uw00Var.p.a(), "TripAssistantViewModel", "Failed to save the itinerary to a new list", thB, null, null, 24);
                    niuVar = miu.a;
                }
                e6x e6xVar = uw00Var.r;
                Object value = e6xVar.getValue();
                sv00 sv00Var = value instanceof sv00 ? (sv00) value : null;
                if (sv00Var != null) {
                    sv00 sv00VarA = sv00.a(sv00Var, niuVar, niuVar instanceof niu, null, 9);
                    e6xVar.getClass();
                    e6xVar.m(null, sv00VarA);
                }
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    sm3 sm3Var = uw00Var.t;
                    mw00 mw00Var = new mw00(pz00Var.a, pz00Var.b);
                    this.i = true;
                    if (sm3Var.send(mw00Var, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
