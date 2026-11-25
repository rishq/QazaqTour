package defpackage;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nt40 extends ua3 {
    public final Context D;
    public volatile byte E;
    public volatile u340 F;
    public volatile csv G;
    public volatile ScheduledExecutorService H;

    public nt40(nv5 nv5Var, Context context, vc0 vc0Var) {
        super(nv5Var, context, vc0Var);
        this.E = (byte) 0;
        this.D = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final r250 F(int i) {
        if (!L()) {
            tq40.h("BillingClientTesting", "Billing Override Service is not ready.");
            G(do60.BILLING_OVERRIDE_SERVICE_CONNECTION_NOT_READY, 28, cw40.a(-1, "Billing Override Service connection is disconnected."));
            return new f250(0);
        }
        cn40 cn40Var = new cn40();
        cn40Var.c = this;
        cn40Var.b = i;
        wy60 wy60Var = new wy60();
        wy60Var.c = new f470();
        e270 e270Var = new e270(wy60Var);
        wy60Var.b = e270Var;
        wy60Var.a = cn40.class;
        try {
            cn40Var.c(wy60Var);
            wy60Var.a = "billingOverrideService.getBillingOverride";
            return e270Var;
        } catch (Exception e) {
            e270Var.b(e);
            return e270Var;
        }
    }

    public final void G(do60 do60Var, int i, db3 db3Var) {
        int i2 = nu40.a;
        hn60 hn60VarB = nu40.b(do60Var, i, db3Var, null, ro60.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(hn60VarB, "ApiFailure should not be null");
        this.h.z(hn60VarB);
    }

    public final void H(int i) {
        int i2 = nu40.a;
        wn60 wn60VarC = nu40.c(i, ro60.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(wn60VarC, "ApiSuccess should not be null");
        f000 f000Var = this.h;
        f000Var.getClass();
        try {
            f000Var.X(wn60VarC, (xo60) f000Var.c);
        } catch (Throwable th) {
            tq40.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void I(int i, s96 s96Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        r250 r250VarF = F(i);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            try {
                if (this.H == null) {
                    this.H = Executors.newSingleThreadScheduledExecutor();
                }
                scheduledExecutorService = this.H;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!r250VarF.isDone()) {
            z450 z450Var = new z450();
            z450Var.i = r250VarF;
            v31 v31Var = new v31();
            v31Var.c = z450Var;
            z450Var.j = scheduledExecutorService.schedule(v31Var, 28500L, timeUnit);
            r250VarF.l(v31Var, uy40.zza);
            r250VarF = z450Var;
        }
        hr40 hr40Var = new hr40(this, i, s96Var, runnable);
        r250VarF.l(new g050(r250VarF, hr40Var, (byte) 0), f());
    }

    public final synchronized boolean L() {
        return (this.E != 2 || this.F == null || this.G == null) ? false : true;
    }

    @Override // defpackage.ua3
    public final void a(m860 m860Var, kx50 kx50Var) {
        I(3, new xx9(kx50Var, (byte) 4), new c86((Object) this, (Object) m860Var, (Object) kx50Var, (byte) 14));
    }

    @Override // defpackage.ua3
    public final void b() {
        synchronized (this) {
            H(27);
            try {
                try {
                    if (this.G != null && this.F != null) {
                        tq40.g("BillingClientTesting", "Unbinding from Billing Override Service.");
                        this.D.unbindService(this.G);
                        this.G = new csv(this, (byte) 2);
                    }
                    this.F = null;
                    if (this.H != null) {
                        this.H.shutdownNow();
                        this.H = null;
                    }
                } catch (RuntimeException e) {
                    tq40.i("BillingClientTesting", "There was an exception while ending Billing Override Service connection!", e);
                }
                this.E = (byte) 3;
            } catch (Throwable th) {
                this.E = (byte) 3;
                throw th;
            }
        }
        super.b();
    }

    @Override // defpackage.ua3
    public final db3 c(Activity activity, lp3 lp3Var) {
        int iIntValue = 0;
        try {
            iIntValue = ((Integer) F(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            G(do60.BILLING_OVERRIDE_SERVICE_CALL_TIMEOUT, 28, cw40.s);
            tq40.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            G(do60.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION, 28, cw40.s);
            tq40.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (iIntValue > 0) {
            db3 db3VarA = cw40.a(iIntValue, "Billing override value was set by a license tester.");
            G(do60.LICENSE_TESTER_BILLING_OVERRIDE, 2, db3VarA);
            E(db3VarA);
            return db3VarA;
        }
        try {
            return super.c(activity, lp3Var);
        } catch (Exception e3) {
            do60 do60Var = do60.BILLING_OVERRIDE_SERVICE_FALLBACK_ERROR;
            db3 db3Var = cw40.h;
            G(do60Var, 2, db3Var);
            tq40.i("BillingClientTesting", "An internal error occurred.", e3);
            return db3Var;
        }
    }

    @Override // defpackage.ua3
    public final void d(ecf ecfVar, xi50 xi50Var) {
        I(7, new xx9(xi50Var, (byte) 3), new c86(this, ecfVar, xi50Var, HttpConstants.CR));
    }

    @Override // defpackage.ua3
    public final void e(ko40 ko40Var) {
        synchronized (this) {
            if (L()) {
                tq40.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                H(26);
            } else if (this.E == 1) {
                tq40.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
            } else if (this.E == 3) {
                tq40.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                G(do60.BILLING_CLIENT_CLOSED, 26, cw40.a(-1, "Billing Override Service connection is disconnected."));
            } else {
                this.E = (byte) 1;
                tq40.g("BillingClientTesting", "Starting Billing Override Service setup.");
                this.G = new csv(this, (byte) 2);
                Intent intent = new Intent("com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND");
                intent.setPackage("com.google.android.apps.play.billingtestcompanion");
                Context context = this.D;
                List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
                do60 do60Var = do60.REASON_UNSPECIFIED;
                if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                    do60Var = do60.INTENT_SERVICE_NOT_FOUND;
                } else {
                    ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                    if (serviceInfo != null) {
                        String str = serviceInfo.packageName;
                        String str2 = serviceInfo.name;
                        if (!Objects.equals(str, "com.google.android.apps.play.billingtestcompanion") || str2 == null) {
                            do60Var = do60.BILLING_SERVICE_BLOCKED;
                            tq40.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                        } else {
                            ComponentName componentName = new ComponentName(str, str2);
                            Intent intent2 = new Intent(intent);
                            intent2.setComponent(componentName);
                            if (context.bindService(intent2, this.G, 1)) {
                                tq40.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                            } else {
                                do60Var = do60.BILLING_SERVICE_BLOCKED;
                                tq40.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                            }
                        }
                    }
                }
                this.E = (byte) 0;
                tq40.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                G(do60Var, 26, cw40.a(2, "Billing Override Service unavailable on device."));
            }
        }
        n(ko40Var);
    }

    public nt40(nv5 nv5Var, Context context, bsr bsrVar, vc0 vc0Var) {
        super(nv5Var, context, bsrVar, vc0Var);
        this.E = (byte) 0;
        this.D = context;
    }
}
