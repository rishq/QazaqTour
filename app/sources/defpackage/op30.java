package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class op30 extends a82 {
    public final Semaphore a;
    public final Set b;

    public op30(Context context, Set set) {
        super(context);
        this.a = new Semaphore(0);
        this.b = set;
    }

    @Override // defpackage.a82
    public final Object loadInBackground() {
        Iterator it = this.b.iterator();
        if (it.hasNext()) {
            ((n1f) it.next()).getClass();
            lr6.p();
            return null;
        }
        try {
            this.a.tryAcquire(0, 5L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Log.i("GACSignInLoader", "Unexpected InterruptedException", e);
            Thread.currentThread().interrupt();
        }
        return null;
    }

    @Override // defpackage.b2j
    public final void onStartLoading() {
        this.a.drainPermits();
        forceLoad();
    }
}
