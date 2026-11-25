package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b92 {
    public final AtomicReference a;

    public b92(byte b) {
        switch (b) {
            case 1:
                this.a = new AtomicReference(null);
                break;
            default:
                this.a = new AtomicReference(null);
                break;
        }
    }

    public boolean a(w7i w7iVar) {
        AtomicReference atomicReference;
        do {
            atomicReference = this.a;
            if (atomicReference.compareAndSet(null, w7iVar)) {
                return true;
            }
        } while (atomicReference.get() == null);
        return false;
    }

    public Object b() {
        return this.a.get();
    }
}
