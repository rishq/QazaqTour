package defpackage;

import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class fwu implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ hwu c;

    public /* synthetic */ fwu(hwu hwuVar, byte b) {
        this.b = b;
        this.c = hwuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        byte b = this.b;
        hwu hwuVar = this.c;
        switch (b) {
            case 0:
                zt9 zt9Var = hwuVar.i;
                AtomicLong atomicLong = (AtomicLong) zt9Var.d;
                do {
                    j = atomicLong.get();
                    if (j == 0) {
                    }
                    vy2 vy2Var = hwuVar.d;
                    vy2Var.a.submit(new fwu(hwuVar, (byte) 1)).getClass();
                    break;
                } while (!atomicLong.compareAndSet(j, 0L));
                ((Set) zt9Var.f).clear();
                vy2 vy2Var2 = hwuVar.d;
                vy2Var2.a.submit(new fwu(hwuVar, (byte) 1)).getClass();
                break;
            case 1:
                hwuVar.c();
                zt9 zt9Var2 = hwuVar.i;
                if (zt9Var2.C()) {
                    hwuVar.e(((AtomicLong) zt9Var2.d).get());
                }
                break;
            default:
                hwuVar.o.set(false);
                hwuVar.c();
                break;
        }
    }
}
