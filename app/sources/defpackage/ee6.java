package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ee6 extends lwx implements Function2 {
    public final /* synthetic */ byte h = 1;
    public boolean i;
    public final /* synthetic */ long j;
    public final /* synthetic */ long k;
    public final /* synthetic */ boolean l;
    public /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee6(r7s r7sVar, long j, sgm sgmVar, long j2, boolean z, Continuation continuation) {
        super(2, continuation);
        this.m = r7sVar;
        this.j = j;
        this.n = sgmVar;
        this.k = j2;
        this.l = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.n;
        switch (b) {
            case 0:
                ee6 ee6Var = new ee6((re6) obj2, this.j, this.k, this.l, continuation);
                ee6Var.m = obj;
                return ee6Var;
            default:
                long j = this.k;
                boolean z = this.l;
                return new ee6((r7s) this.m, this.j, (sgm) obj2, j, z, continuation);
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
        return ((ee6) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object fctVar;
        byte b = this.h;
        Object obj2 = this.n;
        switch (b) {
            case 0:
                re6 re6Var = (re6) obj2;
                ofy ofyVar = re6Var.K;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                try {
                    if (!z) {
                        hzg.W(obj);
                        long j = this.j;
                        long j2 = this.k;
                        boolean z2 = this.l;
                        ect ectVar = gct.c;
                        s2i s2iVar = (s2i) re6Var.G1.getValue();
                        this.m = null;
                        this.i = true;
                        if (s2iVar.a(j, j2, z2, this) == vo6Var) {
                            return vo6Var;
                        }
                    } else {
                        if (!z) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    fctVar = Unit.a;
                    ect ectVar2 = gct.c;
                    break;
                } catch (Throwable th) {
                    ect ectVar3 = gct.c;
                    fctVar = new fct(th);
                }
                Throwable thB = gct.b(fctVar);
                if (thB == null) {
                } else {
                    tfj.k(ofyVar.a(), "ContentListFragmentViewModel", "Problem leaving list", thB, null, null, 24);
                    tfj tfjVarA = ofyVar.a();
                    StringBuilder sbW = rr4.w("listRemoteId: ", l220.d(this.j), ", listLocalId: ", j220.c(this.k), ", ownershipTransferred: ");
                    sbW.append(this.l);
                    tfj.h(tfjVarA, "ContentListFragmentViewModel", sbW.toString(), null, null, null, 28);
                }
                hpr hprVar = re6Var.W;
                re6Var.j.getClass();
                hprVar.g(new v4o((byte) 2));
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    this.i = true;
                    Object objP = ((r7s) this.m).p(this.j, (sgm) obj2, this.k, this.l, this);
                    return objP == vo6Var2 ? vo6Var2 : objP;
                }
                if (z3) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee6(re6 re6Var, long j, long j2, boolean z, Continuation continuation) {
        super(2, continuation);
        this.n = re6Var;
        this.j = j;
        this.k = j2;
        this.l = z;
    }
}
