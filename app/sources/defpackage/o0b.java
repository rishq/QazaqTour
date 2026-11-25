package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class o0b extends AtomicBoolean implements Runnable, cj9 {
    public final Runnable b;

    public o0b(Runnable runnable) {
        this.b = runnable;
    }

    @Override // defpackage.cj9
    public final void dispose() {
        lazySet(true);
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return get();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (get()) {
            return;
        }
        try {
            this.b.run();
        } finally {
            lazySet(true);
        }
    }
}
