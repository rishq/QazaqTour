package defpackage;

import android.content.Context;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b1h implements Executor {
    public static volatile b1h d;
    public final /* synthetic */ byte b;
    public final Object c;

    public b1h(byte b) {
        this.b = b;
        switch (b) {
            case 1:
                this.c = new rp50(Looper.getMainLooper(), (byte) 1);
                break;
            default:
                this.c = Executors.newFixedThreadPool(2, new v24((byte) 1));
                break;
        }
    }

    public static Executor a() {
        if (d != null) {
            return d;
        }
        synchronized (b1h.class) {
            try {
                if (d == null) {
                    d = new b1h((byte) 0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return d;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((ExecutorService) obj).execute(runnable);
                return;
            case 1:
                if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                    ((rp50) obj).post(runnable);
                    return;
                }
                try {
                    runnable.run();
                    return;
                } catch (Throwable th) {
                    m170 m170Var = g470.A.c;
                    Context context = g470.A.g.e;
                    if (context != null) {
                        try {
                            if (((Boolean) lc40.b.e()).booleanValue()) {
                                dl5.z(context, th);
                            }
                        } catch (IllegalStateException unused) {
                        }
                    }
                    throw th;
                }
            default:
                ((uq60) obj).m().d2(runnable);
                return;
        }
    }

    public b1h(uq60 uq60Var) {
        this.b = (byte) 2;
        this.c = uq60Var;
    }
}
