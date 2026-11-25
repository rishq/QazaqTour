package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.SystemAlarmService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class cx {
    public static final String a = tgj.f("Alarms");

    public static void a(Context context, r830 r830Var, int i) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        String str = p15.g;
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        p15.d(intent, r830Var);
        PendingIntent service = PendingIntent.getService(context, i, intent, 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        tgj.d().a(a, "Cancelling existing alarm with (workSpecId, systemId) (" + r830Var + ", " + i + ")");
        alarmManager.cancel(service);
    }

    public static void b(Context context, WorkDatabase workDatabase, r830 r830Var, long j) {
        q3y q3yVarB = workDatabase.B();
        o3y o3yVarC = q3yVarB.C(r830Var);
        if (o3yVarC != null) {
            int i = o3yVarC.c;
            a(context, r830Var, i);
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            String str = p15.g;
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_DELAY_MET");
            p15.d(intent, r830Var);
            PendingIntent service = PendingIntent.getService(context, i, intent, 201326592);
            if (alarmManager != null) {
                bx.a(alarmManager, 0, j, service);
                return;
            }
            return;
        }
        Object objW = workDatabase.w(new de1(new ve(new w9g(workDatabase, (byte) 0), (byte) 5), (byte) 17));
        objW.getClass();
        int iIntValue = ((Number) objW).intValue();
        q3yVarB.E(new o3y(r830Var.a, r830Var.b, iIntValue));
        AlarmManager alarmManager2 = (AlarmManager) context.getSystemService("alarm");
        String str2 = p15.g;
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_DELAY_MET");
        p15.d(intent2, r830Var);
        PendingIntent service2 = PendingIntent.getService(context, iIntValue, intent2, 201326592);
        if (alarmManager2 != null) {
            bx.a(alarmManager2, 0, j, service2);
        }
    }
}
