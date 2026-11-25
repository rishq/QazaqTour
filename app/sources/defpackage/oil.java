package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class oil extends riv implements mil {
    public static final /* synthetic */ AtomicReferenceFieldUpdater j = AtomicReferenceFieldUpdater.newUpdater(oil.class, Object.class, "owner$volatile");
    public static final /* synthetic */ long k = rp.a.objectFieldOffset(oil.class.getDeclaredField("owner$volatile"));
    private volatile /* synthetic */ Object owner$volatile;

    public oil(boolean z) {
        super(1, z ? 1 : 0);
        this.owner$volatile = z ? null : uq50.b;
    }

    @Override // defpackage.mil
    public final Object a(Continuation continuation) {
        if (tryLock()) {
            return Unit.a;
        }
        d74 d74VarI = uq50.I(ozg.b(continuation));
        try {
            e(new nil(this, d74VarI));
            Object objO = d74VarI.o();
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            if (objO != vo6Var) {
                objO = Unit.a;
            }
            return objO == vo6Var ? objO : Unit.a;
        } catch (Throwable th) {
            d74VarI.A();
            throw th;
        }
    }

    @Override // defpackage.mil
    public final boolean b() {
        return g() == 0;
    }

    @Override // defpackage.mil
    public final void c(Object obj) {
        while (this.b()) {
            Unsafe unsafe = rp.a;
            long j2 = k;
            Object objectVolatile = unsafe.getObjectVolatile(this, j2);
            pq8 pq8Var = uq50.b;
            if (objectVolatile != pq8Var) {
                if (objectVolatile != obj && obj != null) {
                    i1f.m("This mutex is locked by ", objectVolatile, ", but ", obj, " is expected");
                    return;
                }
                while (true) {
                    oil oilVar = this;
                    if (rp.a.compareAndSwapObject(oilVar, k, objectVolatile, pq8Var)) {
                        oilVar.h();
                        return;
                    } else {
                        if (rp.a.getObjectVolatile(oilVar, j2) != objectVolatile) {
                            this = oilVar;
                            break;
                        }
                        this = oilVar;
                    }
                }
            }
        }
        k530.f("This mutex is not locked");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Mutex@");
        sb.append(yg8.E(this));
        sb.append("[isLocked=");
        sb.append(b());
        sb.append(",owner=");
        return coi.k(sb, rp.a.getObjectVolatile(this, k), ']');
    }

    @Override // defpackage.mil
    public final boolean tryLock() {
        if (!i()) {
            return false;
        }
        rp.a.putObjectVolatile(this, k, (Object) null);
        return true;
    }
}
