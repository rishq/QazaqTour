package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mqm extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ drm j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mqm(drm drmVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = drmVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        drm drmVar = this.j;
        switch (b) {
            case 0:
                return new mqm(drmVar, continuation, (byte) 0);
            case 1:
                return new mqm(drmVar, continuation, (byte) 1);
            case 2:
                return new mqm(drmVar, continuation, (byte) 2);
            case 3:
                return new mqm(drmVar, continuation, (byte) 3);
            case 4:
                return new mqm(drmVar, continuation, (byte) 4);
            default:
                return new mqm(drmVar, continuation, (byte) 5);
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
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
        }
        return ((mqm) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        byte b2 = 2;
        byte b3 = 0;
        drm drmVar = this.j;
        Continuation continuation = null;
        byte b4 = 1;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    g1s g1sVar = drmVar.g.i;
                    lqm lqmVar = new lqm(drmVar, b3);
                    this.i = true;
                    if (g1sVar.b.collect(lqmVar, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    ycd ycdVarB = drmVar.d.b(m8j.HighAccuracyDeferredBatchingEnabled, Boolean.TRUE);
                    lqm lqmVar2 = new lqm(drmVar, b4);
                    this.i = true;
                    if (ycdVarB.collect(lqmVar2, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    ycd ycdVarB2 = drmVar.d.b(m8j.HighAccuracyDeferredWindowOverrideEnabled, Boolean.FALSE);
                    lqm lqmVar3 = new lqm(drmVar, b2);
                    this.i = true;
                    if (ycdVarB2.collect(lqmVar3, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    ycd ycdVarB3 = drmVar.d.b(m8j.HighAccuracyDeferredWindowOverrideSeconds, new Integer(60));
                    lqm lqmVar4 = new lqm(drmVar, (byte) 3);
                    this.i = true;
                    if (ycdVarB3.collect(lqmVar4, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    k98 k98Var = drmVar.c;
                    nm9 nm9Var = new nm9(b2, continuation, (byte) 24);
                    this.i = true;
                    if (jq6.x(k98Var, nm9Var, this) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                Object obj2 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    dc8 dc8Var = drmVar.h;
                    this.i = true;
                    Object objZ0 = khg.z0(dc8Var.a, false, true, new xb8(b4), this);
                    if (objZ0 != obj2) {
                        objZ0 = Unit.a;
                    }
                    if (objZ0 == obj2) {
                        return obj2;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
