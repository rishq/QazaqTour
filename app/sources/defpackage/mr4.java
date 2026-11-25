package defpackage;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mr4 implements AutoCloseable, to6 {
    public final CoroutineContext b;

    public mr4(CoroutineContext coroutineContext) {
        coroutineContext.getClass();
        this.b = coroutineContext;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        cn3.y(this.b, null);
    }

    @Override // defpackage.to6
    public final CoroutineContext getCoroutineContext() {
        return this.b;
    }
}
