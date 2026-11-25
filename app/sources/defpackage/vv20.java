package defpackage;

import java.lang.ref.WeakReference;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vv20 extends vzg {
    public final xzg b;
    public final WeakReference c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vv20(xzg xzgVar, kvt kvtVar) {
        super(kvtVar.a);
        kvtVar.getClass();
        this.b = xzgVar;
        this.c = new WeakReference(kvtVar);
    }

    @Override // defpackage.vzg
    public final void a(Set set) {
        set.getClass();
        vzg vzgVar = (vzg) this.c.get();
        if (vzgVar != null) {
            vzgVar.a(set);
            return;
        }
        xzg xzgVar = this.b;
        ReentrantLock reentrantLock = xzgVar.d;
        reentrantLock.lock();
        try {
            qzn qznVar = (qzn) xzgVar.c.remove(this);
            reentrantLock.unlock();
            if (qznVar == null || !xzgVar.b.j(qznVar.a())) {
                return;
            }
            qri.U(new wzg(xzgVar, null, (byte) 1));
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
