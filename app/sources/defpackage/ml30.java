package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class ml30 {
    public static long a;
    public static long b;
    public static long c;
    public static final AtomicBoolean d = new AtomicBoolean(false);
    public static final ExecutorService e = Executors.newCachedThreadPool(new s6c((byte) 2));
    public static final ArrayList f = new ArrayList();
    public static final Handler g = new Handler(Looper.getMainLooper());
    public static final hl30 h = new hl30((byte) 0);

    public static void a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        c = jCurrentTimeMillis;
        long j = jCurrentTimeMillis - b;
        si30 si30Var = si30.a;
        si30.c(d6e.j(j, "WebView rebuild phase: create=", "ms"), null, 0, 6);
    }

    public static void b() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        b = jCurrentTimeMillis;
        long j = jCurrentTimeMillis - a;
        si30 si30Var = si30.a;
        si30.c(d6e.j(j, "WebView rebuild phase: teardown=", "ms"), null, 0, 6);
    }
}
