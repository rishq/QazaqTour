package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.e;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class jh4 extends gh4 {
    public final ycd e;

    public jh4(int i, im3 im3Var, ycd ycdVar, CoroutineContext coroutineContext) {
        super(coroutineContext, i, im3Var);
        this.e = ycdVar;
    }

    @Override // defpackage.gh4, defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) throws Throwable {
        if (this.c == -3) {
            CoroutineContext context = continuation.getContext();
            Boolean bool = Boolean.FALSE;
            oh5 oh5Var = new oh5((byte) 11);
            CoroutineContext coroutineContext = this.b;
            CoroutineContext coroutineContextPlus = !((Boolean) coroutineContext.fold(bool, oh5Var)).booleanValue() ? context.plus(coroutineContext) : go6.a(context, coroutineContext, false);
            if (Intrinsics.f(coroutineContextPlus, context)) {
                Object objK = k(addVar, continuation);
                return objK == vo6.COROUTINE_SUSPENDED ? objK : Unit.a;
            }
            zk6 zk6Var = e.m1;
            if (Intrinsics.f(coroutineContextPlus.get(zk6Var), context.get(zk6Var))) {
                Object objT = si3.T(coroutineContextPlus, si3.v(addVar, continuation.getContext()), dry.b(coroutineContextPlus), new le3(this, null, (byte) 9), continuation);
                return objT == vo6.COROUTINE_SUSPENDED ? objT : Unit.a;
            }
        }
        Object objCollect = super.collect(addVar, continuation);
        return objCollect == vo6.COROUTINE_SUSPENDED ? objCollect : Unit.a;
    }

    @Override // defpackage.gh4
    public final Object g(acr acrVar, Continuation continuation) {
        Object objK = k(new dlv(acrVar), continuation);
        return objK == vo6.COROUTINE_SUSPENDED ? objK : Unit.a;
    }

    public Object k(add addVar, Continuation continuation) {
        Object objCollect = this.e.collect(addVar, continuation);
        return objCollect == vo6.COROUTINE_SUSPENDED ? objCollect : Unit.a;
    }

    @Override // defpackage.gh4
    public final String toString() {
        return this.e + " -> " + super.toString();
    }
}
