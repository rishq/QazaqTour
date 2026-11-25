package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rq5 {
    public static final HashMap d = new HashMap();
    public static final lz1 e = new lz1((byte) 1);
    public final Executor a;
    public final at5 b;
    public w470 c = null;

    public rq5(Executor executor, at5 at5Var) {
        this.a = executor;
        this.b = at5Var;
    }

    public static Object a(Task task) throws ExecutionException, TimeoutException {
        s0f s0fVar = new s0f((byte) 21);
        Executor executor = e;
        task.addOnSuccessListener(executor, s0fVar);
        task.addOnFailureListener(executor, s0fVar);
        task.addOnCanceledListener(executor, s0fVar);
        if (!((CountDownLatch) s0fVar.c).await(5L, TimeUnit.SECONDS)) {
            throw new TimeoutException("Task await timed out.");
        }
        if (task.isSuccessful()) {
            return task.getResult();
        }
        throw new ExecutionException(task.getException());
    }

    public final synchronized Task b() {
        try {
            w470 w470Var = this.c;
            if (w470Var == null || (w470Var.isComplete() && !this.c.isSuccessful())) {
                this.c = Tasks.b(this.a, new pq5(this.b, (byte) 0));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.c;
    }

    public final uq5 c() {
        synchronized (this) {
            try {
                w470 w470Var = this.c;
                if (w470Var != null && w470Var.isSuccessful()) {
                    return (uq5) this.c.getResult();
                }
                try {
                    return (uq5) a(b());
                } catch (InterruptedException | ExecutionException | TimeoutException e2) {
                    Log.d("FirebaseRemoteConfig", "Reading from storage file failed.", e2);
                    return null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Task d(uq5 uq5Var) {
        qq5 qq5Var = new qq5(this, uq5Var, (byte) 0);
        Executor executor = this.a;
        return Tasks.b(executor, qq5Var).onSuccessTask(executor, new tg5(this, uq5Var, (byte) 1));
    }
}
