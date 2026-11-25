package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nw3 extends hh4 {
    public final Function2 g;

    public nw3(Function2 function2, CoroutineContext coroutineContext, int i, im3 im3Var) {
        super(function2, coroutineContext, i, im3Var, (byte) 0);
        this.g = function2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.hh4, defpackage.gh4
    public final Object g(acr acrVar, Continuation continuation) {
        mw3 mw3Var;
        if (continuation instanceof mw3) {
            mw3Var = (mw3) continuation;
            int i = mw3Var.k;
            if ((i & Level.ALL_INT) != 0) {
                mw3Var.k = i - Level.ALL_INT;
            } else {
                mw3Var = new mw3(this, (yk6) continuation);
            }
        } else {
            mw3Var = new mw3(this, (yk6) continuation);
        }
        Object obj = mw3Var.i;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = mw3Var.k;
        if (i2 == 0) {
            hzg.W(obj);
            mw3Var.h = acrVar;
            mw3Var.k = 1;
            if (super.g(acrVar, mw3Var) == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            acrVar = mw3Var.h;
            hzg.W(obj);
        }
        if (acrVar.isClosedForSend()) {
            return Unit.a;
        }
        k530.f("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
        return null;
    }

    @Override // defpackage.hh4, defpackage.gh4
    public final gh4 h(CoroutineContext coroutineContext, int i, im3 im3Var) {
        return new nw3(this.g, coroutineContext, i, im3Var);
    }
}
