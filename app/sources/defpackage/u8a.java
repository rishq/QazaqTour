package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class u8a implements Runnable {
    public final /* synthetic */ byte b;

    public /* synthetic */ u8a(byte b) {
        this.b = b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                try {
                    int i = w9z.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (r8a.d()) {
                        r8a.a().e();
                        break;
                    }
                    return;
                } finally {
                    int i2 = w9z.a;
                    Trace.endSection();
                }
            case 1:
                return;
            default:
                for (ScheduledThreadPoolExecutor scheduledThreadPoolExecutor : new ArrayList(uvu.d.keySet())) {
                    if (scheduledThreadPoolExecutor.isShutdown()) {
                        uvu.d.remove(scheduledThreadPoolExecutor);
                    } else {
                        scheduledThreadPoolExecutor.purge();
                    }
                }
                return;
        }
    }

    public String toString() {
        switch (this.b) {
            case 1:
                return "EmptyRunnable";
            default:
                return super.toString();
        }
    }

    private final void a() {
    }
}
