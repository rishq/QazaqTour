package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import defpackage.ax60;
import defpackage.cv60;
import defpackage.iq60;
import defpackage.ln60;
import defpackage.m650;
import defpackage.qc60;
import defpackage.xv60;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class AppMeasurementJobService extends JobService implements xv60 {
    public iq60 b;

    @Override // defpackage.xv60
    public final boolean a(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.xv60
    public final void c(JobParameters jobParameters) {
        jobFinished(jobParameters, false);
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

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        iq60 iq60VarD = d();
        Service service = (Service) iq60VarD.b;
        qc60 qc60Var = ln60.a(service, null, null).j;
        ln60.e(qc60Var);
        String string = jobParameters.getExtras().getString("action");
        qc60Var.p.a(string, "Local AppMeasurementJobService called. action");
        if (!"com.google.android.gms.measurement.UPLOAD".equals(string)) {
            return true;
        }
        cv60 cv60Var = new cv60();
        cv60Var.c = iq60VarD;
        cv60Var.d = qc60Var;
        cv60Var.e = jobParameters;
        ax60 ax60VarL = ax60.l(service);
        ax60VarL.m().d2(new m650(ax60VarL, cv60Var, (byte) 16));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return false;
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

    @Override // defpackage.xv60
    public final void b(Intent intent) {
    }
}
