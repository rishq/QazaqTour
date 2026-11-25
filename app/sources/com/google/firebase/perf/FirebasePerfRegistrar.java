package com.google.firebase.perf;

import android.app.Application;
import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.perf.metrics.AppStartTrace;
import com.google.firebase.perf.session.SessionManager;
import defpackage.a3d;
import defpackage.a4d;
import defpackage.ar00;
import defpackage.b4d;
import defpackage.c4d;
import defpackage.czs;
import defpackage.d4d;
import defpackage.fa10;
import defpackage.ftr;
import defpackage.gn8;
import defpackage.hzg;
import defpackage.il9;
import defpackage.jy9;
import defpackage.kp1;
import defpackage.m930;
import defpackage.n3d;
import defpackage.ng5;
import defpackage.p39;
import defpackage.pny;
import defpackage.rbc;
import defpackage.sq00;
import defpackage.v31;
import defpackage.v3d;
import defpackage.var;
import defpackage.ws5;
import defpackage.xf5;
import defpackage.yf5;
import defpackage.yu2;
import defpackage.z3d;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class FirebasePerfRegistrar implements ComponentRegistrar {
    private static final String EARLY_LIBRARY_NAME = "fire-perf-early";
    private static final String LIBRARY_NAME = "fire-perf";

    /* JADX INFO: Access modifiers changed from: private */
    public static v3d lambda$getComponents$0(ftr ftrVar, ng5 ng5Var) {
        AppStartTrace appStartTrace;
        a3d a3dVar = (a3d) ng5Var.get(a3d.class);
        yu2 yu2Var = (yu2) ng5Var.e(yu2.class).get();
        Executor executor = (Executor) ng5Var.c(ftrVar);
        v3d v3dVar = new v3d();
        a3dVar.a();
        Context context = a3dVar.a;
        ws5 ws5VarE = ws5.e();
        ws5VarE.getClass();
        ws5.d.a = pny.c(context);
        ws5VarE.c.c(context);
        kp1 kp1VarA = kp1.a();
        synchronized (kp1VarA) {
            if (!kp1VarA.p) {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext instanceof Application) {
                    ((Application) applicationContext).registerActivityLifecycleCallbacks(kp1VarA);
                    kp1VarA.p = true;
                }
            }
        }
        a4d a4dVar = new a4d();
        synchronized (kp1VarA.h) {
            kp1VarA.h.add(a4dVar);
        }
        if (yu2Var != null) {
            if (AppStartTrace.y != null) {
                appStartTrace = AppStartTrace.y;
            } else {
                ar00 ar00Var = ar00.t;
                jy9 jy9Var = new jy9((byte) 29);
                if (AppStartTrace.y == null) {
                    synchronized (AppStartTrace.class) {
                        try {
                            if (AppStartTrace.y == null) {
                                AppStartTrace.y = new AppStartTrace(ar00Var, jy9Var, ws5.e(), new ThreadPoolExecutor(0, 1, 10 + ((long) AppStartTrace.x), TimeUnit.SECONDS, new LinkedBlockingQueue()));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                appStartTrace = AppStartTrace.y;
            }
            synchronized (appStartTrace) {
                if (!appStartTrace.b) {
                    var.j.g.a(appStartTrace);
                    Context applicationContext2 = context.getApplicationContext();
                    if (applicationContext2 instanceof Application) {
                        ((Application) applicationContext2).registerActivityLifecycleCallbacks(appStartTrace);
                        appStartTrace.v = appStartTrace.v || AppStartTrace.c((Application) applicationContext2);
                        appStartTrace.b = true;
                        appStartTrace.f = (Application) applicationContext2;
                    }
                }
            }
            executor.execute(new v31(appStartTrace, (byte) 2));
        }
        SessionManager.getInstance().initializeGaugeCollection();
        return v3dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static z3d providesFirebasePerformance(ng5 ng5Var) {
        ng5Var.get(v3d.class);
        m930 m930Var = new m930((a3d) ng5Var.get(a3d.class), (n3d) ng5Var.get(n3d.class), ng5Var.e(czs.class), ng5Var.e(sq00.class));
        byte b = 0;
        byte b2 = 2;
        byte b3 = 1;
        return (z3d) il9.b(new d4d(new c4d(m930Var, b), new c4d(m930Var, b2), new c4d(m930Var, b3), new c4d(m930Var, (byte) 3), new b4d(m930Var, b3), new b4d(m930Var, b), new b4d(m930Var, b2))).get();
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<yf5> getComponents() {
        ftr ftrVar = new ftr(fa10.class, Executor.class);
        xf5 xf5VarB = yf5.b(z3d.class);
        xf5VarB.a = LIBRARY_NAME;
        xf5VarB.a(p39.c(a3d.class));
        xf5VarB.a(new p39(1, 1, czs.class));
        xf5VarB.a(p39.c(n3d.class));
        xf5VarB.a(new p39(1, 1, sq00.class));
        xf5VarB.a(p39.c(v3d.class));
        xf5VarB.f = new rbc((byte) 10);
        yf5 yf5VarB = xf5VarB.b();
        xf5 xf5VarB2 = yf5.b(v3d.class);
        xf5VarB2.a = EARLY_LIBRARY_NAME;
        xf5VarB2.a(p39.c(a3d.class));
        xf5VarB2.a(p39.a(yu2.class));
        xf5VarB2.a(new p39(ftrVar, 1, 0));
        xf5VarB2.c(2);
        xf5VarB2.f = new gn8(ftrVar, (byte) 2);
        return Arrays.asList(yf5VarB, xf5VarB2.b(), hzg.m(LIBRARY_NAME, "21.0.2"));
    }
}
