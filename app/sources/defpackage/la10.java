package defpackage;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class la10 extends io6 {
    public static final la10 b = new la10();

    @Override // defpackage.io6
    public final void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        ne30 ne30Var = (ne30) coroutineContext.get(ne30.c);
        if (ne30Var != null) {
            ne30Var.b = true;
        } else {
            k530.o("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
    }

    @Override // defpackage.io6
    public final boolean isDispatchNeeded(CoroutineContext coroutineContext) {
        return false;
    }

    @Override // defpackage.io6
    public final io6 limitedParallelism(int i, String str) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // defpackage.io6
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
