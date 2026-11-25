package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.a3d;
import defpackage.bq6;
import defpackage.e42;
import defpackage.ftr;
import defpackage.ftv;
import defpackage.gy2;
import defpackage.hzg;
import defpackage.i4d;
import defpackage.ic0;
import defpackage.k530;
import defpackage.n3d;
import defpackage.oil;
import defpackage.p39;
import defpackage.p4d;
import defpackage.r4d;
import defpackage.xf5;
import defpackage.yf5;
import defpackage.ze3;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int c = 0;
    public final ftr a = new ftr(gy2.class, ExecutorService.class);
    public final ftr b = new ftr(ze3.class, ExecutorService.class);

    static {
        ftv ftvVar = ftv.CRASHLYTICS;
        r4d r4dVar = r4d.a;
        ftvVar.getClass();
        if (ftvVar == ftv.PERFORMANCE) {
            k530.l("Incompatible versions of Firebase Perf and Firebase Sessions.\nA safe combination would be:\n  firebase-sessions:1.1.0\n  firebase-crashlytics:18.5.0\n  firebase-perf:20.5.0\nFor more information contact Firebase Support.");
            return;
        }
        Map map = r4d.b;
        if (map.containsKey(ftvVar)) {
            Log.d("SessionsDependencies", "Dependency " + ftvVar + " already added.");
            return;
        }
        map.put(ftvVar, new p4d(new oil(true)));
        Log.d("SessionsDependencies", "Dependency to " + ftvVar + " added.");
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        xf5 xf5VarB = yf5.b(FirebaseCrashlytics.class);
        xf5VarB.a = "fire-cls";
        xf5VarB.a(p39.c(a3d.class));
        xf5VarB.a(p39.c(n3d.class));
        xf5VarB.a(new p39(this.a, 1, 0));
        xf5VarB.a(new p39(this.b, 1, 0));
        xf5VarB.a(new p39(0, 2, bq6.class));
        xf5VarB.a(new p39(0, 2, ic0.class));
        xf5VarB.a(new p39(0, 2, i4d.class));
        xf5VarB.f = new e42(this, (byte) 8);
        xf5VarB.c(2);
        return Arrays.asList(xf5VarB.b(), hzg.m("fire-cls", "19.2.1"));
    }
}
