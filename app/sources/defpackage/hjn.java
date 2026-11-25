package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class hjn extends AtomicInteger implements ztr, Runnable {
    public final mzn b;
    public final Object c;

    public hjn(Object obj, mzn mznVar) {
        this.b = mznVar;
        this.c = obj;
    }

    @Override // defpackage.rcw
    public final void clear() {
        lazySet(3);
    }

    @Override // defpackage.cj9
    public final void dispose() {
        set(3);
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return get() == 3;
    }

    @Override // defpackage.rcw
    public final boolean isEmpty() {
        return get() != 1;
    }

    @Override // defpackage.rcw
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // defpackage.rcw
    public final Object poll() {
        if (get() != 1) {
            return null;
        }
        lazySet(3);
        return this.c;
    }

    @Override // defpackage.hur
    public final int requestFusion(int i) {
        lazySet(1);
        return 1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (get() == 0 && compareAndSet(0, 2)) {
            Object obj = this.c;
            mzn mznVar = this.b;
            mznVar.g(obj);
            if (get() == 2) {
                lazySet(3);
                mznVar.a();
            }
        }
    }
}
