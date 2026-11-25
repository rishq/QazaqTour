package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ccn extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ dcn j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ccn(dcn dcnVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = dcnVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        dcn dcnVar = this.j;
        switch (b) {
            case 0:
                return new ccn(dcnVar, continuation, (byte) 0);
            default:
                ccn ccnVar = new ccn(dcnVar, continuation, (byte) 1);
                ccnVar.i = ((Boolean) obj).booleanValue();
                return ccnVar;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((ccn) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((ccn) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        ecn ecnVarU4;
        boolean zBooleanValue;
        Object value2;
        ecn ecnVarU5;
        Object value3;
        ecn ecnVarU6;
        byte b = this.h;
        Continuation continuation = null;
        dcn dcnVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    hgc hgcVar = dcnVar.i;
                    ggc ggcVar = ggc.Permits;
                    this.i = true;
                    obj = hgcVar.b(ggcVar, this);
                    if (obj == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                b6x b6xVar = dcnVar.d;
                b6xVar.getClass();
                e6x e6xVar = b6xVar.c;
                do {
                    value = e6xVar.getValue();
                    fcn fcnVar = dcnVar.e;
                    ecnVarU4 = dcnVar.U4();
                    vzp vzpVar = dcnVar.j;
                    zBooleanValue = ((Boolean) vzpVar.a.getValue(vzpVar, vzp.b[0])).booleanValue();
                    fcnVar.getClass();
                    ecnVarU4.getClass();
                } while (!e6xVar.k(value, ecn.c(ecnVarU4, null, false, false, zBooleanValue2, zBooleanValue, null, 39)));
                return Unit.a;
            default:
                boolean z2 = this.i;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                fcn fcnVar2 = dcnVar.e;
                b6x b6xVar2 = dcnVar.d;
                if (z2) {
                    b6xVar2.getClass();
                    e6x e6xVar2 = b6xVar2.c;
                    do {
                        value3 = e6xVar2.getValue();
                        ecnVarU6 = dcnVar.U4();
                        fcnVar2.getClass();
                        ecnVarU6.getClass();
                    } while (!e6xVar2.k(value3, ecn.c(ecnVarU6, null, false, false, false, false, fbn.a, 31)));
                    kf10 kf10Var = dcnVar.g;
                    mr4 mr4VarG = a930.G(dcnVar);
                    kf10Var.getClass();
                    uq50.O(new ced(oo3.U(new nrv(new nrv(p45.G(kf10Var.h, kf10Var.d), kf10Var, (byte) 22), kf10Var, (byte) 23), mr4VarG, new t4x(5000L, Long.MAX_VALUE), z9n.a), new rhm((Object) dcnVar, continuation, (byte) 8), (byte) 2), a930.G(dcnVar));
                } else {
                    b6xVar2.getClass();
                    e6x e6xVar3 = b6xVar2.c;
                    do {
                        value2 = e6xVar3.getValue();
                        ecnVarU5 = dcnVar.U4();
                        fcnVar2.getClass();
                        ecnVarU5.getClass();
                    } while (!e6xVar3.k(value2, ecn.c(ecnVarU5, new kyi(w9n.c), false, false, false, false, gbn.a, 30)));
                }
                return Unit.a;
        }
    }
}
