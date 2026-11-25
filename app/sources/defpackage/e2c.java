package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e2c extends lwx implements Function2 {
    public final /* synthetic */ byte h = 0;
    public boolean i;
    public final /* synthetic */ q3c j;
    public final /* synthetic */ vrb k;
    public final /* synthetic */ yo0 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2c(q3c q3cVar, vrb vrbVar, yo0 yo0Var, Continuation continuation) {
        super(2, continuation);
        this.j = q3cVar;
        this.k = vrbVar;
        this.l = yo0Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        yo0 yo0Var = this.l;
        vrb vrbVar = this.k;
        q3c q3cVar = this.j;
        switch (b) {
            case 0:
                return new e2c(q3cVar, continuation, vrbVar, yo0Var);
            default:
                return new e2c(q3cVar, vrbVar, yo0Var, continuation);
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
        return ((e2c) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        r3c r3cVarU4;
        hap hapVar;
        Object value2;
        r3c r3cVarU5;
        gap gapVar;
        Object value3;
        r3c r3cVarU6;
        eap eapVar;
        byte b = this.h;
        yo0 yo0Var = this.l;
        q3c q3cVar = this.j;
        vrb vrbVar = this.k;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    uzb uzbVar = new uzb(vrbVar, yo0Var);
                    y.a("ExploreViewModel", "Sending " + uzbVar);
                    sm3 sm3Var = q3cVar.N1;
                    this.i = true;
                    if (sm3Var.send(uzbVar, this) == vo6Var) {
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
            default:
                long j = vrbVar.a;
                ug5 ug5Var = q3cVar.l;
                b6x b6xVar = q3cVar.d;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    dgn dgnVar = q3cVar.C;
                    this.i = true;
                    obj = dgnVar.v(j, this);
                    if (obj == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                dcp dcpVar = (dcp) obj;
                if (Intrinsics.f(dcpVar, zbp.a)) {
                    b6xVar.getClass();
                    e6x e6xVar = b6xVar.c;
                    do {
                        value3 = e6xVar.getValue();
                        ((r3c) b6xVar.U4()).getClass();
                        r3cVarU6 = q3cVar.U4();
                        eapVar = new eap(j);
                        ug5Var.getClass();
                    } while (!e6xVar.k(value3, ug5.v(r3cVarU6, eapVar)));
                } else if (Intrinsics.f(dcpVar, acp.a)) {
                    ln1.f0(a930.G(q3cVar), null, null, new e2c(q3cVar, (Continuation) null, vrbVar, yo0Var), 3);
                } else if (dcpVar instanceof bcp) {
                    double d = ((bcp) dcpVar).a.a;
                    b6xVar.getClass();
                    e6x e6xVar2 = b6xVar.c;
                    do {
                        value2 = e6xVar2.getValue();
                        ((r3c) b6xVar.U4()).getClass();
                        r3cVarU5 = q3cVar.U4();
                        gapVar = new gap(j, d);
                        ug5Var.getClass();
                    } while (!e6xVar2.k(value2, ug5.v(r3cVarU5, gapVar)));
                } else {
                    if (!(dcpVar instanceof ccp)) {
                        k530.a();
                        return null;
                    }
                    b6xVar.getClass();
                    e6x e6xVar3 = b6xVar.c;
                    do {
                        value = e6xVar3.getValue();
                        ((r3c) b6xVar.U4()).getClass();
                        r3cVarU4 = q3cVar.U4();
                        hapVar = new hap(j);
                        ug5Var.getClass();
                    } while (!e6xVar3.k(value, ug5.v(r3cVarU4, hapVar)));
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2c(q3c q3cVar, Continuation continuation, vrb vrbVar, yo0 yo0Var) {
        super(2, continuation);
        this.j = q3cVar;
        this.k = vrbVar;
        this.l = yo0Var;
    }
}
