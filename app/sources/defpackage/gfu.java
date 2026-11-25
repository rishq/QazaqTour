package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gfu extends AtomicLong implements ThreadFactory {
    public final String b;
    public final int c;
    public final boolean d;

    public gfu(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        String str = this.b + CoreConstants.DASH_CHAR + incrementAndGet();
        Thread b82Var = this.d ? new b82(runnable, str) : new Thread(runnable, str);
        b82Var.setPriority(this.c);
        b82Var.setDaemon(true);
        return b82Var;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public final String toString() {
        return u.p(new StringBuilder("RxThreadFactory["), this.b, "]");
    }

    public gfu(String str) {
        this(str, 5, false);
    }
}
