package defpackage;

import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hr40 {
    public final /* synthetic */ s96 a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ nt40 c;
    public final /* synthetic */ byte d;

    /* JADX WARN: Multi-variable type inference failed */
    public hr40(nt40 nt40Var, int i, s96 s96Var, Runnable runnable) {
        this.d = i;
        this.a = s96Var;
        this.b = runnable;
        this.c = nt40Var;
    }

    public final void a(Throwable th) {
        boolean z = th instanceof TimeoutException;
        nt40 nt40Var = this.c;
        if (z) {
            nt40Var.G(do60.BILLING_OVERRIDE_SERVICE_CALL_TIMEOUT, 28, cw40.s);
            tq40.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            nt40Var.G(do60.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION, 28, cw40.s);
            tq40.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        this.b.run();
    }

    public final void b(Object obj) {
        Integer num = (Integer) obj;
        if (num.intValue() <= 0) {
            this.b.run();
            return;
        }
        db3 db3VarA = cw40.a(num.intValue(), "Billing override value was set by a license tester.");
        this.c.G(do60.LICENSE_TESTER_BILLING_OVERRIDE, this.d, db3VarA);
        this.a.accept(db3VarA);
    }
}
