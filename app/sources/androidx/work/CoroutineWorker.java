package androidx.work;

import android.content.Context;
import defpackage.al6;
import defpackage.cn3;
import defpackage.i930;
import defpackage.ig5;
import defpackage.jn5;
import defpackage.jq8;
import defpackage.ln1;
import defpackage.lpi;
import defpackage.mj6;
import defpackage.n7h;
import defpackage.o7h;
import defpackage.pi9;
import defpackage.puv;
import defpackage.qpi;
import defpackage.t36;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/work/CoroutineWorker;", "Lqpi;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class CoroutineWorker extends qpi {
    public final n7h f;
    public final puv g;
    public final jq8 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.f = cn3.h();
        puv puvVar = new puv();
        this.g = puvVar;
        puvVar.k(new ig5((Object) this, (byte) 5), ((i930) getTaskExecutor()).a);
        this.h = pi9.b;
    }

    public abstract Object a(Continuation continuation);

    @Override // defpackage.qpi
    public final lpi getForegroundInfoAsync() {
        n7h n7hVarH = cn3.h();
        mj6 mj6VarJ = al6.J(this.h.plus(n7hVarH));
        o7h o7hVar = new o7h(n7hVarH);
        ln1.f0(mj6VarJ, null, null, new t36((Object) o7hVar, (Object) this, (Continuation) null, (byte) 2), 3);
        return o7hVar;
    }

    @Override // defpackage.qpi
    public final void onStopped() {
        super.onStopped();
        this.g.cancel(false);
    }

    @Override // defpackage.qpi
    public final lpi startWork() {
        ln1.f0(al6.J(this.h.plus(this.f)), null, null, new jn5((Object) this, (Continuation) null, (byte) 4), 3);
        return this.g;
    }
}
