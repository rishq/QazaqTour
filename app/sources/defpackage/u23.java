package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u23 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ v23 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u23(v23 v23Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = v23Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        v23 v23Var = this.j;
        switch (b) {
            case 0:
                return new u23(v23Var, continuation, (byte) 0);
            case 1:
                return new u23(v23Var, continuation, (byte) 1);
            default:
                return new u23(v23Var, continuation, (byte) 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((u23) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        v23 v23Var = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    fbr fbrVar = v23Var.z;
                    if (fbrVar == null) {
                        Intrinsics.l("processOnResumeUpsell");
                        throw null;
                    }
                    k6o k6oVarP = v23Var.P();
                    this.i = true;
                    if (((hbr) fbrVar).a(v23Var, k6oVarP, this) == vo6Var) {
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
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (z2) {
                    if (z2) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                p9b p9bVar = v23Var.y;
                if (p9bVar == null) {
                    Intrinsics.l("membershipTabEnabled");
                    throw null;
                }
                this.i = true;
                Object objP = ((dte) p9bVar.c).c() instanceof b3r ? p9bVar.p(this) : Boolean.FALSE;
                return objP == vo6Var2 ? vo6Var2 : objP;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (z3) {
                    if (z3) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                ntd ntdVar = v23Var.x;
                if (ntdVar == null) {
                    Intrinsics.l("forYouTabEnabledUseCase");
                    throw null;
                }
                this.i = true;
                Object objA = ntdVar.a(this);
                return objA == vo6Var3 ? vo6Var3 : objA;
        }
    }
}
