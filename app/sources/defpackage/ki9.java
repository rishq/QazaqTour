package defpackage;

import kotlinx.coroutines.DispatchException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ki9 extends fxu {
    public static final /* synthetic */ long g = rp.a.objectFieldOffset(ki9.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // defpackage.fxu, defpackage.u7h
    public final void o(Object obj) throws DispatchException {
        p(obj);
    }

    @Override // defpackage.fxu, defpackage.u7h
    public final void p(Object obj) throws DispatchException {
        while (true) {
            Unsafe unsafe = rp.a;
            long j = g;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile != 1) {
                    k530.f("Already resumed");
                    return;
                } else {
                    al6.O0(ut3.L0(obj), ozg.b(this.f));
                    return;
                }
            }
            ki9 ki9Var = this;
            if (unsafe.compareAndSwapInt(ki9Var, j, 0, 2)) {
                return;
            } else {
                this = ki9Var;
            }
        }
    }
}
