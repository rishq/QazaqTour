package com.qazaqtour.qazaqtour.track.service;

import android.app.ActivityManager;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import defpackage.b8j;
import defpackage.b9m;
import defpackage.b9s;
import defpackage.bhs;
import defpackage.c9j;
import defpackage.cez;
import defpackage.dez;
import defpackage.ea;
import defpackage.ect;
import defpackage.euw;
import defpackage.fct;
import defpackage.g0r;
import defpackage.gct;
import defpackage.ggz;
import defpackage.i0o;
import defpackage.io6;
import defpackage.j61;
import defpackage.ln1;
import defpackage.luv;
import defpackage.mum;
import defpackage.myh;
import defpackage.p4m;
import defpackage.p8i;
import defpackage.pcz;
import defpackage.pfj;
import defpackage.qaj;
import defpackage.qim;
import defpackage.sd10;
import defpackage.sey;
import defpackage.sjk;
import defpackage.t28;
import defpackage.tfj;
import defpackage.u28;
import defpackage.ugs;
import defpackage.ut3;
import defpackage.v2y;
import defpackage.vbh;
import defpackage.w8i;
import defpackage.xzn;
import defpackage.y1x;
import defpackage.yif;
import defpackage.zt9;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class TrackRecorderService extends w8i implements ugs {
    public static boolean t;
    public i0o c;
    public final v2y d = myh.b(new cez(this, 1));
    public final v2y e = myh.b(new cez(this, 2));
    public g0r f;
    public zt9 g;
    public qim h;
    public t28 i;
    public u28 j;
    public yif k;
    public sd10 l;
    public tfj m;
    public qaj n;
    public euw o;
    public mum p;
    public xzn q;
    public pcz r;
    public io6 s;

    public final tfj a() {
        tfj tfjVar = this.m;
        if (tfjVar != null) {
            return tfjVar;
        }
        Intrinsics.l("logWriter");
        throw null;
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        context.getClass();
        super.attachBaseContext(b8j.b(context));
    }

    public final void b(int i, String str) {
        a().l("TrackRecorderService", "TrackRecorderService onTrimMemory", sjk.e(new Pair("trim_memory_level", String.valueOf(i)), new Pair("trim_memory_level_name", str), new Pair("is_foreground", String.valueOf(i < 20))), luv.b(pfj.a));
    }

    public final void c() {
        Object fctVar;
        tfj.i(a(), "TrackRecorderService", "Putting service into foreground", null, 12);
        try {
            ect ectVar = gct.c;
            bhs bhsVar = (bhs) this.d.getValue();
            Notification notificationBuild = bhsVar.h;
            if (notificationBuild == null) {
                notificationBuild = bhsVar.a(dez.n).build();
                bhsVar.h = notificationBuild;
            }
            tfj.i(a(), "TrackRecorderService", "Successfully bound to recording notification", null, 12);
            int i = Build.VERSION.SDK_INT;
            if (i < 29) {
                startForeground(1, notificationBuild);
            } else if (i >= 34) {
                j61.w0(this, notificationBuild);
            } else if (i >= 29) {
                j61.v0(this, notificationBuild);
            } else {
                startForeground(1, notificationBuild);
            }
            tfj.i(a(), "TrackRecorderService", "startForeground called", null, 12);
            fctVar = Unit.a;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            tfj.h(a(), "TrackRecorderService", "No notification available to put service into foreground with", thB, null, null, 24);
        }
    }

    @Override // defpackage.w8i, android.app.Service
    public final IBinder onBind(Intent intent) {
        intent.getClass();
        qaj qajVar = this.n;
        if (qajVar != null) {
            return qajVar.s;
        }
        Intrinsics.l("locationProvider");
        throw null;
    }

    @Override // defpackage.w8i, android.app.Service
    public final void onCreate() {
        ut3.x0(this);
        super.onCreate();
        tfj.i(a(), "TrackRecorderService", "TrackRecorderService onCreate", null, 12);
        io6 io6Var = this.s;
        if (io6Var == null) {
            Intrinsics.l("defaultDispatcher");
            throw null;
        }
        zt9 zt9Var = this.g;
        if (zt9Var == null) {
            Intrinsics.l("recorderStateUseCase");
            throw null;
        }
        qim qimVar = this.h;
        if (qimVar == null) {
            Intrinsics.l("navigatorOffTrackState");
            throw null;
        }
        yif yifVar = this.k;
        if (yifVar == null) {
            Intrinsics.l("hasAccessToFeature");
            throw null;
        }
        g0r g0rVar = this.f;
        if (g0rVar == null) {
            Intrinsics.l("preferencesManager");
            throw null;
        }
        mum mumVar = this.p;
        if (mumVar == null) {
            Intrinsics.l("navigatorWrongTurnAlertPreference");
            throw null;
        }
        xzn xznVar = this.q;
        if (xznVar == null) {
            Intrinsics.l("offRouteWearRelay");
            throw null;
        }
        i0o i0oVar = new i0o(this, io6Var, zt9Var, qimVar, yifVar, mumVar, g0rVar, xznVar, new cez(this, (byte) 0));
        this.c = i0oVar;
        c9j c9jVar = this.b;
        ((p8i) c9jVar.c).a(i0oVar);
        p8i p8iVar = (p8i) c9jVar.c;
        sd10 sd10Var = this.l;
        if (sd10Var != null) {
            p8iVar.a(sd10Var);
        } else {
            Intrinsics.l("upcomingPoiNotificationLifecycleObserver");
            throw null;
        }
    }

    @Override // defpackage.w8i, android.app.Service
    public final void onDestroy() {
        tfj.i(a(), "TrackRecorderService", "onDestroy", null, 12);
        v2y v2yVar = this.d;
        ((bhs) v2yVar.getValue()).b();
        tfj.c(((bhs) v2yVar.getValue()).d.a(), "RecordingNotificationViewController", "destroy", null, 12);
        b9s b9sVar = (b9s) this.e.getValue();
        y1x y1xVar = b9sVar.n;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        b9sVar.n = null;
        ((p4m) b9sVar.m.getValue()).a();
        tfj.b(a(), "TrackRecorderService", "shutdownLocationVendors", null, 12);
        t = false;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            stopForeground(1);
        } else {
            stopForeground(1);
        }
        tfj.i(a(), "TrackRecorderService", "stopForeground called", null, 12);
        Object systemService = getSystemService(ggz.ACTIVITY);
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        if (activityManager != null) {
            activityManager.getMemoryInfo(memoryInfo);
        }
        tfj tfjVarA = a();
        StringBuilder sb = new StringBuilder("MEMORY INFO: [");
        if (i >= 34) {
            sb.append("advertised: " + memoryInfo.advertisedMem + ", ");
        }
        sb.append("available: " + memoryInfo.availMem + ", ");
        sb.append("total: " + memoryInfo.totalMem + ", ");
        sb.append("low: " + memoryInfo.lowMemory + ", ");
        sb.append("]");
        Unit unit = Unit.a;
        tfj.i(tfjVarA, "TrackRecorderService", sb.toString(), null, 12);
        super.onDestroy();
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public final void onLowMemory() {
        tfj.i(a(), "TrackRecorderService", "TrackRecorderService onLowMemory", null, 12);
        super.onLowMemory();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        b9m b9mVar;
        Object fctVar;
        b9m b9mVar2;
        Continuation continuation = null;
        byte b = 12;
        tfj.i(a(), "TrackRecorderService", "TrackRecorderService onStartCommand", null, 12);
        if (intent != null) {
            b9mVar = b9m.values()[intent.getIntExtra("Key_Start_Command_Location", b9m.values()[0].ordinal())];
        } else {
            b9mVar = null;
        }
        if (b9mVar == b9m.TrackRecorderServiceAutoResume) {
            tfj.i(a(), "TrackRecorderService", "Started from auto-resume", null, 12);
            return 1;
        }
        try {
            ect ectVar = gct.c;
            tfj.i(a(), "TrackRecorderService", "Starting normally", null, 12);
            if (!t) {
                t = true;
            }
            if (intent != null) {
                b9mVar2 = b9m.values()[intent.getIntExtra("Key_Start_Command_Location", b9m.values()[0].ordinal())];
            } else {
                b9mVar2 = null;
            }
            ln1.f0(vbh.B((p8i) this.b.c), null, null, new sey(this, b9mVar2, continuation, b), 3);
            ((bhs) this.d.getValue()).c(intent);
            i0o i0oVar = this.c;
            if (i0oVar != null) {
                i0oVar.a(intent);
            }
            b9s b9sVar = (b9s) this.e.getValue();
            y1x y1xVar = b9sVar.n;
            if (y1xVar != null) {
                y1xVar.a(null);
            }
            b9sVar.n = ln1.f0(b9sVar.a, null, null, new ea(b9sVar, continuation, (byte) 19), 3);
            c();
            fctVar = 1;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB == null) {
            return ((Number) fctVar).intValue();
        }
        tfj.k(a(), "TrackRecorderService", "Error starting TrackRecorderService - Command " + intent, thB, null, null, 24);
        return 3;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        if (i >= 20) {
            b(i, "TRIM_MEMORY_UI_HIDDEN");
        }
        if (i >= 40) {
            b(i, "TRIM_MEMORY_BACKGROUND");
        }
        super.onTrimMemory(i);
    }
}
