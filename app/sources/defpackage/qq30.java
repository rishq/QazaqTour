package defpackage;

import java.io.Serializable;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qq30 implements ThreadFactory {
    public final /* synthetic */ byte b;
    public final Object c;
    public final /* synthetic */ Serializable d;

    public qq30(String str, byte b) {
        this.b = b;
        switch (b) {
            case 1:
                this.d = str;
                this.c = new AtomicInteger(1);
                break;
            default:
                this.d = str;
                this.c = new AtomicInteger(1);
                break;
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        byte b = this.b;
        Serializable serializable = this.d;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new Thread(runnable, "AdWorker(" + ((String) serializable) + ") #" + ((AtomicInteger) obj).getAndIncrement());
            case 1:
                return new Thread(runnable, "AdWorker(" + ((String) serializable) + ") #" + ((AtomicInteger) obj).getAndIncrement());
            default:
                Thread threadNewThread = ((ThreadFactory) obj).newThread(runnable);
                Objects.requireNonNull(threadNewThread);
                AtomicLong atomicLong = (AtomicLong) serializable;
                Objects.requireNonNull(atomicLong);
                long andIncrement = atomicLong.getAndIncrement();
                Locale locale = Locale.ROOT;
                threadNewThread.setName("HealthData-HealthDataSdkService-" + andIncrement);
                return threadNewThread;
        }
    }

    public qq30(ThreadFactory threadFactory, AtomicLong atomicLong) {
        this.b = (byte) 2;
        this.c = threadFactory;
        this.d = atomicLong;
    }
}
