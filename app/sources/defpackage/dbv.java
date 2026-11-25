package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dbv extends lwx implements Function1 {
    public boolean h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ gbv k;
    public final /* synthetic */ pp00 l;
    public final /* synthetic */ float m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dbv(Object obj, Object obj2, gbv gbvVar, pp00 pp00Var, float f, Continuation continuation) {
        super(1, continuation);
        this.i = obj;
        this.j = obj2;
        this.k = gbvVar;
        this.l = pp00Var;
        this.m = f;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new dbv(this.i, this.j, this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((dbv) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            cbv cbvVar = new cbv(this.i, this.j, this.k, this.l, this.m, null);
            this.h = true;
            if (al6.a0(cbvVar, this) == vo6Var) {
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
    }
}
