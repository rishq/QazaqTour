package defpackage;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class aud implements Runnable {
    public static final String f = tgj.f("ForceStopRunnable");
    public static final long g = 315360000000L;
    public final Context b;
    public final y830 c;
    public final w9g d;
    public int e = 0;

    public aud(Context context, y830 y830Var) {
        this.b = context.getApplicationContext();
        this.c = y830Var;
        this.d = y830Var.g;
    }

    public static void c(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        int i = Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i);
        long jCurrentTimeMillis = System.currentTimeMillis() + g;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, broadcast);
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x020e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0226  */
    /* JADX WARN: Code duplicated, block: B:145:? A[RETURN, SYNTHETIC] */
    public final void a() {
        boolean z;
        w9g w9gVar = this.d;
        y830 y830Var = this.c;
        kt5 kt5Var = y830Var.b;
        w9g w9gVar2 = y830Var.g;
        WorkDatabase workDatabase = y830Var.c;
        String str = w3y.f;
        Context context = this.b;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        ArrayList<JobInfo> arrayListD = w3y.d(context, jobScheduler);
        q3y q3yVarB = workDatabase.B();
        q3yVarB.getClass();
        ivt ivtVarA = ivt.a(0, "SELECT DISTINCT work_spec_id FROM SystemIdInfo");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) q3yVarB.b;
        workDatabase_Impl.b();
        Cursor cursorA0 = khg.A0(workDatabase_Impl, ivtVarA, false);
        try {
            ArrayList arrayList = new ArrayList(cursorA0.getCount());
            while (cursorA0.moveToNext()) {
                arrayList.add(cursorA0.isNull(0) ? null : cursorA0.getString(0));
            }
            cursorA0.close();
            ivtVarA.b();
            HashSet hashSet = new HashSet(arrayListD != null ? arrayListD.size() : 0);
            if (arrayListD != null && !arrayListD.isEmpty()) {
                for (JobInfo jobInfo : arrayListD) {
                    r830 r830VarF = w3y.f(jobInfo);
                    if (r830VarF != null) {
                        hashSet.add(r830VarF.a);
                    } else {
                        w3y.a(jobScheduler, jobInfo.getId());
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (!hashSet.contains((String) it.next())) {
                        tgj.d().a(w3y.f, "Reconciling jobs");
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
            if (z) {
                workDatabase.c();
                try {
                    x930 x930VarE = workDatabase.E();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        x930VarE.o(-1L, (String) it2.next());
                    }
                    workDatabase.x();
                    workDatabase.t();
                } catch (Throwable th) {
                    workDatabase.t();
                    throw th;
                }
            }
            x930 x930VarE2 = workDatabase.E();
            m930 m930VarD = workDatabase.D();
            workDatabase.c();
            try {
                ArrayList<t930> arrayListH = x930VarE2.h();
                boolean zIsEmpty = arrayListH.isEmpty();
                if (!zIsEmpty) {
                    for (t930 t930Var : arrayListH) {
                        t830 t830Var = t830.ENQUEUED;
                        String str2 = t930Var.a;
                        x930VarE2.s(t830Var, str2);
                        x930VarE2.t(-512, str2);
                        x930VarE2.o(-1L, str2);
                    }
                }
                WorkDatabase_Impl workDatabase_Impl2 = (WorkDatabase_Impl) m930VarD.b;
                workDatabase_Impl2.b();
                p3y p3yVar = (p3y) m930VarD.e;
                y0e y0eVarB = p3yVar.b();
                workDatabase_Impl2.c();
                try {
                    y0eVarB.c();
                    workDatabase_Impl2.x();
                    workDatabase_Impl2.t();
                    p3yVar.p(y0eVarB);
                    workDatabase.x();
                    workDatabase.t();
                    boolean z2 = !zIsEmpty || z;
                    Long lD = w9gVar2.a.A().D("reschedule_needed");
                    String str3 = f;
                    if (lD != null && lD.longValue() == 1) {
                        tgj.d().a(str3, "Rescheduling Workers.");
                        y830Var.g();
                        w9gVar2.getClass();
                        w9gVar2.a.A().F(new ezq(0L, "reschedule_needed"));
                        return;
                    }
                    try {
                        int i = Build.VERSION.SDK_INT;
                        int i2 = i >= 31 ? 570425344 : 536870912;
                        Intent intent = new Intent();
                        intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
                        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
                        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i2);
                        if (i < 30) {
                            if (broadcast == null) {
                                c(context);
                                tgj.d().a(str3, "Application was force-stopped, rescheduling.");
                                y830Var.g();
                                zgx zgxVar = kt5Var.c;
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                w9gVar.getClass();
                                w9gVar.a.A().F(new ezq(Long.valueOf(jCurrentTimeMillis), "last_force_stop_ms"));
                                return;
                            }
                            if (z2) {
                                tgj.d().a(str3, "Found unfinished work, scheduling it.");
                                bwu.b(kt5Var, workDatabase, y830Var.e);
                            }
                        }
                        if (broadcast != null) {
                            broadcast.cancel();
                        }
                        List historicalProcessExitReasons = ((ActivityManager) context.getSystemService(ggz.ACTIVITY)).getHistoricalProcessExitReasons(null, 0, 0);
                        if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                            Long lD2 = w9gVar.a.A().D("last_force_stop_ms");
                            long jLongValue = lD2 != null ? lD2.longValue() : 0L;
                            for (int i3 = 0; i3 < historicalProcessExitReasons.size(); i3++) {
                                ApplicationExitInfo applicationExitInfoC = rbc.c(historicalProcessExitReasons.get(i3));
                                if (applicationExitInfoC.getReason() == 10 && applicationExitInfoC.getTimestamp() >= jLongValue) {
                                    tgj.d().a(str3, "Application was force-stopped, rescheduling.");
                                    y830Var.g();
                                    zgx zgxVar2 = kt5Var.c;
                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                    w9gVar.getClass();
                                    w9gVar.a.A().F(new ezq(Long.valueOf(jCurrentTimeMillis2), "last_force_stop_ms"));
                                    return;
                                }
                            }
                        }
                        if (z2) {
                            tgj.d().a(str3, "Found unfinished work, scheduling it.");
                            bwu.b(kt5Var, workDatabase, y830Var.e);
                        }
                    } catch (IllegalArgumentException e) {
                        e = e;
                        if (tgj.d().a <= 5) {
                            Log.w(str3, "Ignoring exception", e);
                        }
                    } catch (SecurityException e2) {
                        e = e2;
                        if (tgj.d().a <= 5) {
                            Log.w(str3, "Ignoring exception", e);
                        }
                    }
                } catch (Throwable th2) {
                    workDatabase_Impl2.t();
                    p3yVar.p(y0eVarB);
                    throw th2;
                }
            } catch (Throwable th3) {
                workDatabase.t();
                throw th3;
            }
        } catch (Throwable th4) {
            cursorA0.close();
            ivtVarA.b();
            throw th4;
        }
    }

    public final boolean b() {
        this.c.b.getClass();
        boolean zIsEmpty = TextUtils.isEmpty(null);
        String str = f;
        if (zIsEmpty) {
            tgj.d().a(str, "The default process name was not specified.");
            return true;
        }
        int i = rbr.a;
        Context context = this.b;
        context.getClass();
        boolean zF = Intrinsics.f(vh1.a.a(), context.getApplicationInfo().processName);
        tgj.d().a(str, "Is default app process = " + zF);
        return zF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.b;
        String str = f;
        y830 y830Var = this.c;
        kt5 kt5Var = y830Var.b;
        try {
            if (!b()) {
                y830Var.f();
                return;
            }
            while (true) {
                try {
                    h7z.c(context);
                    tgj.d().a(str, "Performing cleanup operations.");
                    try {
                        a();
                        y830Var.f();
                        return;
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteTableLockedException e) {
                        int i = this.e + 1;
                        this.e = i;
                        if (i >= 3) {
                            String str2 = jiz.h(context) ? "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store." : "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                            tgj.d().c(str, str2, e);
                            IllegalStateException illegalStateException = new IllegalStateException(str2, e);
                            kt5Var.getClass();
                            throw illegalStateException;
                        }
                        long j = ((long) i) * 300;
                        String str3 = "Retrying after " + j;
                        if (tgj.d().a <= 3) {
                            Log.d(str, str3, e);
                        }
                        try {
                            Thread.sleep(((long) this.e) * 300);
                        } catch (InterruptedException unused) {
                        }
                    }
                } catch (SQLiteException e2) {
                    tgj.d().b(str, "Unexpected SQLite exception during migrations");
                    IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e2);
                    kt5Var.getClass();
                    throw illegalStateException2;
                }
            }
        } catch (Throwable th) {
            y830Var.f();
            throw th;
        }
    }
}
