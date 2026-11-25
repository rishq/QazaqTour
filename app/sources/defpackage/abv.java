package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class abv extends lwx implements Function1 {
    public final /* synthetic */ byte h = 1;
    public boolean i;
    public final /* synthetic */ gbv j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ pp00 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public abv(pp00 pp00Var, gbv gbvVar, Object obj, Continuation continuation) {
        super(1, continuation);
        this.l = pp00Var;
        this.j = gbvVar;
        this.k = obj;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        pp00 pp00Var = this.l;
        Object obj = this.k;
        gbv gbvVar = this.j;
        switch (b) {
            case 0:
                return new abv(pp00Var, gbvVar, obj, continuation);
            default:
                return new abv(gbvVar, obj, pp00Var, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
        }
        return ((abv) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        float f;
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                pp00 pp00Var = this.l;
                if (!z) {
                    hzg.W(obj);
                    zz0 zz0Var = new zz0((Object) this.j, this.k, (Object) pp00Var, (Continuation) null, (byte) 19);
                    this.i = true;
                    if (al6.a0(zz0Var, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                pp00Var.k();
                return Unit.a;
            default:
                gbv gbvVar = this.j;
                uhl uhlVar = gbvVar.d;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                pp00 pp00Var2 = this.l;
                if (!z2) {
                    hzg.W(obj);
                    gbvVar.r0();
                    gbvVar.o = Long.MIN_VALUE;
                    gbvVar.y0(0.0f);
                    Object value = ((nqw) gbvVar.e).getValue();
                    Object obj2 = this.k;
                    if (Intrinsics.f(obj2, value)) {
                        f = -4.0f;
                    } else {
                        f = Intrinsics.f(obj2, ((nqw) uhlVar).getValue()) ? -5.0f : -3.0f;
                    }
                    pp00Var2.r(obj2);
                    pp00Var2.p(0L);
                    ((nqw) uhlVar).setValue(obj2);
                    gbvVar.y0(0.0f);
                    gbvVar.l0(obj2);
                    pp00Var2.l(f);
                    if (f == -3.0f) {
                        this.i = true;
                        if (gbvVar.C0(this) == vo6Var2) {
                            return vo6Var2;
                        }
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                pp00Var2.k();
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public abv(gbv gbvVar, Object obj, pp00 pp00Var, Continuation continuation) {
        super(1, continuation);
        this.j = gbvVar;
        this.k = obj;
        this.l = pp00Var;
    }
}
