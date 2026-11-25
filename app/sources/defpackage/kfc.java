package defpackage;

import java.time.ZonedDateTime;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kfc extends lwx implements Function2 {
    public final /* synthetic */ byte h = 1;
    public boolean i;
    public final /* synthetic */ mfc j;
    public final /* synthetic */ e20 k;
    public final /* synthetic */ j2t l;
    public final /* synthetic */ ZonedDateTime m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kfc(mfc mfcVar, e20 e20Var, j2t j2tVar, ZonedDateTime zonedDateTime, Continuation continuation) {
        super(2, continuation);
        this.j = mfcVar;
        this.k = e20Var;
        this.l = j2tVar;
        this.m = zonedDateTime;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new kfc(this.j, this.l, this.k, this.m, continuation);
            default:
                return new kfc(this.j, this.k, this.l, this.m, continuation);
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
        return ((kfc) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objP;
        Object objB;
        byte b = this.h;
        ZonedDateTime zonedDateTime = this.m;
        j2t j2tVar = this.l;
        mfc mfcVar = this.j;
        e20 e20Var = this.k;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    mfcVar.G6(new l07((byte) 24));
                    i550 i550Var = mfcVar.e;
                    this.i = true;
                    objP = i550Var.p(j2tVar, 3000L, this);
                    if (objP == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objP = ((gct) obj).b;
                }
                Throwable thB = gct.b(objP);
                if (thB == null) {
                    mfcVar.C6(new icc(e20Var, zonedDateTime));
                } else {
                    tfj.k(mfcVar.k.a(), "FeatureBenefitsViewModel", "Failed to claim web retention discount", thB, null, null, 24);
                    ln1.f0(a930.G(mfcVar), null, null, new lfc(mfcVar, tdc.a, (Continuation) null, (byte) 0), 3);
                }
                Unit unit = Unit.a;
                mfcVar.G6(new l07((byte) 25));
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    mfcVar.G6(new l07((byte) 26));
                    ssr ssrVar = mfcVar.i;
                    this.i = true;
                    objB = ssrVar.b(e20Var, j2tVar, null, this);
                    if (objB == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objB = obj;
                }
                hsr hsrVar = (hsr) objB;
                if (hsrVar instanceof csr) {
                    Function0 function0 = ((csr) hsrVar).a;
                    mfcVar.i.c(new s7c(mfcVar, (byte) 1), new gd8(mfcVar, e20Var, zonedDateTime, (byte) 11));
                    function0.invoke();
                } else if (hsrVar instanceof gsr) {
                    mfcVar.B6(String.valueOf(((gsr) hsrVar).a));
                } else if (hsrVar instanceof esr) {
                    mfcVar.B6("constrained bandwidth");
                } else if (Intrinsics.f(hsrVar, fsr.a)) {
                    mfcVar.B6("offline");
                } else {
                    if (!Intrinsics.f(hsrVar, dsr.a)) {
                        k530.a();
                        return null;
                    }
                    mfcVar.B6("bad auth token");
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kfc(mfc mfcVar, j2t j2tVar, e20 e20Var, ZonedDateTime zonedDateTime, Continuation continuation) {
        super(2, continuation);
        this.j = mfcVar;
        this.l = j2tVar;
        this.k = e20Var;
        this.m = zonedDateTime;
    }
}
