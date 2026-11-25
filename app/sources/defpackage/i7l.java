package defpackage;

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i7l extends FutureTask {
    public final /* synthetic */ z72 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i7l(z72 z72Var, mh9 mh9Var) {
        super(mh9Var);
        this.b = z72Var;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        z72 z72Var = this.b;
        AtomicBoolean atomicBoolean = z72Var.e;
        try {
            Object obj = get();
            if (atomicBoolean.get()) {
                return;
            }
            z72Var.a(obj);
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (atomicBoolean.get()) {
                return;
            }
            z72Var.a(null);
        } catch (ExecutionException e2) {
            rbc.i("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            rbc.i("An error occurred while executing doInBackground()", th);
        }
    }
}
