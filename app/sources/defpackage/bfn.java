package defpackage;

import android.graphics.Rect;
import java.io.Closeable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bfn implements Closeable {
    public xeq[] b;
    public final Rect c;
    public final AtomicReference d;
    public final xeq e;
    public final xeq f;

    public bfn(xeq xeqVar, xeq xeqVar2, Rect rect, vke vkeVar) {
        this.b = new xeq[]{xeqVar, xeqVar2};
        this.c = rect;
        this.d = new AtomicReference(vkeVar);
        this.e = xeqVar;
        this.f = xeqVar2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Runnable runnable = (Runnable) this.d.getAndSet(null);
        if (runnable != null) {
            runnable.run();
        }
        this.b = new xeq[0];
    }
}
