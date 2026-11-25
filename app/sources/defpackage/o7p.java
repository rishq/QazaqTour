package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o7p extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ p7p j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o7p(p7p p7pVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = p7pVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        p7p p7pVar = this.j;
        switch (b) {
            case 0:
                return new o7p(p7pVar, continuation, (byte) 0);
            default:
                return new o7p(p7pVar, continuation, (byte) 1);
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
        return ((o7p) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        p7p p7pVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    dgn dgnVar = p7pVar.f;
                    long j = p7pVar.b;
                    this.i = true;
                    obj = dgnVar.v(j, this);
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
                dcp dcpVar = (dcp) obj;
                if (dcpVar != null) {
                    if ((dcpVar instanceof acp) || (dcpVar instanceof zbp) || (dcpVar instanceof ccp)) {
                        tfj.h(p7pVar.h.a(), "ParkDetailsClickListener", "Park download requested result shouldn't be possible.", null, null, null, 28);
                    } else if (dcpVar instanceof bcp) {
                        p7pVar.d.I4(new agm(p7pVar, dcpVar, (byte) 16));
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    ybp ybpVar = p7pVar.i;
                    long j2 = p7pVar.b;
                    this.i = true;
                    if (ybpVar.b(j2, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                p7pVar.e.K2(new vpo((byte) 16));
                return Unit.a;
        }
    }
}
