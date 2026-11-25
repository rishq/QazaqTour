package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jr8 extends jq6 {
    public final Object f = new Object();
    public final ExecutorService g = Executors.newFixedThreadPool(4, new ir8());
    public volatile Handler h;

    public final boolean G0() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }
}
