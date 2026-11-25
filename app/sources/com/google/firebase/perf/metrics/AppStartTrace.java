package com.google.firebase.perf.metrics;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.view.View;
import com.google.firebase.perf.metrics.AppStartTrace;
import com.google.firebase.perf.session.PerfSession;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.util.Timer;
import defpackage.a3d;
import defpackage.ar00;
import defpackage.b71;
import defpackage.d6e;
import defpackage.dp1;
import defpackage.gaz;
import defpackage.ggz;
import defpackage.gxq;
import defpackage.h5o;
import defpackage.j7i;
import defpackage.jaz;
import defpackage.jy9;
import defpackage.k8i;
import defpackage.s41;
import defpackage.var;
import defpackage.ws5;
import defpackage.x4d;
import defpackage.yu2;
import io.ktor.sse.ServerSentEventKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class AppStartTrace implements Application.ActivityLifecycleCallbacks, k8i {
    public static final Timer w = new Timer();
    public static final int x = 60000000;
    public static volatile AppStartTrace y;
    public static ThreadPoolExecutor z;
    public final ar00 c;
    public final ws5 d;
    public final gaz e;
    public Application f;
    public final Timer h;
    public final Timer i;
    public PerfSession r;
    public boolean b = false;
    public boolean g = false;
    public Timer j = null;
    public Timer k = null;
    public Timer l = null;
    public Timer m = null;
    public Timer n = null;
    public Timer o = null;
    public Timer p = null;
    public Timer q = null;
    public boolean s = false;
    public int t = 0;
    public final dp1 u = new dp1(this);
    public boolean v = false;

    public AppStartTrace(ar00 ar00Var, jy9 jy9Var, ws5 ws5Var, ThreadPoolExecutor threadPoolExecutor) {
        Timer timer = null;
        this.c = ar00Var;
        this.d = ws5Var;
        z = threadPoolExecutor;
        gaz gazVarM = jaz.M();
        gazVarM.s("_experiment_app_start_ttid");
        this.e = gazVarM;
        long startElapsedRealtime = Process.getStartElapsedRealtime();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long micros = timeUnit.toMicros(startElapsedRealtime);
        this.h = new Timer((micros - (SystemClock.elapsedRealtimeNanos() / 1000)) + timeUnit.toMicros(System.currentTimeMillis()), micros);
        yu2 yu2Var = (yu2) a3d.c().b(yu2.class);
        if (yu2Var != null) {
            long micros2 = timeUnit.toMicros(yu2Var.b);
            timer = new Timer((micros2 - (SystemClock.elapsedRealtimeNanos() / 1000)) + timeUnit.toMicros(System.currentTimeMillis()), micros2);
        }
        this.i = timer;
    }

    public static boolean c(Application application) {
        ActivityManager activityManager = (ActivityManager) application.getSystemService(ggz.ACTIVITY);
        if (activityManager == null) {
            return true;
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        String packageName = application.getPackageName();
        String strM = d6e.m(packageName, ServerSentEventKt.COLON);
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.importance == 100 && (runningAppProcessInfo.processName.equals(packageName) || runningAppProcessInfo.processName.startsWith(strM))) {
                return true;
            }
        }
        return false;
    }

    public final Timer a() {
        Timer timer = this.i;
        return timer != null ? timer : w;
    }

    public final Timer b() {
        Timer timer = this.h;
        return timer != null ? timer : a();
    }

    public final void d(gaz gazVar) {
        if (this.o == null || this.p == null || this.q == null) {
            return;
        }
        z.execute(new s41(this, gazVar, (byte) 7));
        e();
    }

    public final synchronized void e() {
        if (this.b) {
            var.j.g.c(this);
            this.f.unregisterActivityLifecycleCallbacks(this);
            this.b = false;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityCreated(Activity activity, Bundle bundle) {
        try {
            if (!this.s && this.j == null) {
                this.v = this.v || c(this.f);
                new WeakReference(activity);
                this.j = new Timer();
                if (b().b(this.j) > x) {
                    this.g = true;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (this.s || this.g || !this.d.f()) {
            return;
        }
        activity.findViewById(R.id.content).getViewTreeObserver().removeOnDrawListener(this.u);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [cp1] */
    /* JADX WARN: Type inference failed for: r3v3, types: [cp1] */
    /* JADX WARN: Type inference failed for: r4v4, types: [cp1] */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityResumed(Activity activity) {
        try {
            if (!this.s && !this.g) {
                boolean zF = this.d.f();
                if (zF) {
                    View viewFindViewById = activity.findViewById(R.id.content);
                    viewFindViewById.getViewTreeObserver().addOnDrawListener(this.u);
                    final byte b = 0;
                    x4d.a(viewFindViewById, new Runnable(this) { // from class: cp1
                        public final /* synthetic */ AppStartTrace c;

                        {
                            this.c = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            AppStartTrace appStartTrace = this.c;
                            switch (b2) {
                                case 0:
                                    Timer timer = AppStartTrace.w;
                                    gaz gazVar = appStartTrace.e;
                                    if (appStartTrace.q == null) {
                                        appStartTrace.q = new Timer();
                                        gaz gazVarM = jaz.M();
                                        gazVarM.s("_experiment_onDrawFoQ");
                                        gazVarM.q(appStartTrace.b().b);
                                        gazVarM.r(appStartTrace.b().b(appStartTrace.q));
                                        gazVar.o((jaz) gazVarM.i());
                                        if (appStartTrace.h != null) {
                                            gaz gazVarM2 = jaz.M();
                                            gazVarM2.s("_experiment_procStart_to_classLoad");
                                            gazVarM2.q(appStartTrace.b().b);
                                            gazVarM2.r(appStartTrace.b().b(appStartTrace.a()));
                                            gazVar.o((jaz) gazVarM2.i());
                                        }
                                        String str = appStartTrace.v ? "true" : "false";
                                        gazVar.k();
                                        ((jaz) gazVar.c).L().put("systemDeterminedForeground", str);
                                        gazVar.p(appStartTrace.t, "onDrawCount");
                                        xup xupVarA = appStartTrace.r.a();
                                        gazVar.k();
                                        ((jaz) gazVar.c).y(xupVarA);
                                        appStartTrace.d(gazVar);
                                        break;
                                    }
                                    break;
                                case 1:
                                    Timer timer2 = AppStartTrace.w;
                                    gaz gazVar2 = appStartTrace.e;
                                    if (appStartTrace.o == null) {
                                        appStartTrace.o = new Timer();
                                        gazVar2.q(appStartTrace.b().b);
                                        gazVar2.r(appStartTrace.b().b(appStartTrace.o));
                                        appStartTrace.d(gazVar2);
                                        break;
                                    }
                                    break;
                                case 2:
                                    Timer timer3 = AppStartTrace.w;
                                    gaz gazVar3 = appStartTrace.e;
                                    if (appStartTrace.p == null) {
                                        appStartTrace.p = new Timer();
                                        gaz gazVarM3 = jaz.M();
                                        gazVarM3.s("_experiment_preDrawFoQ");
                                        gazVarM3.q(appStartTrace.b().b);
                                        gazVarM3.r(appStartTrace.b().b(appStartTrace.p));
                                        gazVar3.o((jaz) gazVarM3.i());
                                        appStartTrace.d(gazVar3);
                                        break;
                                    }
                                    break;
                                default:
                                    Timer timer4 = AppStartTrace.w;
                                    gaz gazVarM4 = jaz.M();
                                    gazVarM4.s(b76.APP_START_TRACE_NAME.toString());
                                    gazVarM4.q(appStartTrace.a().b);
                                    gazVarM4.r(appStartTrace.a().b(appStartTrace.l));
                                    ArrayList arrayList = new ArrayList(3);
                                    gaz gazVarM5 = jaz.M();
                                    gazVarM5.s(b76.ON_CREATE_TRACE_NAME.toString());
                                    gazVarM5.q(appStartTrace.a().b);
                                    gazVarM5.r(appStartTrace.a().b(appStartTrace.j));
                                    arrayList.add((jaz) gazVarM5.i());
                                    if (appStartTrace.k != null) {
                                        gaz gazVarM6 = jaz.M();
                                        gazVarM6.s(b76.ON_START_TRACE_NAME.toString());
                                        gazVarM6.q(appStartTrace.j.b);
                                        gazVarM6.r(appStartTrace.j.b(appStartTrace.k));
                                        arrayList.add((jaz) gazVarM6.i());
                                        gaz gazVarM7 = jaz.M();
                                        gazVarM7.s(b76.ON_RESUME_TRACE_NAME.toString());
                                        gazVarM7.q(appStartTrace.k.b);
                                        gazVarM7.r(appStartTrace.k.b(appStartTrace.l));
                                        arrayList.add((jaz) gazVarM7.i());
                                    }
                                    gazVarM4.k();
                                    ((jaz) gazVarM4.c).x(arrayList);
                                    xup xupVarA2 = appStartTrace.r.a();
                                    gazVarM4.k();
                                    ((jaz) gazVarM4.c).y(xupVarA2);
                                    appStartTrace.c.c((jaz) gazVarM4.i(), aq1.FOREGROUND_BACKGROUND);
                                    break;
                            }
                        }
                    });
                    final byte b2 = 1;
                    final byte b3 = 2;
                    gxq.a(viewFindViewById, new Runnable(this) { // from class: cp1
                        public final /* synthetic */ AppStartTrace c;

                        {
                            this.c = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            AppStartTrace appStartTrace = this.c;
                            switch (b4) {
                                case 0:
                                    Timer timer = AppStartTrace.w;
                                    gaz gazVar = appStartTrace.e;
                                    if (appStartTrace.q == null) {
                                        appStartTrace.q = new Timer();
                                        gaz gazVarM = jaz.M();
                                        gazVarM.s("_experiment_onDrawFoQ");
                                        gazVarM.q(appStartTrace.b().b);
                                        gazVarM.r(appStartTrace.b().b(appStartTrace.q));
                                        gazVar.o((jaz) gazVarM.i());
                                        if (appStartTrace.h != null) {
                                            gaz gazVarM2 = jaz.M();
                                            gazVarM2.s("_experiment_procStart_to_classLoad");
                                            gazVarM2.q(appStartTrace.b().b);
                                            gazVarM2.r(appStartTrace.b().b(appStartTrace.a()));
                                            gazVar.o((jaz) gazVarM2.i());
                                        }
                                        String str = appStartTrace.v ? "true" : "false";
                                        gazVar.k();
                                        ((jaz) gazVar.c).L().put("systemDeterminedForeground", str);
                                        gazVar.p(appStartTrace.t, "onDrawCount");
                                        xup xupVarA = appStartTrace.r.a();
                                        gazVar.k();
                                        ((jaz) gazVar.c).y(xupVarA);
                                        appStartTrace.d(gazVar);
                                        break;
                                    }
                                    break;
                                case 1:
                                    Timer timer2 = AppStartTrace.w;
                                    gaz gazVar2 = appStartTrace.e;
                                    if (appStartTrace.o == null) {
                                        appStartTrace.o = new Timer();
                                        gazVar2.q(appStartTrace.b().b);
                                        gazVar2.r(appStartTrace.b().b(appStartTrace.o));
                                        appStartTrace.d(gazVar2);
                                        break;
                                    }
                                    break;
                                case 2:
                                    Timer timer3 = AppStartTrace.w;
                                    gaz gazVar3 = appStartTrace.e;
                                    if (appStartTrace.p == null) {
                                        appStartTrace.p = new Timer();
                                        gaz gazVarM3 = jaz.M();
                                        gazVarM3.s("_experiment_preDrawFoQ");
                                        gazVarM3.q(appStartTrace.b().b);
                                        gazVarM3.r(appStartTrace.b().b(appStartTrace.p));
                                        gazVar3.o((jaz) gazVarM3.i());
                                        appStartTrace.d(gazVar3);
                                        break;
                                    }
                                    break;
                                default:
                                    Timer timer4 = AppStartTrace.w;
                                    gaz gazVarM4 = jaz.M();
                                    gazVarM4.s(b76.APP_START_TRACE_NAME.toString());
                                    gazVarM4.q(appStartTrace.a().b);
                                    gazVarM4.r(appStartTrace.a().b(appStartTrace.l));
                                    ArrayList arrayList = new ArrayList(3);
                                    gaz gazVarM5 = jaz.M();
                                    gazVarM5.s(b76.ON_CREATE_TRACE_NAME.toString());
                                    gazVarM5.q(appStartTrace.a().b);
                                    gazVarM5.r(appStartTrace.a().b(appStartTrace.j));
                                    arrayList.add((jaz) gazVarM5.i());
                                    if (appStartTrace.k != null) {
                                        gaz gazVarM6 = jaz.M();
                                        gazVarM6.s(b76.ON_START_TRACE_NAME.toString());
                                        gazVarM6.q(appStartTrace.j.b);
                                        gazVarM6.r(appStartTrace.j.b(appStartTrace.k));
                                        arrayList.add((jaz) gazVarM6.i());
                                        gaz gazVarM7 = jaz.M();
                                        gazVarM7.s(b76.ON_RESUME_TRACE_NAME.toString());
                                        gazVarM7.q(appStartTrace.k.b);
                                        gazVarM7.r(appStartTrace.k.b(appStartTrace.l));
                                        arrayList.add((jaz) gazVarM7.i());
                                    }
                                    gazVarM4.k();
                                    ((jaz) gazVarM4.c).x(arrayList);
                                    xup xupVarA2 = appStartTrace.r.a();
                                    gazVarM4.k();
                                    ((jaz) gazVarM4.c).y(xupVarA2);
                                    appStartTrace.c.c((jaz) gazVarM4.i(), aq1.FOREGROUND_BACKGROUND);
                                    break;
                            }
                        }
                    }, new Runnable(this) { // from class: cp1
                        public final /* synthetic */ AppStartTrace c;

                        {
                            this.c = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            AppStartTrace appStartTrace = this.c;
                            switch (b4) {
                                case 0:
                                    Timer timer = AppStartTrace.w;
                                    gaz gazVar = appStartTrace.e;
                                    if (appStartTrace.q == null) {
                                        appStartTrace.q = new Timer();
                                        gaz gazVarM = jaz.M();
                                        gazVarM.s("_experiment_onDrawFoQ");
                                        gazVarM.q(appStartTrace.b().b);
                                        gazVarM.r(appStartTrace.b().b(appStartTrace.q));
                                        gazVar.o((jaz) gazVarM.i());
                                        if (appStartTrace.h != null) {
                                            gaz gazVarM2 = jaz.M();
                                            gazVarM2.s("_experiment_procStart_to_classLoad");
                                            gazVarM2.q(appStartTrace.b().b);
                                            gazVarM2.r(appStartTrace.b().b(appStartTrace.a()));
                                            gazVar.o((jaz) gazVarM2.i());
                                        }
                                        String str = appStartTrace.v ? "true" : "false";
                                        gazVar.k();
                                        ((jaz) gazVar.c).L().put("systemDeterminedForeground", str);
                                        gazVar.p(appStartTrace.t, "onDrawCount");
                                        xup xupVarA = appStartTrace.r.a();
                                        gazVar.k();
                                        ((jaz) gazVar.c).y(xupVarA);
                                        appStartTrace.d(gazVar);
                                        break;
                                    }
                                    break;
                                case 1:
                                    Timer timer2 = AppStartTrace.w;
                                    gaz gazVar2 = appStartTrace.e;
                                    if (appStartTrace.o == null) {
                                        appStartTrace.o = new Timer();
                                        gazVar2.q(appStartTrace.b().b);
                                        gazVar2.r(appStartTrace.b().b(appStartTrace.o));
                                        appStartTrace.d(gazVar2);
                                        break;
                                    }
                                    break;
                                case 2:
                                    Timer timer3 = AppStartTrace.w;
                                    gaz gazVar3 = appStartTrace.e;
                                    if (appStartTrace.p == null) {
                                        appStartTrace.p = new Timer();
                                        gaz gazVarM3 = jaz.M();
                                        gazVarM3.s("_experiment_preDrawFoQ");
                                        gazVarM3.q(appStartTrace.b().b);
                                        gazVarM3.r(appStartTrace.b().b(appStartTrace.p));
                                        gazVar3.o((jaz) gazVarM3.i());
                                        appStartTrace.d(gazVar3);
                                        break;
                                    }
                                    break;
                                default:
                                    Timer timer4 = AppStartTrace.w;
                                    gaz gazVarM4 = jaz.M();
                                    gazVarM4.s(b76.APP_START_TRACE_NAME.toString());
                                    gazVarM4.q(appStartTrace.a().b);
                                    gazVarM4.r(appStartTrace.a().b(appStartTrace.l));
                                    ArrayList arrayList = new ArrayList(3);
                                    gaz gazVarM5 = jaz.M();
                                    gazVarM5.s(b76.ON_CREATE_TRACE_NAME.toString());
                                    gazVarM5.q(appStartTrace.a().b);
                                    gazVarM5.r(appStartTrace.a().b(appStartTrace.j));
                                    arrayList.add((jaz) gazVarM5.i());
                                    if (appStartTrace.k != null) {
                                        gaz gazVarM6 = jaz.M();
                                        gazVarM6.s(b76.ON_START_TRACE_NAME.toString());
                                        gazVarM6.q(appStartTrace.j.b);
                                        gazVarM6.r(appStartTrace.j.b(appStartTrace.k));
                                        arrayList.add((jaz) gazVarM6.i());
                                        gaz gazVarM7 = jaz.M();
                                        gazVarM7.s(b76.ON_RESUME_TRACE_NAME.toString());
                                        gazVarM7.q(appStartTrace.k.b);
                                        gazVarM7.r(appStartTrace.k.b(appStartTrace.l));
                                        arrayList.add((jaz) gazVarM7.i());
                                    }
                                    gazVarM4.k();
                                    ((jaz) gazVarM4.c).x(arrayList);
                                    xup xupVarA2 = appStartTrace.r.a();
                                    gazVarM4.k();
                                    ((jaz) gazVarM4.c).y(xupVarA2);
                                    appStartTrace.c.c((jaz) gazVarM4.i(), aq1.FOREGROUND_BACKGROUND);
                                    break;
                            }
                        }
                    });
                }
                if (this.l != null) {
                    return;
                }
                new WeakReference(activity);
                this.l = new Timer();
                this.r = SessionManager.getInstance().perfSession();
                b71.d().a("onResume(): " + activity.getClass().getName() + ": " + a().b(this.l) + " microseconds");
                final byte b4 = 3;
                z.execute(new Runnable(this) { // from class: cp1
                    public final /* synthetic */ AppStartTrace c;

                    {
                        this.c = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        AppStartTrace appStartTrace = this.c;
                        switch (b5) {
                            case 0:
                                Timer timer = AppStartTrace.w;
                                gaz gazVar = appStartTrace.e;
                                if (appStartTrace.q == null) {
                                    appStartTrace.q = new Timer();
                                    gaz gazVarM = jaz.M();
                                    gazVarM.s("_experiment_onDrawFoQ");
                                    gazVarM.q(appStartTrace.b().b);
                                    gazVarM.r(appStartTrace.b().b(appStartTrace.q));
                                    gazVar.o((jaz) gazVarM.i());
                                    if (appStartTrace.h != null) {
                                        gaz gazVarM2 = jaz.M();
                                        gazVarM2.s("_experiment_procStart_to_classLoad");
                                        gazVarM2.q(appStartTrace.b().b);
                                        gazVarM2.r(appStartTrace.b().b(appStartTrace.a()));
                                        gazVar.o((jaz) gazVarM2.i());
                                    }
                                    String str = appStartTrace.v ? "true" : "false";
                                    gazVar.k();
                                    ((jaz) gazVar.c).L().put("systemDeterminedForeground", str);
                                    gazVar.p(appStartTrace.t, "onDrawCount");
                                    xup xupVarA = appStartTrace.r.a();
                                    gazVar.k();
                                    ((jaz) gazVar.c).y(xupVarA);
                                    appStartTrace.d(gazVar);
                                    break;
                                }
                                break;
                            case 1:
                                Timer timer2 = AppStartTrace.w;
                                gaz gazVar2 = appStartTrace.e;
                                if (appStartTrace.o == null) {
                                    appStartTrace.o = new Timer();
                                    gazVar2.q(appStartTrace.b().b);
                                    gazVar2.r(appStartTrace.b().b(appStartTrace.o));
                                    appStartTrace.d(gazVar2);
                                    break;
                                }
                                break;
                            case 2:
                                Timer timer3 = AppStartTrace.w;
                                gaz gazVar3 = appStartTrace.e;
                                if (appStartTrace.p == null) {
                                    appStartTrace.p = new Timer();
                                    gaz gazVarM3 = jaz.M();
                                    gazVarM3.s("_experiment_preDrawFoQ");
                                    gazVarM3.q(appStartTrace.b().b);
                                    gazVarM3.r(appStartTrace.b().b(appStartTrace.p));
                                    gazVar3.o((jaz) gazVarM3.i());
                                    appStartTrace.d(gazVar3);
                                    break;
                                }
                                break;
                            default:
                                Timer timer4 = AppStartTrace.w;
                                gaz gazVarM4 = jaz.M();
                                gazVarM4.s(b76.APP_START_TRACE_NAME.toString());
                                gazVarM4.q(appStartTrace.a().b);
                                gazVarM4.r(appStartTrace.a().b(appStartTrace.l));
                                ArrayList arrayList = new ArrayList(3);
                                gaz gazVarM5 = jaz.M();
                                gazVarM5.s(b76.ON_CREATE_TRACE_NAME.toString());
                                gazVarM5.q(appStartTrace.a().b);
                                gazVarM5.r(appStartTrace.a().b(appStartTrace.j));
                                arrayList.add((jaz) gazVarM5.i());
                                if (appStartTrace.k != null) {
                                    gaz gazVarM6 = jaz.M();
                                    gazVarM6.s(b76.ON_START_TRACE_NAME.toString());
                                    gazVarM6.q(appStartTrace.j.b);
                                    gazVarM6.r(appStartTrace.j.b(appStartTrace.k));
                                    arrayList.add((jaz) gazVarM6.i());
                                    gaz gazVarM7 = jaz.M();
                                    gazVarM7.s(b76.ON_RESUME_TRACE_NAME.toString());
                                    gazVarM7.q(appStartTrace.k.b);
                                    gazVarM7.r(appStartTrace.k.b(appStartTrace.l));
                                    arrayList.add((jaz) gazVarM7.i());
                                }
                                gazVarM4.k();
                                ((jaz) gazVarM4.c).x(arrayList);
                                xup xupVarA2 = appStartTrace.r.a();
                                gazVarM4.k();
                                ((jaz) gazVarM4.c).y(xupVarA2);
                                appStartTrace.c.c((jaz) gazVarM4.i(), aq1.FOREGROUND_BACKGROUND);
                                break;
                        }
                    }
                });
                if (!zF) {
                    e();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityStarted(Activity activity) {
        if (!this.s && this.k == null && !this.g) {
            this.k = new Timer();
        }
    }

    @h5o(j7i.ON_STOP)
    public void onAppEnteredBackground() {
        if (this.s || this.g || this.n != null) {
            return;
        }
        this.n = new Timer();
        gaz gazVarM = jaz.M();
        gazVarM.s("_experiment_firstBackgrounding");
        gazVarM.q(b().b);
        gazVarM.r(b().b(this.n));
        this.e.o((jaz) gazVarM.i());
    }

    @h5o(j7i.ON_START)
    public void onAppEnteredForeground() {
        if (this.s || this.g || this.m != null) {
            return;
        }
        this.m = new Timer();
        gaz gazVarM = jaz.M();
        gazVarM.s("_experiment_firstForegrounding");
        gazVarM.q(b().b);
        gazVarM.r(b().b(this.m));
        this.e.o((jaz) gazVarM.i());
    }

    public static void setLauncherActivityOnCreateTime(String str) {
    }

    public static void setLauncherActivityOnResumeTime(String str) {
    }

    public static void setLauncherActivityOnStartTime(String str) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
