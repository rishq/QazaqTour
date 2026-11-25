package androidx.work.impl.workers;

import android.content.Context;
import android.os.Build;
import androidx.work.WorkerParameters;
import defpackage.ig5;
import defpackage.k96;
import defpackage.l96;
import defpackage.lpi;
import defpackage.puv;
import defpackage.qpi;
import defpackage.t4o;
import defpackage.t86;
import defpackage.t930;
import defpackage.tgj;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/work/impl/workers/ConstraintTrackingWorker;", "Lqpi;", "Lt4o;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ConstraintTrackingWorker extends qpi implements t4o {
    public final WorkerParameters f;
    public final Object g;
    public volatile boolean h;
    public final puv i;
    public qpi j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.f = workerParameters;
        this.g = new Object();
        this.i = new puv();
    }

    @Override // defpackage.t4o
    public final void d(t930 t930Var, l96 l96Var) {
        l96Var.getClass();
        tgj.d().a(t86.a, "Constraints changed for " + t930Var);
        if (l96Var instanceof k96) {
            synchronized (this.g) {
                this.h = true;
                Unit unit = Unit.a;
            }
        }
    }

    @Override // defpackage.qpi
    public final void onStopped() {
        super.onStopped();
        qpi qpiVar = this.j;
        if (qpiVar == null || qpiVar.isStopped()) {
            return;
        }
        qpiVar.stop(Build.VERSION.SDK_INT >= 31 ? getStopReason() : 0);
    }

    @Override // defpackage.qpi
    public final lpi startWork() {
        getBackgroundExecutor().execute(new ig5((Object) this, (byte) 2));
        puv puvVar = this.i;
        puvVar.getClass();
        return puvVar;
    }
}
