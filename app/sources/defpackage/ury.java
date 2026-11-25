package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ury extends p7h {
    public static final /* synthetic */ long j = rp.a.objectFieldOffset(ury.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ int _state$volatile;
    public final Thread h = Thread.currentThread();
    public ij9 i;

    public static void m(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    @Override // defpackage.p7h
    public final boolean j() {
        return true;
    }

    @Override // defpackage.p7h
    public final void k(Throwable th) {
        while (true) {
            Unsafe unsafe = rp.a;
            long j2 = j;
            int intVolatile = unsafe.getIntVolatile(this, j2);
            if (intVolatile != 0) {
                if (intVolatile == 1 || intVolatile == 2 || intVolatile == 3) {
                    return;
                }
                m(intVolatile);
                throw null;
            }
            ury uryVar = this;
            if (unsafe.compareAndSwapInt(uryVar, j, intVolatile, 2)) {
                uryVar.h.interrupt();
                unsafe.putIntVolatile(uryVar, j2, 3);
                return;
            }
            this = uryVar;
        }
    }

    public final void l() {
        ury uryVar;
        while (true) {
            Unsafe unsafe = rp.a;
            long j2 = j;
            int intVolatile = unsafe.getIntVolatile(this, j2);
            if (intVolatile == 0) {
                uryVar = this;
                if (unsafe.compareAndSwapInt(uryVar, j2, intVolatile, 1)) {
                    ij9 ij9Var = uryVar.i;
                    if (ij9Var != null) {
                        ij9Var.dispose();
                        return;
                    }
                    return;
                }
            } else {
                if (intVolatile != 2) {
                    if (intVolatile == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        m(intVolatile);
                        throw null;
                    }
                }
                uryVar = this;
            }
            this = uryVar;
        }
    }
}
