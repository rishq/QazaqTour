package defpackage;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yug {
    public static final List k = iz4.j(vsx.SESSION, vsx.CRASH);
    public final hwu a;
    public final zxm b;
    public final zxm c;
    public final xxg d;
    public final t7a e;
    public final w5r f;
    public final ConcurrentHashMap g;
    public final ConcurrentHashMap h;
    public final AtomicReference i;
    public volatile String j;

    public yug(hwu hwuVar, zxm zxmVar, zxm zxmVar2, xxg xxgVar, t7a t7aVar, w5r w5rVar) {
        t7aVar.getClass();
        this.a = hwuVar;
        this.b = zxmVar;
        this.c = zxmVar2;
        this.d = xxgVar;
        this.e = t7aVar;
        this.f = w5rVar;
        this.g = new ConcurrentHashMap();
        this.h = new ConcurrentHashMap();
        this.i = new AtomicReference(xug.ACTIVE);
    }

    public static FutureTask a() {
        FutureTask futureTask = new FutureTask(new jz9((byte) 1));
        futureTask.run();
        return futureTask;
    }

    public final void b(isa isaVar, ebx ebxVar, ebx ebxVar2) {
        xxg xxgVar = this.d;
        try {
            boolean z = ebxVar.e;
            vsx vsxVar = ebxVar.d;
            zxm zxmVar = this.c;
            zxm zxmVar2 = z ? this.b : zxmVar;
            gd8 gd8Var = new gd8((Object) ebxVar, (Object) this, (Object) isaVar, (byte) 22);
            uy2 uy2Var = (uy2) zxmVar2.d;
            try {
                uy2Var.o(ebxVar, new egn((Object) gd8Var, (byte) 15));
            } catch (Throwable th) {
                ((zxg) ((xxg) uy2Var.c)).c(gxg.d, th);
            }
            if (ebxVar2 == null) {
                ConcurrentHashMap concurrentHashMap = this.h;
                ebxVar2 = z ? (ebx) concurrentHashMap.remove(vsxVar) : (ebx) concurrentHashMap.put(vsxVar, ebxVar);
            }
            if (z) {
                if (this.i.get() == xug.ACTIVE) {
                    hwu hwuVar = this.a;
                    if (hwuVar.o.compareAndSet(false, true)) {
                        hwuVar.d.a.submit(new fwu(hwuVar, (byte) 2)).getClass();
                    }
                }
            } else if (!k.contains(vsxVar)) {
                ((zxg) xxgVar).c(vwg.d, new IllegalStateException("Unexpected envelope type cache attempt: " + vsxVar));
            }
            if (ebxVar2 != null) {
                szi.E(zxmVar, ebxVar2);
            }
        } catch (Throwable th2) {
            ((zxg) xxgVar).c(uwg.d, th2);
        }
    }

    public final Future c(isa isaVar, ebx ebxVar, ebx ebxVar2) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        isaVar.getClass();
        otp otpVar = ebxVar.f;
        if ((otpVar == otp.JVM_CRASH || otpVar == otp.REACT_NATIVE_CRASH) && ebxVar.e) {
            AtomicReference atomicReference = this.i;
            xug xugVar = xug.ACTIVE;
            xug xugVar2 = xug.CRASH_RECEIVED;
            while (!atomicReference.compareAndSet(xugVar, xugVar2)) {
                if (atomicReference.get() != xugVar) {
                    return a();
                }
            }
            this.j = ebxVar.c;
            hwu hwuVar = this.a;
            vy2 vy2Var = hwuVar.d;
            try {
                ect ectVar = gct.c;
                ScheduledExecutorService scheduledExecutorService = vy2Var.a;
                scheduledExecutorService.shutdown();
                scheduledExecutorService.awaitTermination(0L, timeUnit);
            } catch (Throwable unused) {
                ect ectVar2 = gct.c;
            }
            try {
                ScheduledExecutorService scheduledExecutorService2 = hwuVar.e.a;
                scheduledExecutorService2.shutdown();
                scheduledExecutorService2.awaitTermination(0L, timeUnit);
            } catch (Throwable unused2) {
                ect ectVar3 = gct.c;
            }
            try {
                ExecutorService executorService = this.f.a;
                executorService.shutdown();
                executorService.awaitTermination(0L, timeUnit);
            } catch (Throwable unused3) {
                ect ectVar4 = gct.c;
            }
            b(isaVar, ebxVar, ebxVar2);
            return a();
        }
        if (this.i.get() == xug.CRASH_RECEIVED) {
            b(isaVar, ebxVar, ebxVar2);
            if (ebxVar.d == vsx.SESSION && ebxVar.e && Intrinsics.f(ebxVar.c, this.j)) {
                this.i.set(xug.SEALED);
            }
            return a();
        }
        if (this.i.get() != xug.ACTIVE) {
            return a();
        }
        Future<?> futureSubmit = this.f.a.submit(new s5r(ebxVar, new fr8(this, isaVar, ebxVar, ebxVar2, (byte) 6)));
        futureSubmit.getClass();
        if (!ebxVar.e) {
            Future future = (Future) this.g.get(ebxVar.d);
            this.g.put(ebxVar.d, futureSubmit);
            if (future != null) {
                w5r w5rVar = this.f;
                if (future.cancel(false)) {
                    Runnable runnable = future instanceof Runnable ? (Runnable) future : null;
                    if (runnable != null) {
                        ExecutorService executorService2 = w5rVar.a;
                        ThreadPoolExecutor threadPoolExecutor = executorService2 instanceof ThreadPoolExecutor ? (ThreadPoolExecutor) executorService2 : null;
                        if (threadPoolExecutor != null) {
                            threadPoolExecutor.remove(runnable);
                        }
                    }
                }
            }
        }
        return futureSubmit;
    }
}
