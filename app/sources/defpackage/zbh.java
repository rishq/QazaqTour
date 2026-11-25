package defpackage;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zbh extends e98 {
    public final qtg i;
    public final t7a j;
    public final AtomicBoolean k;
    public final CopyOnWriteArrayList l;
    public gk m;

    public zbh(qtg qtgVar) {
        super(qtgVar, s2l.o, "jvm_crash_data_source");
        this.i = qtgVar;
        this.j = qtgVar.g;
        this.k = new AtomicBoolean(false);
        this.l = new CopyOnWriteArrayList();
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler instanceof h8a) {
            return;
        }
        Thread.setDefaultUncaughtExceptionHandler(new h8a(defaultUncaughtExceptionHandler, this, this.e));
    }

    public final void g(Throwable th) {
        th.getClass();
        if (this.k.getAndSet(true)) {
            return;
        }
        hvo.r(this, new sog(0, ((zs5) this.f).j, bp2.class, "isJvmCrashCaptureEnabled", "isJvmCrashCaptureEnabled()Z", 0, (byte) 18), new uxd((Object) this, (Object) th, (byte) 19), 2);
    }
}
