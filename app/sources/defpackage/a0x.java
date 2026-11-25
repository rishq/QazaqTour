package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a0x implements Continuation, wo6 {
    public final ih4 b;
    public final CoroutineContext c;

    public a0x(ih4 ih4Var, CoroutineContext coroutineContext) {
        this.b = ih4Var;
        this.c = coroutineContext;
    }

    @Override // defpackage.wo6
    public final wo6 getCallerFrame() {
        return this.b;
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return this.c;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        this.b.resumeWith(obj);
    }
}
