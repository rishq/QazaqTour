package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class b470 {
    public static b470 e;
    public int a;
    public final Object b;
    public final Object c;
    public Object d;

    public b470(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.d = new az60(this);
        this.a = 1;
        this.c = scheduledExecutorService;
        this.b = context.getApplicationContext();
    }

    public static synchronized b470 a(Context context) {
        b470 b470Var;
        b470Var = e;
        if (b470Var == null) {
            b470Var = new b470(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new kkl("MessengerIpcClient"))));
            e = b470Var;
        }
        return b470Var;
    }

    public synchronized w470 b(z070 z070Var) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Queueing ".concat(z070Var.toString()));
            }
            if (!((az60) this.d).d(z070Var)) {
                az60 az60Var = new az60(this);
                this.d = az60Var;
                az60Var.d(z070Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return z070Var.b.a;
    }

    public b470(int i, im3 im3Var, ycd ycdVar, CoroutineContext coroutineContext) {
        this.b = ycdVar;
        this.a = i;
        this.c = im3Var;
        this.d = coroutineContext;
    }
}
