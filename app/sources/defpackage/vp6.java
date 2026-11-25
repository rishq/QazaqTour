package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vp6 implements Callable {
    public final /* synthetic */ long b;
    public final /* synthetic */ Throwable c;
    public final /* synthetic */ Thread d;
    public final /* synthetic */ dr5 e;
    public final /* synthetic */ xp6 f;

    public vp6(xp6 xp6Var, long j, Throwable th, Thread thread, dr5 dr5Var) {
        this.f = xp6Var;
        this.b = j;
        this.c = th;
        this.d = thread;
        this.e = dr5Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        long j = this.b;
        long j2 = j / 1000;
        xp6 xp6Var = this.f;
        String strE = xp6Var.e();
        if (strE == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.d(null);
        }
        xp6Var.c.h();
        lxc lxcVar = xp6Var.m;
        String strConcat = "Persisting fatal event for session ".concat(strE);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", strConcat, null);
        }
        lxcVar.p(this.c, this.d, strE, "crash", j2, true);
        xp6Var.c(j);
        dr5 dr5Var = this.e;
        xp6Var.a(false, dr5Var, false);
        xp6Var.b(new rs3().a, Boolean.FALSE);
        return !xp6Var.b.p() ? Tasks.d(null) : ((hey) ((AtomicReference) dr5Var.h).get()).a.onSuccessTask((jr6) xp6Var.e.c, new ox50(this, strE));
    }
}
