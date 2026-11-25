package defpackage;

import android.app.Activity;
import com.google.android.gms.tasks.DuplicateTaskCompletionException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class w470 extends Task {
    public final Object a = new Object();
    public final dyg b = new dyg();
    public boolean c;
    public volatile boolean d;
    public Object e;
    public Exception f;

    public final void a(Object obj) {
        synchronized (this.a) {
            if (this.c) {
                throw DuplicateTaskCompletionException.a(this);
            }
            this.c = true;
            this.e = obj;
        }
        this.b.j(this);
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnCanceledListener(Activity activity, n4o n4oVar) {
        nj60 nj60Var = new nj60(jey.a, n4oVar);
        this.b.h(nj60Var);
        y370.j(activity).k(nj60Var);
        e();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnCompleteListener(Activity activity, OnCompleteListener onCompleteListener) {
        nj60 nj60Var = new nj60(jey.a, onCompleteListener);
        this.b.h(nj60Var);
        y370.j(activity).k(nj60Var);
        e();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnFailureListener(Executor executor, b5o b5oVar) {
        this.b.h(new nj60(executor, b5oVar));
        e();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnSuccessListener(Executor executor, l7o l7oVar) {
        this.b.h(new nj60(executor, l7oVar));
        e();
        return this;
    }

    public final boolean b(Object obj) {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return false;
                }
                this.c = true;
                this.e = obj;
                this.b.j(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(Exception exc) {
        cn1.y(exc, "Exception must not be null");
        synchronized (this.a) {
            if (this.c) {
                throw DuplicateTaskCompletionException.a(this);
            }
            this.c = true;
            this.f = exc;
        }
        this.b.j(this);
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task continueWith(Executor executor, wk6 wk6Var) {
        w470 w470Var = new w470();
        this.b.h(new l350(executor, wk6Var, w470Var, (byte) 0));
        e();
        return w470Var;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task continueWithTask(Executor executor, wk6 wk6Var) {
        w470 w470Var = new w470();
        this.b.h(new l350(executor, wk6Var, w470Var, (byte) 1));
        e();
        return w470Var;
    }

    public final void d() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return;
                }
                this.c = true;
                this.d = true;
                this.b.j(this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    this.b.j(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.tasks.Task
    public final Exception getException() {
        Exception exc;
        synchronized (this.a) {
            exc = this.f;
        }
        return exc;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Object getResult(Class cls) {
        Object obj;
        synchronized (this.a) {
            try {
                cn1.z("Task is not yet complete", this.c);
                if (this.d) {
                    throw new CancellationException("Task is already canceled.");
                }
                boolean zIsInstance = cls.isInstance(this.f);
                Exception exc = this.f;
                if (zIsInstance) {
                    throw ((Throwable) cls.cast(exc));
                }
                if (exc != null) {
                    throw new RuntimeExecutionException(exc);
                }
                obj = this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean isCanceled() {
        return this.d;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean isComplete() {
        boolean z;
        synchronized (this.a) {
            z = this.c;
        }
        return z;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean isSuccessful() {
        boolean z;
        synchronized (this.a) {
            try {
                z = false;
                if (this.c && !this.d && this.f == null) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task onSuccessTask(pox poxVar) {
        bif bifVar = jey.a;
        w470 w470Var = new w470();
        this.b.h(new nj60(bifVar, poxVar, w470Var));
        e();
        return w470Var;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnFailureListener(b5o b5oVar) {
        addOnFailureListener(jey.a, b5oVar);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnSuccessListener(l7o l7oVar) {
        addOnSuccessListener(jey.a, l7oVar);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task continueWith(wk6 wk6Var) {
        return continueWith(jey.a, wk6Var);
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task continueWithTask(wk6 wk6Var) {
        return continueWithTask(jey.a, wk6Var);
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task onSuccessTask(Executor executor, pox poxVar) {
        w470 w470Var = new w470();
        this.b.h(new nj60(executor, poxVar, w470Var));
        e();
        return w470Var;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnCanceledListener(Executor executor, n4o n4oVar) {
        this.b.h(new nj60(executor, n4oVar));
        e();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnCompleteListener(OnCompleteListener onCompleteListener) {
        this.b.h(new nj60(jey.a, onCompleteListener));
        e();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnCompleteListener(Executor executor, OnCompleteListener onCompleteListener) {
        this.b.h(new nj60(executor, onCompleteListener));
        e();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Object getResult() {
        Object obj;
        synchronized (this.a) {
            try {
                cn1.z("Task is not yet complete", this.c);
                if (!this.d) {
                    Exception exc = this.f;
                    if (exc == null) {
                        obj = this.e;
                    } else {
                        throw new RuntimeExecutionException(exc);
                    }
                } else {
                    throw new CancellationException("Task is already canceled.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
