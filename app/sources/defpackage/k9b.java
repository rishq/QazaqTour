package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k9b extends lwx implements Function1 {
    public boolean h;
    public final /* synthetic */ opv i;
    public final /* synthetic */ double j;
    public final /* synthetic */ double k;
    public final /* synthetic */ lb10 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9b(opv opvVar, double d, double d2, lb10 lb10Var, Continuation continuation) {
        super(1, continuation);
        this.i = opvVar;
        this.j = d;
        this.k = d2;
        this.l = lb10Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new k9b(this.i, this.j, this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((k9b) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (z) {
            if (z) {
                hzg.W(obj);
                return obj;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        ada adaVar = (ada) this.i.b;
        int iA = gmk.a(this.l.f());
        this.h = true;
        Object objA = adaVar.a(this.j, this.k, iA, this);
        return objA == vo6Var ? vo6Var : objA;
    }
}
