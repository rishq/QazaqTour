package com.mapbox.common.location;

import android.app.Activity;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.Task;
import defpackage.b5o;
import defpackage.l7o;
import defpackage.n4o;
import defpackage.v6n;
import java.util.concurrent.Executor;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0013\u0012\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\r\u001a\u00028\u0000\"\n\b\u0001\u0010\u0010*\u0004\u0018\u00010\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0011H\u0016¢\u0006\u0004\b\r\u0010\u0013J\u0013\u0010\u0014\u001a\u00060\u0003j\u0002`\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u001dJ%\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u001b\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u001fJ-\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u001b\u001a\u00020\u001e2\u000e\u0010\u001c\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000 H\u0016¢\u0006\u0004\b!\u0010\"J-\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\u000e\u0010\u001c\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000 H\u0016¢\u0006\u0004\b!\u0010#J%\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u000e\u0010\u001b\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000 H\u0016¢\u0006\u0004\b!\u0010$J\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u001b\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'R\u0018\u0010\u0005\u001a\u00060\u0003j\u0002`\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(¨\u0006)"}, d2 = {"Lcom/mapbox/common/location/FailedTask;", "T", "Lcom/google/android/gms/tasks/Task;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "<init>", "(Ljava/lang/Exception;)V", "", "isComplete", "()Z", "isSuccessful", "isCanceled", "getResult", "()Ljava/lang/Object;", "", "X", "Ljava/lang/Class;", "exceptionType", "(Ljava/lang/Class;)Ljava/lang/Object;", "getException", "()Ljava/lang/Exception;", "Lb5o;", "listener", "addOnFailureListener", "(Lb5o;)Lcom/google/android/gms/tasks/Task;", "Ljava/util/concurrent/Executor;", "p0", "p1", "(Ljava/util/concurrent/Executor;Lb5o;)Lcom/google/android/gms/tasks/Task;", "Landroid/app/Activity;", "(Landroid/app/Activity;Lb5o;)Lcom/google/android/gms/tasks/Task;", "Ll7o;", "addOnSuccessListener", "(Landroid/app/Activity;Ll7o;)Lcom/google/android/gms/tasks/Task;", "(Ljava/util/concurrent/Executor;Ll7o;)Lcom/google/android/gms/tasks/Task;", "(Ll7o;)Lcom/google/android/gms/tasks/Task;", "Ln4o;", "addOnCanceledListener", "(Ln4o;)Lcom/google/android/gms/tasks/Task;", "Ljava/lang/Exception;", "common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FailedTask<T> extends Task<T> {
    private final Exception exception;

    public FailedTask(Exception exc) {
        exc.getClass();
        this.exception = exc;
    }

    public Task<T> addOnCanceledListener(n4o p0) {
        p0.getClass();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public Task<T> addOnFailureListener(Executor p0, b5o p1) {
        p0.getClass();
        p1.getClass();
        throw new v6n("Please use addOnFailureListener(listener: OnFailureListener)");
    }

    public Task<T> addOnSuccessListener(Activity p0, l7o p1) {
        p0.getClass();
        p1.getClass();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public Exception getException() {
        return this.exception;
    }

    @Override // com.google.android.gms.tasks.Task
    public <X extends Throwable> T getResult(Class<X> exceptionType) throws Exception {
        exceptionType.getClass();
        boolean zIsInstance = exceptionType.isInstance(this.exception);
        Exception exc = this.exception;
        if (zIsInstance) {
            throw exc;
        }
        throw new RuntimeExecutionException(exc);
    }

    @Override // com.google.android.gms.tasks.Task
    public boolean isCanceled() {
        return false;
    }

    @Override // com.google.android.gms.tasks.Task
    public boolean isComplete() {
        return true;
    }

    @Override // com.google.android.gms.tasks.Task
    public boolean isSuccessful() {
        return false;
    }

    @Override // com.google.android.gms.tasks.Task
    public Task<T> addOnSuccessListener(l7o p0) {
        p0.getClass();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public Task<T> addOnSuccessListener(Executor p0, l7o p1) {
        p0.getClass();
        p1.getClass();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public Task<T> addOnFailureListener(b5o listener) {
        listener.getClass();
        listener.p(this.exception);
        return this;
    }

    public Task<T> addOnFailureListener(Activity p0, b5o p1) {
        p0.getClass();
        p1.getClass();
        throw new v6n("Please use addOnFailureListener(listener: OnFailureListener)");
    }

    @Override // com.google.android.gms.tasks.Task
    public T getResult() {
        throw new RuntimeExecutionException(this.exception);
    }
}
