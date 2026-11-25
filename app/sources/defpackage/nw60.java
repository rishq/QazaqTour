package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobScheduler;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nw60 extends qw60 {
    public final AlarmManager f;
    public gw60 g;
    public Integer h;

    public nw60(ax60 ax60Var) {
        super(ax60Var);
        this.f = (AlarmManager) ((ln60) this.c).b.getSystemService("alarm");
    }

    @Override // defpackage.qw60
    public final boolean Z1() {
        ln60 ln60Var = (ln60) this.c;
        AlarmManager alarmManager = this.f;
        if (alarmManager != null) {
            Context context = ln60Var.b;
            alarmManager.cancel(PendingIntent.getBroadcast(context, 0, new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), u150.a));
        }
        JobScheduler jobScheduler = (JobScheduler) ln60Var.b.getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(b2());
        }
        return false;
    }

    public final void a2() {
        ln60 ln60Var = (ln60) this.c;
        Y1();
        j().p.b("Unscheduling upload");
        AlarmManager alarmManager = this.f;
        if (alarmManager != null) {
            Context context = ln60Var.b;
            alarmManager.cancel(PendingIntent.getBroadcast(context, 0, new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), u150.a));
        }
        gw60 gw60Var = this.g;
        if (gw60Var == null) {
            gw60Var = new gw60(this, this.d.m, (byte) 1);
            this.g = gw60Var;
        }
        gw60Var.a();
        JobScheduler jobScheduler = (JobScheduler) ln60Var.b.getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(b2());
        }
    }

    public final int b2() {
        Integer numValueOf = this.h;
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(("measurement" + ((ln60) this.c).b.getPackageName()).hashCode());
            this.h = numValueOf;
        }
        return numValueOf.intValue();
    }
}
