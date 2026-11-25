package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class w3y implements rvu {
    public static final String f = tgj.f("SystemJobScheduler");
    public final Context b;
    public final JobScheduler c;
    public final v3y d;
    public final WorkDatabase e;

    public w3y(Context context, WorkDatabase workDatabase, kt5 kt5Var) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        v3y v3yVar = new v3y(context, kt5Var.c);
        this.b = context;
        this.c = jobScheduler;
        this.d = v3yVar;
        this.e = workDatabase;
    }

    public static void a(JobScheduler jobScheduler, int i) {
        try {
            jobScheduler.cancel(i);
        } catch (Throwable th) {
            tgj.d().c(f, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i)), th);
        }
    }

    public static ArrayList d(Context context, JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
        } catch (Throwable th) {
            tgj.d().c(f, "getAllPendingJobs() is not reliable on this device.", th);
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    public static r830 f(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new r830(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // defpackage.rvu
    public final void b(String str) {
        ArrayList arrayList;
        Context context = this.b;
        JobScheduler jobScheduler = this.c;
        ArrayList<JobInfo> arrayListD = d(context, jobScheduler);
        if (arrayListD == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(2);
            for (JobInfo jobInfo : arrayListD) {
                r830 r830VarF = f(jobInfo);
                if (r830VarF != null && str.equals(r830VarF.a)) {
                    arrayList2.add(Integer.valueOf(jobInfo.getId()));
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a(jobScheduler, ((Integer) it.next()).intValue());
        }
        q3y q3yVarB = this.e.B();
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) q3yVarB.b;
        workDatabase_Impl.b();
        p3y p3yVar = (p3y) q3yVarB.e;
        y0e y0eVarB = p3yVar.b();
        if (str == null) {
            y0eVarB.t(1);
        } else {
            y0eVarB.r0(1, str);
        }
        workDatabase_Impl.c();
        try {
            y0eVarB.c();
            workDatabase_Impl.x();
        } finally {
            workDatabase_Impl.t();
            p3yVar.p(y0eVarB);
        }
    }

    @Override // defpackage.rvu
    public final void c(t930... t930VarArr) {
        int iIntValue;
        WorkDatabase workDatabase = this.e;
        w9g w9gVar = new w9g(workDatabase, (byte) 0);
        for (t930 t930Var : t930VarArr) {
            workDatabase.c();
            try {
                x930 x930VarE = workDatabase.E();
                String str = t930Var.a;
                t930 t930VarM = x930VarE.m(str);
                String str2 = f;
                if (t930VarM == null) {
                    tgj.d().g(str2, "Skipping scheduling " + str + " because it's no longer in the DB");
                    workDatabase.x();
                } else if (t930VarM.b != t830.ENQUEUED) {
                    tgj.d().g(str2, "Skipping scheduling " + str + " because it is no longer enqueued");
                    workDatabase.x();
                } else {
                    r830 r830VarC = ghz.c(t930Var);
                    o3y o3yVarC = workDatabase.B().C(r830VarC);
                    if (o3yVarC != null) {
                        iIntValue = o3yVarC.c;
                    } else {
                        WorkDatabase workDatabase2 = w9gVar.a;
                        pq5 pq5Var = new pq5(w9gVar, (byte) 3);
                        workDatabase2.getClass();
                        Object objW = workDatabase2.w(new de1(pq5Var, (byte) 17));
                        objW.getClass();
                        iIntValue = ((Number) objW).intValue();
                    }
                    if (o3yVarC == null) {
                        workDatabase.B().E(new o3y(r830VarC.a, r830VarC.b, iIntValue));
                    }
                    g(t930Var, iIntValue);
                    workDatabase.x();
                }
                workDatabase.t();
            } catch (Throwable th) {
                workDatabase.t();
                throw th;
            }
        }
    }

    @Override // defpackage.rvu
    public final boolean e() {
        return true;
    }

    public final void g(t930 t930Var, int i) {
        JobScheduler jobScheduler = this.c;
        JobInfo jobInfoA = this.d.a(t930Var, i);
        tgj tgjVarD = tgj.d();
        StringBuilder sb = new StringBuilder("Scheduling work ID ");
        String str = t930Var.a;
        sb.append(str);
        sb.append("Job ID ");
        sb.append(i);
        String string = sb.toString();
        String str2 = f;
        tgjVarD.a(str2, string);
        try {
            if (jobScheduler.schedule(jobInfoA) == 0) {
                tgj.d().g(str2, "Unable to schedule work ID " + str);
                if (t930Var.q && t930Var.r == vco.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    t930Var.q = false;
                    tgj.d().a(str2, "Scheduling a non-expedited job (work ID " + str + ")");
                    g(t930Var, i);
                }
            }
        } catch (IllegalStateException e) {
            ArrayList arrayListD = d(this.b, jobScheduler);
            String str3 = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", Integer.valueOf(arrayListD != null ? arrayListD.size() : 0), Integer.valueOf(this.e.E().i().size()), 20);
            tgj.d().b(str2, str3);
            i1f.n(str3, e);
        } catch (Throwable th) {
            tgj.d().c(str2, "Unable to schedule " + t930Var, th);
        }
    }
}
