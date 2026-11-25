package defpackage;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jc10 extends io6 {
    public static final jc10 b = new jc10();

    @Override // defpackage.io6
    public final void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        jq8.c.b.b(runnable, true, false);
    }

    @Override // defpackage.io6
    public final void dispatchYield(CoroutineContext coroutineContext, Runnable runnable) {
        jq8.c.b.b(runnable, true, true);
    }

    @Override // defpackage.io6
    public final io6 limitedParallelism(int i, String str) {
        bb20.n(i);
        if (i >= oey.d) {
            return str != null ? new ikl(this, str) : this;
        }
        return super.limitedParallelism(i, str);
    }

    @Override // defpackage.io6
    public final String toString() {
        return "Dispatchers.IO";
    }
}
