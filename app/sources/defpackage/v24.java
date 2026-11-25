package defpackage;

import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v24 implements ThreadFactory {
    public final /* synthetic */ byte b;
    public final Object c;

    public v24(byte b) {
        this.b = b;
        switch (b) {
            case 1:
                this.c = new AtomicInteger(0);
                break;
            case 2:
                this.c = new AtomicInteger(1);
                break;
            case 3:
                this.c = new AtomicInteger(1);
                break;
            case 4:
                this.c = Executors.defaultThreadFactory();
                break;
            default:
                this.c = new AtomicInteger(0);
                break;
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Thread thread = new Thread(new a7(runnable, (byte) 20));
                thread.setPriority(7);
                Locale locale = Locale.US;
                thread.setName("CameraX-core_camera_" + ((AtomicInteger) obj).getAndIncrement());
                return thread;
            case 1:
                Thread thread2 = new Thread(runnable);
                Locale locale2 = Locale.US;
                thread2.setName("CameraX-camerax_io_" + ((AtomicInteger) obj).getAndIncrement());
                return thread2;
            case 2:
                return new Thread(runnable, fbu.f(((AtomicInteger) obj).getAndIncrement(), "AdWorker(SCION_TASK_EXECUTOR) #"));
            case 3:
                return new Thread(runnable, fbu.f(((AtomicInteger) obj).getAndIncrement(), "AdWorker(NG) #"));
            default:
                Thread threadNewThread = ((ThreadFactory) obj).newThread(runnable);
                threadNewThread.setName("ScionFrontendApi");
                return threadNewThread;
        }
    }
}
