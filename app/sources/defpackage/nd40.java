package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nd40 implements ServiceConnection {
    public final xa3 b;
    public final ef40 c;
    public final ef40 d;
    public final /* synthetic */ ua3 e;

    public nd40(ua3 ua3Var, xa3 xa3Var) {
        this.e = ua3Var;
        aij aijVar = ua3Var.C;
        this.c = new ef40(aijVar);
        this.d = new ef40(aijVar);
        this.b = xa3Var;
    }

    public static /* synthetic */ void a(nd40 nd40Var) {
        ua3 ua3Var = nd40Var.e;
        ua3Var.m(0);
        do60 do60Var = do60.EXECUTE_ASYNC_TIMEOUT;
        db3 db3Var = cw40.k;
        ua3Var.l(db3Var, do60Var);
        nd40Var.e(db3Var);
    }

    public final void b() {
        ef40 ef40Var = this.c;
        ef40Var.c = 0L;
        ef40Var.b = false;
        ef40Var.a();
    }

    public final Long c(boolean z) {
        if (z) {
            ef40 ef40Var = this.c;
            if (!ef40Var.b) {
                return null;
            }
            long jU = ef40Var.a.U();
            uhj.Z("This stopwatch is already stopped.", ef40Var.b);
            ef40Var.b = false;
            long j = (jU - ef40Var.d) + ef40Var.c;
            ef40Var.c = j;
            return Long.valueOf(j / 1000000);
        }
        ef40 ef40Var2 = this.d;
        if (!ef40Var2.b) {
            return null;
        }
        long jU2 = ef40Var2.a.U();
        uhj.Z("This stopwatch is already stopped.", ef40Var2.b);
        ef40Var2.b = false;
        long j2 = (jU2 - ef40Var2.d) + ef40Var2.c;
        ef40Var2.c = j2;
        return Long.valueOf(j2 / 1000000);
    }

    public final void d(db3 db3Var, do60 do60Var, String str, boolean z) {
        try {
            yn60 yn60VarY = ho60.y();
            yn60VarY.e(db3Var.a);
            yn60VarY.c(db3Var.c);
            yn60VarY.d(do60Var);
            if (str != null) {
                yn60VarY.b();
                ho60.t((ho60) yn60VarY.c, str);
            }
            Long lC = c(z);
            ua3 ua3Var = this.e;
            if (!z) {
                mq60 mq60VarV = qq60.v();
                mq60VarV.b();
                qq60.t((qq60) mq60VarV.c, (ho60) yn60VarY.a());
                if (lC != null) {
                    long jLongValue = lC.longValue();
                    mq60VarV.b();
                    qq60.u((qq60) mq60VarV.c, jLongValue);
                }
                ua3Var.h.S((qq60) mq60VarV.a());
                return;
            }
            er60 er60VarX = ir60.x();
            er60VarX.c(false);
            er60VarX.d();
            if (lC != null) {
                long jLongValue2 = lC.longValue();
                er60VarX.b();
                ir60.v((ir60) er60VarX.c, jLongValue2);
            }
            cn60 cn60VarB = hn60.B();
            cn60VarB.c(yn60VarY);
            cn60VarB.e(6);
            cn60VarB.d(er60VarX);
            ua3Var.j((hn60) cn60VarB.a());
        } catch (Throwable th) {
            tq40.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void e(db3 db3Var) {
        ua3 ua3Var = this.e;
        synchronized (ua3Var.a) {
            try {
                if (ua3Var.b == 3) {
                    return;
                }
                try {
                    this.b.b(db3Var);
                } catch (Throwable th) {
                    tq40.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        boolean z;
        tq40.h("BillingClient", "Billing service died.");
        try {
            ua3 ua3Var = this.e;
            synchronized (ua3Var.a) {
                z = true;
                if (ua3Var.b != 1) {
                    z = false;
                }
            }
            f000 f000Var = ua3Var.h;
            if (z) {
                cn60 cn60VarB = hn60.B();
                cn60VarB.e(6);
                yn60 yn60VarY = ho60.y();
                yn60VarY.d(do60.BINDING_DIED);
                cn60VarB.c(yn60VarY);
                er60 er60VarX = ir60.x();
                er60VarX.c(false);
                er60VarX.d();
                cn60VarB.d(er60VarX);
                f000Var.z((hn60) cn60VarB.a());
            } else {
                f000Var.P(oo60.t());
            }
        } catch (Throwable th) {
            tq40.i("BillingClient", "Unable to log.", th);
        }
        ua3 ua3Var2 = this.e;
        synchronized (ua3Var2.a) {
            if (ua3Var2.b != 3 && ua3Var2.b != 0) {
                ua3Var2.m(0);
                ua3Var2.o();
                try {
                    this.b.c();
                } catch (Throwable th2) {
                    tq40.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        gz30 yx30Var;
        tq40.g("BillingClient", "Billing service connected.");
        ua3 ua3Var = this.e;
        synchronized (ua3Var.a) {
            try {
                if (ua3Var.b == 3) {
                    return;
                }
                int i = ty30.c;
                if (iBinder == null) {
                    yx30Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                    yx30Var = iInterfaceQueryLocalInterface instanceof gz30 ? (gz30) iInterfaceQueryLocalInterface : new yx30(iBinder, "com.android.vending.billing.IInAppBillingService", (byte) 2);
                }
                ua3Var.i = yx30Var;
                if (ua3.g(new mh9(this, (byte) 5), 30000L, new v31(this, (byte) 16), ua3Var.s(), ua3Var.f()) == null) {
                    db3 db3VarV = ua3Var.v();
                    ua3Var.l(db3VarV, do60.MISSING_RESULT_FROM_EXECUTE_ASYNC);
                    e(db3VarV);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        boolean z;
        tq40.h("BillingClient", "Billing service disconnected.");
        try {
            ua3 ua3Var = this.e;
            synchronized (ua3Var.a) {
                z = true;
                if (ua3Var.b != 1) {
                    z = false;
                }
            }
            f000 f000Var = ua3Var.h;
            if (z) {
                cn60 cn60VarB = hn60.B();
                cn60VarB.e(6);
                yn60 yn60VarY = ho60.y();
                yn60VarY.d(do60.SERVICE_DISCONNECTED);
                cn60VarB.c(yn60VarY);
                er60 er60VarX = ir60.x();
                er60VarX.c(false);
                er60VarX.d();
                cn60VarB.d(er60VarX);
                f000Var.z((hn60) cn60VarB.a());
            } else {
                f000Var.U(ar60.t());
            }
        } catch (Throwable th) {
            tq40.i("BillingClient", "Unable to log.", th);
        }
        ef40 ef40Var = this.d;
        ef40Var.c = 0L;
        ef40Var.b = false;
        ef40Var.a();
        ua3 ua3Var2 = this.e;
        synchronized (ua3Var2.a) {
            try {
                if (ua3Var2.b == 3) {
                    return;
                }
                ua3Var2.m(0);
                try {
                    this.b.c();
                } catch (Throwable th2) {
                    tq40.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
