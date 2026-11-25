package defpackage;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class noa extends Service {
    static final long MESSAGE_TIMEOUT_S = 20;
    private static final String TAG = "EnhancedIntentService";
    private Binder binder;
    final ExecutorService executor;
    private int lastStartId;
    private final Object lock;
    private int runningTasks;

    public noa() {
        kkl kklVar = new kkl("Firebase-Messaging-Intent-Handle");
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), kklVar);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.executor = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.lock = new Object();
        this.runningTasks = 0;
    }

    public static Task access$000(noa noaVar, Intent intent) {
        if (noaVar.handleIntentOnMainThread(intent)) {
            return Tasks.d(null);
        }
        hey heyVar = new hey();
        noaVar.executor.execute(new er5(noaVar, intent, heyVar, (byte) 3));
        return heyVar.a;
    }

    public final void a(Intent intent) {
        if (intent != null) {
            zvz.D(intent);
        }
        synchronized (this.lock) {
            try {
                int i = this.runningTasks - 1;
                this.runningTasks = i;
                if (i == 0) {
                    stopSelfResultHook(this.lastStartId);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract Intent getStartCommandIntent(Intent intent);

    public abstract void handleIntent(Intent intent);

    public boolean handleIntentOnMainThread(Intent intent) {
        return false;
    }

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        Binder h830Var;
        try {
            if (Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Service received bind request");
            }
            h830Var = this.binder;
            if (h830Var == null) {
                h830Var = new h830(new un8((Object) this, (byte) 10));
                this.binder = h830Var;
            }
        } catch (Throwable th) {
            throw th;
        }
        return h830Var;
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.executor.shutdown();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        w470 w470VarD;
        synchronized (this.lock) {
            this.lastStartId = i2;
            this.runningTasks++;
        }
        Intent startCommandIntent = getStartCommandIntent(intent);
        if (startCommandIntent == null) {
            a(intent);
            return 2;
        }
        byte b = 3;
        if (handleIntentOnMainThread(startCommandIntent)) {
            w470VarD = Tasks.d(null);
        } else {
            hey heyVar = new hey();
            this.executor.execute(new er5(this, startCommandIntent, heyVar, b));
            w470VarD = heyVar.a;
        }
        if (w470VarD.isComplete()) {
            a(intent);
            return 2;
        }
        w470VarD.addOnCompleteListener(new ks8((byte) 1), new e30((Object) this, (Object) intent, (byte) 23));
        return 3;
    }

    public boolean stopSelfResultHook(int i) {
        return stopSelfResult(i);
    }
}
