package defpackage;

import android.preference.PreferenceManager;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class q01 {
    public static final ReentrantReadWriteLock a = new ReentrantReadWriteLock();
    public static String b;
    public static volatile boolean c;

    public static void a() {
        if (c) {
            return;
        }
        a.writeLock().lock();
        try {
            if (!c) {
                b = PreferenceManager.getDefaultSharedPreferences(y8c.a()).getString("com.facebook.appevents.AnalyticsUserIDStore.userID", null);
                c = true;
            }
        } finally {
            a.writeLock().unlock();
        }
    }

    public static final void b() {
        if (c) {
            return;
        }
        if (ao1.b() == null) {
            eo1.z();
        }
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutorB = ao1.b();
        if (scheduledThreadPoolExecutorB != null) {
            scheduledThreadPoolExecutorB.execute(new n((byte) 3));
        } else {
            k530.f("Required value was null.");
        }
    }
}
