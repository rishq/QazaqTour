package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.PersistableBundle;
import defpackage.a0b;
import defpackage.c9j;
import defpackage.i1f;
import defpackage.o4x;
import defpackage.r830;
import defpackage.s39;
import defpackage.tgj;
import defpackage.wbr;
import defpackage.x3y;
import defpackage.y3y;
import defpackage.y830;
import defpackage.z3y;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class SystemJobService extends JobService implements a0b {
    public static final String f = tgj.f("SystemJobService");
    public y830 b;
    public final HashMap c = new HashMap();
    public final s39 d = new s39((byte) 22);
    public s39 e;

    public static r830 b(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new r830(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // defpackage.a0b
    public final void a(r830 r830Var, boolean z) {
        JobParameters jobParameters;
        tgj.d().a(f, r830Var.a + " executed on JobScheduler");
        synchronized (this.c) {
            jobParameters = (JobParameters) this.c.remove(r830Var);
        }
        this.d.K(r830Var);
        if (jobParameters != null) {
            jobFinished(jobParameters, z);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            y830 y830VarD = y830.d(getApplicationContext());
            this.b = y830VarD;
            wbr wbrVar = y830VarD.f;
            this.e = new s39(wbrVar, y830VarD.d);
            wbrVar.a(this);
        } catch (IllegalStateException e) {
            if (Application.class.equals(getApplication().getClass())) {
                tgj.d().g(f, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
            } else {
                i1f.n("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
            }
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        y830 y830Var = this.b;
        if (y830Var != null) {
            y830Var.f.e(this);
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        if (this.b == null) {
            tgj.d().a(f, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        r830 r830VarB = b(jobParameters);
        if (r830VarB == null) {
            tgj.d().b(f, "WorkSpec id not found!");
            return false;
        }
        synchronized (this.c) {
            try {
                if (this.c.containsKey(r830VarB)) {
                    tgj.d().a(f, "Job is already being executed by SystemJobService: " + r830VarB);
                    return false;
                }
                tgj.d().a(f, "onStartJob for " + r830VarB);
                this.c.put(r830VarB, jobParameters);
                c9j c9jVar = new c9j((byte) 22);
                if (x3y.b(jobParameters) != null) {
                    c9jVar.d = Arrays.asList(x3y.b(jobParameters));
                }
                if (x3y.a(jobParameters) != null) {
                    c9jVar.c = Arrays.asList(x3y.a(jobParameters));
                }
                c9jVar.e = y3y.a(jobParameters);
                this.e.O(this.d.R(r830VarB), c9jVar);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        boolean zContains;
        if (this.b == null) {
            tgj.d().a(f, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        r830 r830VarB = b(jobParameters);
        if (r830VarB == null) {
            tgj.d().b(f, "WorkSpec id not found!");
            return false;
        }
        tgj.d().a(f, "onStopJob for " + r830VarB);
        synchronized (this.c) {
            this.c.remove(r830VarB);
        }
        o4x o4xVarK = this.d.K(r830VarB);
        if (o4xVarK != null) {
            int iA = Build.VERSION.SDK_INT >= 31 ? z3y.a(jobParameters) : -512;
            s39 s39Var = this.e;
            s39Var.getClass();
            s39Var.P(o4xVarK, iA);
        }
        wbr wbrVar = this.b.f;
        String str = r830VarB.a;
        synchronized (wbrVar.k) {
            zContains = wbrVar.i.contains(str);
        }
        return !zContains;
    }
}
