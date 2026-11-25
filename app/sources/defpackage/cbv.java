package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cbv extends lwx implements Function2 {
    public boolean h;
    public /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ gbv l;
    public final /* synthetic */ pp00 m;
    public final /* synthetic */ float n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cbv(Object obj, Object obj2, gbv gbvVar, pp00 pp00Var, float f, Continuation continuation) {
        super(2, continuation);
        this.j = obj;
        this.k = obj2;
        this.l = gbvVar;
        this.m = pp00Var;
        this.n = f;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        cbv cbvVar = new cbv(this.j, this.k, this.l, this.m, this.n, continuation);
        cbvVar.i = obj;
        return cbvVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((cbv) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        Continuation continuation = null;
        gbv gbvVar = this.l;
        if (!z) {
            hzg.W(obj);
            to6 to6Var = (to6) this.i;
            Object obj2 = this.j;
            Object obj3 = this.k;
            if (Intrinsics.f(obj2, obj3)) {
                gbvVar.q = null;
                if (Intrinsics.f(((nqw) gbvVar.e).getValue(), obj2)) {
                    return Unit.a;
                }
            } else {
                gbvVar.t0();
            }
            boolean zF = Intrinsics.f(obj2, obj3);
            float f = this.n;
            if (!zF) {
                pp00 pp00Var = this.m;
                pp00Var.r(obj2);
                pp00Var.p(0L);
                ((nqw) gbvVar.d).setValue(obj2);
                pp00Var.l(f);
            }
            gbvVar.y0(f);
            if (gbvVar.p.k()) {
                ln1.f0(to6Var, null, null, new egt(gbvVar, continuation, HttpConstants.CR), 3);
            } else {
                gbvVar.o = Long.MIN_VALUE;
            }
            this.h = true;
            if (gbvVar.C0(this) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        gbvVar.x0();
        return Unit.a;
    }
}
