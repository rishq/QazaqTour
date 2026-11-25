package defpackage;

import kotlin.jvm.internal.Intrinsics;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p7h extends gcj implements ij9, cig {
    public u7h g;

    @Override // defpackage.ij9
    public final void dispose() {
        p7h p7hVar;
        Unsafe unsafe;
        long j;
        u7h u7hVarI = i();
        while (true) {
            Object objM = u7hVarI.M();
            if (objM instanceof p7h) {
                if (objM != this) {
                    return;
                }
                m9a m9aVar = al6.r;
                do {
                    unsafe = rp.a;
                    j = u7h.d;
                    if (unsafe.compareAndSwapObject(u7hVarI, j, objM, m9aVar)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(u7hVarI, j) == objM);
            } else {
                if (!(objM instanceof cig) || ((cig) objM).getList() == null) {
                    return;
                }
                while (true) {
                    Object objE = this.e();
                    if (objE instanceof l1t) {
                        return;
                    }
                    if (objE == this) {
                        return;
                    }
                    objE.getClass();
                    gcj gcjVar = (gcj) objE;
                    Unsafe unsafe2 = rp.a;
                    long j2 = gcj.f;
                    l1t l1tVar = (l1t) unsafe2.getObjectVolatile(gcjVar, j2);
                    if (l1tVar == null) {
                        l1tVar = new l1t(gcjVar);
                        unsafe2.putObjectVolatile(gcjVar, j2, l1tVar);
                    }
                    l1t l1tVar2 = l1tVar;
                    while (true) {
                        Unsafe unsafe3 = rp.a;
                        long j3 = gcj.d;
                        p7hVar = this;
                        if (unsafe3.compareAndSwapObject(p7hVar, j3, objE, l1tVar2)) {
                            gcjVar.c();
                            return;
                        } else if (unsafe3.getObjectVolatile(p7hVar, j3) != objE) {
                            break;
                        } else {
                            this = p7hVar;
                        }
                    }
                    this = p7hVar;
                }
            }
        }
    }

    @Override // defpackage.cig
    public final z4n getList() {
        return null;
    }

    public final u7h i() {
        u7h u7hVar = this.g;
        if (u7hVar != null) {
            return u7hVar;
        }
        Intrinsics.l("job");
        throw null;
    }

    @Override // defpackage.cig
    public final boolean isActive() {
        return true;
    }

    public boolean j() {
        return true;
    }

    public abstract void k(Throwable th);

    @Override // defpackage.gcj
    public final String toString() {
        return getClass().getSimpleName() + '@' + yg8.E(this) + "[job@" + yg8.E(i()) + ']';
    }
}
