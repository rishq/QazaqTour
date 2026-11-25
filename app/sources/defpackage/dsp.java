package defpackage;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dsp extends io6 {
    public final fi9 b = new fi9();

    @Override // defpackage.io6
    public final void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        coroutineContext.getClass();
        runnable.getClass();
        pi9 pi9Var = pi9.a;
        zhf zhfVar = boj.a.e;
        boolean zIsDispatchNeeded = zhfVar.isDispatchNeeded(coroutineContext);
        fi9 fi9Var = this.b;
        if (zIsDispatchNeeded || fi9Var.b || !fi9Var.a) {
            zhfVar.dispatch(coroutineContext, new z21(fi9Var, runnable, (byte) 12));
        } else if (fi9Var.d.offer(runnable)) {
            fi9Var.a();
        } else {
            k530.f("cannot enqueue any more runnables");
        }
    }

    @Override // defpackage.io6
    public final boolean isDispatchNeeded(CoroutineContext coroutineContext) {
        coroutineContext.getClass();
        pi9 pi9Var = pi9.a;
        if (boj.a.e.isDispatchNeeded(coroutineContext)) {
            return true;
        }
        fi9 fi9Var = this.b;
        return !(fi9Var.b || !fi9Var.a);
    }
}
