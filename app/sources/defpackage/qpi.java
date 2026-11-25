package defpackage;

import android.content.Context;
import android.net.Network;
import android.net.Uri;
import androidx.work.WorkerParameters;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class qpi {
    public final Context b;
    public final WorkerParameters c;
    public volatile int d = -256;
    public boolean e;

    public qpi(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            k530.l("Application Context is null");
            throw null;
        }
        if (workerParameters == null) {
            k530.l("WorkerParameters is null");
            throw null;
        }
        this.b = context;
        this.c = workerParameters;
    }

    public final Context getApplicationContext() {
        return this.b;
    }

    public Executor getBackgroundExecutor() {
        return this.c.f;
    }

    public lpi getForegroundInfoAsync() {
        puv puvVar = new puv();
        puvVar.i(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return puvVar;
    }

    public final UUID getId() {
        return this.c.a;
    }

    public final z58 getInputData() {
        return this.c.b;
    }

    public final Network getNetwork() {
        return (Network) this.c.d.e;
    }

    public final int getRunAttemptCount() {
        return this.c.e;
    }

    public final int getStopReason() {
        return this.d;
    }

    public final Set<String> getTags() {
        return this.c.c;
    }

    public iey getTaskExecutor() {
        return this.c.g;
    }

    public final List<String> getTriggeredContentAuthorities() {
        return (List) this.c.d.c;
    }

    public final List<Uri> getTriggeredContentUris() {
        return (List) this.c.d.d;
    }

    public ga30 getWorkerFactory() {
        return this.c.h;
    }

    public final boolean isStopped() {
        return this.d != -256;
    }

    public final boolean isUsed() {
        return this.e;
    }

    public final lpi setForegroundAsync(cud cudVar) {
        q830 q830Var = this.c.j;
        Context applicationContext = getApplicationContext();
        UUID id = getId();
        q830Var.getClass();
        puv puvVar = new puv();
        q830Var.a.a(new p830((Object) q830Var, (Object) puvVar, (Object) id, (Object) cudVar, (Object) applicationContext, (byte) 0));
        return puvVar;
    }

    public lpi setProgressAsync(z58 z58Var) {
        n930 n930Var = this.c.i;
        getApplicationContext();
        UUID id = getId();
        n930Var.getClass();
        puv puvVar = new puv();
        n930Var.b.a(new hb4(n930Var, id, z58Var, puvVar, (byte) 2));
        return puvVar;
    }

    public final void setUsed() {
        this.e = true;
    }

    public abstract lpi startWork();

    public final void stop(int i) {
        this.d = i;
        onStopped();
    }

    public void onStopped() {
    }
}
