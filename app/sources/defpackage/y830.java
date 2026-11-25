package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import com.qazaqtour.qazaqtour.app.QazaqTourApplication;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class y830 {
    public static y830 k;
    public static y830 l;
    public static final Object m;
    public final Context a;
    public final kt5 b;
    public final WorkDatabase c;
    public final iey d;
    public final List e;
    public final wbr f;
    public final w9g g;
    public boolean h = false;
    public BroadcastReceiver.PendingResult i;
    public final bfz j;

    static {
        tgj.f("WorkManagerImpl");
        k = null;
        l = null;
        m = new Object();
    }

    public y830(Context context, final kt5 kt5Var, iey ieyVar, final WorkDatabase workDatabase, final List list, wbr wbrVar, bfz bfzVar) {
        Context applicationContext = context.getApplicationContext();
        if (x830.a(applicationContext)) {
            k530.f("Cannot initialize WorkManager in direct boot mode");
            throw null;
        }
        tgj tgjVar = new tgj(4);
        synchronized (tgj.b) {
            tgj.c = tgjVar;
        }
        this.a = applicationContext;
        this.d = ieyVar;
        this.c = workDatabase;
        this.f = wbrVar;
        this.j = bfzVar;
        this.b = kt5Var;
        this.e = list;
        this.g = new w9g(workDatabase, (byte) 1);
        final imv imvVar = ((i930) ieyVar).a;
        String str = bwu.a;
        wbrVar.a(new a0b() { // from class: vvu
            @Override // defpackage.a0b
            public final void a(r830 r830Var, boolean z) {
                imvVar.execute(new iq8(list, r830Var, kt5Var, workDatabase, (byte) 1));
            }
        });
        ieyVar.a(new aud(applicationContext, this));
    }

    public static y830 d(Context context) {
        y830 y830VarD;
        Object obj = m;
        synchronized (obj) {
            try {
                synchronized (obj) {
                    try {
                        y830VarD = k;
                        if (y830VarD == null) {
                            y830VarD = l;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return y830VarD;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (y830VarD == null) {
            Context applicationContext = context.getApplicationContext();
            if (!(applicationContext instanceof QazaqTourApplication)) {
                throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
            }
            e(applicationContext, gn1.J(((QazaqTourApplication) applicationContext).g));
            y830VarD = d(applicationContext);
        }
        return y830VarD;
    }

    public static void e(Context context, kt5 kt5Var) {
        synchronized (m) {
            try {
                y830 y830Var = k;
                if (y830Var != null && l != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (y830Var == null) {
                    Context applicationContext = context.getApplicationContext();
                    y830 y830VarA = l;
                    if (y830VarA == null) {
                        y830VarA = a930.A(applicationContext, kt5Var);
                        l = y830VarA;
                    }
                    k = y830VarA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final k930 a(String str) {
        w64 w64Var = new w64(this, str);
        this.d.a(w64Var);
        return w64Var.b;
    }

    public final void b(o8o o8oVar) {
        List listSingletonList = Collections.singletonList(o8oVar);
        if (listSingletonList.isEmpty()) {
            k530.l("enqueue needs at least one WorkRequest.");
        } else {
            new l830(this, null, v1b.KEEP, listSingletonList, null).a();
        }
    }

    public final k930 c(String str, v1b v1bVar, o8o o8oVar) {
        return new l830(this, str, v1bVar, Collections.singletonList(o8oVar), null).a();
    }

    public final void f() {
        synchronized (m) {
            try {
                this.h = true;
                BroadcastReceiver.PendingResult pendingResult = this.i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        ArrayList arrayListD;
        String str = w3y.f;
        Context context = this.a;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler != null && (arrayListD = w3y.d(context, jobScheduler)) != null && !arrayListD.isEmpty()) {
            Iterator it = arrayListD.iterator();
            while (it.hasNext()) {
                w3y.a(jobScheduler, ((JobInfo) it.next()).getId());
            }
        }
        WorkDatabase workDatabase = this.c;
        x930 x930VarE = workDatabase.E();
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) x930VarE.a;
        workDatabase_Impl.b();
        p3y p3yVar = (p3y) x930VarE.m;
        y0e y0eVarB = p3yVar.b();
        workDatabase_Impl.c();
        try {
            y0eVarB.c();
            workDatabase_Impl.x();
            workDatabase_Impl.t();
            p3yVar.p(y0eVarB);
            bwu.b(this.b, workDatabase, this.e);
        } catch (Throwable th) {
            workDatabase_Impl.t();
            p3yVar.p(y0eVarB);
            throw th;
        }
    }
}
