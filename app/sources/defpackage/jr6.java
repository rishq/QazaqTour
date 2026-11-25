package defpackage;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jr6 implements Executor {
    public final ExecutorService b;
    public final Object c = new Object();
    public Task d = Tasks.d(null);

    public jr6(ExecutorService executorService) {
        this.b = executorService;
    }

    public final ExecutorService a() {
        return this.b;
    }

    public final Task b(Runnable runnable) {
        Task taskContinueWithTask;
        synchronized (this.c) {
            taskContinueWithTask = this.d.continueWithTask(this.b, new p36(runnable, (byte) 26));
            this.d = taskContinueWithTask;
        }
        return taskContinueWithTask;
    }

    public final Task c(vp6 vp6Var) {
        Task taskContinueWithTask;
        synchronized (this.c) {
            taskContinueWithTask = this.d.continueWithTask(this.b, new p36(vp6Var, (byte) 25));
            this.d = taskContinueWithTask;
        }
        return taskContinueWithTask;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.b.execute(runnable);
    }
}
