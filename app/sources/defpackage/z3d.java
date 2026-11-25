package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.SessionManager;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class z3d {
    public static final b71 b = b71.d();
    public final ConcurrentHashMap a = new ConcurrentHashMap();

    public z3d(a3d a3dVar, Cfor cfor, n3d n3dVar, Cfor cfor2, RemoteConfigManager remoteConfigManager, ws5 ws5Var, SessionManager sessionManager) {
        Bundle bundle;
        if (a3dVar == null) {
            new hfg(new Bundle());
            return;
        }
        t3d t3dVar = a3dVar.c;
        ar00 ar00Var = ar00.t;
        ar00Var.e = a3dVar;
        a3dVar.a();
        ar00Var.q = t3dVar.g;
        ar00Var.g = n3dVar;
        ar00Var.h = cfor2;
        ar00Var.j.execute(new zq00(ar00Var, (byte) 1));
        a3dVar.a();
        Context context = a3dVar.a;
        try {
            bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        } catch (PackageManager.NameNotFoundException | NullPointerException e) {
            Log.d("isEnabled", "No perf enable meta data found " + e.getMessage());
            bundle = null;
        }
        hfg hfgVar = bundle != null ? new hfg(bundle) : new hfg();
        remoteConfigManager.setFirebaseRemoteConfigProvider(cfor);
        ws5Var.b = hfgVar;
        ws5.d.a = pny.c(context);
        ws5Var.c.c(context);
        sessionManager.setApplicationContext(context);
        Boolean boolG = ws5Var.g();
        b71 b71Var = b;
        if (b71Var.a) {
            if (boolG != null ? boolG.booleanValue() : a3d.c().h()) {
                a3dVar.a();
                String strConcat = "Firebase Performance Monitoring is successfully initialized! In a minute, visit the Firebase console to view your data: ".concat(bb20.T(t3dVar.g, context.getPackageName()).concat("/trends?utm_source=perf-android-sdk&utm_medium=android-ide"));
                if (b71Var.a) {
                    Log.i("FirebasePerformance", strConcat);
                }
            }
        }
    }

    public static z3d a() {
        return (z3d) a3d.c().b(z3d.class);
    }

    public final void b(String str, String str2) {
        boolean z;
        ConcurrentHashMap concurrentHashMap = this.a;
        try {
            str = str.trim();
            str2 = str2.trim();
            if (str == null || str2 == null) {
                throw new IllegalArgumentException("Attribute must not have null key or value.");
            }
            if (!concurrentHashMap.containsKey(str) && concurrentHashMap.size() >= 5) {
                Locale locale = Locale.US;
                throw new IllegalArgumentException("Exceeds max limit of number of attributes - 5");
            }
            uup.b(str, str2);
            z = true;
            if (z) {
                concurrentHashMap.put(str, str2);
            }
        } catch (Exception e) {
            b.c("Can not set attribute %s with value %s (%s)", str, str2, e.getMessage());
            z = false;
        }
    }
}
