package defpackage;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ucx extends ReferenceQueue implements Runnable, Iterable {
    public final ConcurrentHashMap b;
    public final ConcurrentHashMap c;

    static {
        new AtomicLong();
    }

    public ucx(ConcurrentHashMap concurrentHashMap) {
        this.b = concurrentHashMap;
        this.c = concurrentHashMap;
        Thread thread = new Thread(this);
        thread.setName("weak-ref-cleaner-strictcontextstorage");
        thread.setPriority(1);
        thread.setDaemon(true);
        thread.setContextClassLoader(null);
        thread.start();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new wmw(this, this.b.entrySet().iterator());
    }

    @Override // java.lang.Runnable
    public final void run() {
        while (!Thread.interrupted()) {
            try {
                Reference referenceRemove = remove();
                if (referenceRemove != null && this.c.remove(referenceRemove) != null) {
                    throw new ClassCastException();
                }
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    public final String toString() {
        return this.b.toString();
    }
}
