package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import android.os.PowerManager;
import android.util.Log;
import android.util.SparseArray;
import defpackage.ax60;
import defpackage.iq60;
import defpackage.ln60;
import defpackage.m650;
import defpackage.pq20;
import defpackage.qc60;
import defpackage.s72;
import defpackage.xv60;
import defpackage.zn60;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class AppMeasurementService extends Service implements xv60 {
    public iq60 b;

    @Override // defpackage.xv60
    public final boolean a(int i) {
        return stopSelfResult(i);
    }

    @Override // defpackage.xv60
    public final void b(Intent intent) {
        SparseArray sparseArray = pq20.a;
        int intExtra = intent.getIntExtra("androidx.contentpager.content.wakelockid", 0);
        if (intExtra == 0) {
            return;
        }
        SparseArray sparseArray2 = pq20.a;
        synchronized (sparseArray2) {
            try {
                PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) sparseArray2.get(intExtra);
                if (wakeLock != null) {
                    wakeLock.release();
                    sparseArray2.remove(intExtra);
                } else {
                    Log.w("WakefulBroadcastReceiv.", "No active wake lock id #" + intExtra);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.xv60
    public final void c(JobParameters jobParameters) {
        throw new UnsupportedOperationException();
    }

    public final iq60 d() {
        iq60 iq60Var = this.b;
        if (iq60Var != null) {
            return iq60Var;
        }
        iq60 iq60Var2 = new iq60(this);
        this.b = iq60Var2;
        return iq60Var2;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        iq60 iq60VarD = d();
        if (intent == null) {
            iq60VarD.c().h.b("onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new zn60(ax60.l((Service) iq60VarD.b));
        }
        iq60VarD.c().k.a(action, "onBind received unknown action");
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        qc60 qc60Var = ln60.a((Service) d().b, null, null).j;
        ln60.e(qc60Var);
        qc60Var.p.b("Local AppMeasurementService is starting up");
    }

    @Override // android.app.Service
    public final void onDestroy() {
        qc60 qc60Var = ln60.a((Service) d().b, null, null).j;
        ln60.e(qc60Var);
        qc60Var.p.b("Local AppMeasurementService is shutting down");
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onRebind(Intent intent) {
        iq60 iq60VarD = d();
        if (intent == null) {
            iq60VarD.c().h.b("onRebind called with null intent");
        } else {
            iq60VarD.c().p.a(intent.getAction(), "onRebind called. action");
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        iq60 iq60VarD = d();
        Service service = (Service) iq60VarD.b;
        qc60 qc60Var = ln60.a(service, null, null).j;
        ln60.e(qc60Var);
        if (intent == null) {
            qc60Var.k.b("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        qc60Var.p.c("Local AppMeasurementService called. startId, action", Integer.valueOf(i2), action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            return 2;
        }
        s72 s72Var = new s72();
        s72Var.d = iq60VarD;
        s72Var.c = i2;
        s72Var.e = qc60Var;
        s72Var.f = intent;
        ax60 ax60VarL = ax60.l(service);
        ax60VarL.m().d2(new m650(ax60VarL, s72Var, (byte) 16));
        return 2;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        iq60 iq60VarD = d();
        if (intent == null) {
            iq60VarD.c().h.b("onUnbind called with null intent");
            return true;
        }
        iq60VarD.c().p.a(intent.getAction(), "onUnbind called for intent. action");
        return true;
    }
}
