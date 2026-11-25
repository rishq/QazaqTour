package defpackage;

import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.io.BufferedInputStream;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ewu implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ hwu c;
    public final /* synthetic */ ebx d;

    public /* synthetic */ ewu(hwu hwuVar, ebx ebxVar, byte b) {
        this.b = b;
        this.c = hwuVar;
        this.d = ebxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i0b c0bVar;
        long j;
        cr4 cr4Var;
        int andIncrement;
        byte b = this.b;
        ebx ebxVar = this.d;
        hwu hwuVar = this.c;
        switch (b) {
            case 0:
                hwuVar.k.remove(ebxVar);
                return;
            default:
                zt9 zt9Var = hwuVar.i;
                if (!((AtomicBoolean) zt9Var.e).get() || zt9Var.C()) {
                    c0bVar = d0b.c;
                } else {
                    try {
                        BufferedInputStream bufferedInputStreamH = ((uy2) hwuVar.b.d).h(ebxVar);
                        if (bufferedInputStreamH != null) {
                            try {
                                c0bVar = hwuVar.c.a(new lju(bufferedInputStreamH, (byte) 9), ebxVar.d, ebxVar.g);
                                bufferedInputStreamH.close();
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    vbh.o(bufferedInputStreamH, th);
                                    throw th2;
                                }
                            }
                        } else {
                            c0bVar = e0b.c;
                        }
                    } catch (Throwable th3) {
                        ((zxg) hwuVar.g).c(rwg.d, th3);
                        c0bVar = new c0b(th3, false);
                    }
                }
                if (hwu.a(c0bVar)) {
                    AtomicLong atomicLong = (AtomicLong) zt9Var.d;
                    do {
                        j = atomicLong.get();
                        Set set = hwu.q;
                        cr4Var = (cr4) zt9Var.c;
                        andIncrement = ((AtomicInteger) zt9Var.g).getAndIncrement();
                    } while (!atomicLong.compareAndSet(j, (((long) (1 << andIncrement)) * AbstractTrafficShapingHandler.DEFAULT_MAX_TIME) + cr4Var.d()));
                }
                vy2 vy2Var = hwuVar.d;
                vy2Var.a.submit(new h1(hwuVar, ebxVar, c0bVar, (byte) 28)).getClass();
                return;
        }
    }
}
