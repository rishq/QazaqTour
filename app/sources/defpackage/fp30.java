package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fp30 implements mup {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ hey b;
    public final /* synthetic */ nup c;

    public fp30(BasePendingResult basePendingResult, hey heyVar, nup nupVar) {
        this.a = basePendingResult;
        this.b = heyVar;
        this.c = nupVar;
    }

    @Override // defpackage.mup
    public final void a(Status status) {
        ict ictVar;
        if (!status.isSuccess()) {
            this.b.a(p510.Q(status));
            return;
        }
        BasePendingResult basePendingResult = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        cn1.z("Result has already been consumed.", !basePendingResult.h);
        try {
            if (!basePendingResult.c.await(0L, timeUnit)) {
                basePendingResult.c(Status.i);
            }
        } catch (InterruptedException unused) {
            basePendingResult.c(Status.g);
        }
        cn1.z("Result is not ready.", basePendingResult.d());
        synchronized (basePendingResult.b) {
            cn1.z("Result has already been consumed.", !basePendingResult.h);
            cn1.z("Result is not ready.", basePendingResult.d());
            ictVar = basePendingResult.f;
            basePendingResult.f = null;
            basePendingResult.h = true;
        }
        if (basePendingResult.e.getAndSet(null) != null) {
            rbc.f();
        } else {
            cn1.x(ictVar);
            this.b.b(this.c.v(ictVar));
        }
    }
}
