package defpackage;

import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class iw7 implements ThreadFactory {
    public static final ThreadFactory f = Executors.defaultThreadFactory();
    public final AtomicLong b = new AtomicLong();
    public final String c;
    public final byte d;
    public final StrictMode.ThreadPolicy e;

    /* JADX WARN: Multi-variable type inference failed */
    public iw7(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        this.c = str;
        this.d = i;
        this.e = threadPolicy;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = f.newThread(new z21(this, runnable, (byte) 10));
        Locale locale = Locale.ROOT;
        threadNewThread.setName(this.c + " Thread #" + this.b.getAndIncrement());
        return threadNewThread;
    }
}
