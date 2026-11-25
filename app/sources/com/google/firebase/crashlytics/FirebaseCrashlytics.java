package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import defpackage.a3d;
import defpackage.aq6;
import defpackage.d57;
import defpackage.jr6;
import defpackage.k530;
import defpackage.xp6;
import defpackage.yp6;
import defpackage.z21;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseCrashlytics {
    public final aq6 a;

    public FirebaseCrashlytics(aq6 aq6Var) {
        this.a = aq6Var;
    }

    public static FirebaseCrashlytics getInstance() {
        FirebaseCrashlytics firebaseCrashlytics = (FirebaseCrashlytics) a3d.c().b(FirebaseCrashlytics.class);
        if (firebaseCrashlytics != null) {
            return firebaseCrashlytics;
        }
        k530.j("FirebaseCrashlytics component is not present.");
        return null;
    }

    public Task<Boolean> checkForUnsentReports() {
        xp6 xp6Var = this.a.h;
        if (xp6Var.r.compareAndSet(false, true)) {
            return xp6Var.o.a;
        }
        Log.w("FirebaseCrashlytics", "checkForUnsentReports should only be called once per execution.", null);
        return Tasks.d(Boolean.FALSE);
    }

    public void deleteUnsentReports() {
        this.a.h.p.d(Boolean.FALSE);
    }

    public boolean didCrashOnPreviousExecution() {
        return this.a.g;
    }

    public boolean isCrashlyticsCollectionEnabled() {
        return this.a.b.p();
    }

    public void log(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        aq6 aq6Var = this.a;
        ((jr6) aq6Var.p.c).b(new yp6(aq6Var, jCurrentTimeMillis - aq6Var.d, str));
    }

    public void recordException(Throwable th) {
        if (th == null) {
            Log.w("FirebaseCrashlytics", "A null value was passed to recordException. Ignoring.", null);
        } else {
            aq6 aq6Var = this.a;
            ((jr6) aq6Var.p.c).b(new z21(aq6Var, th, (byte) 8));
        }
    }

    public void sendUnsentReports() {
        this.a.h.p.d(Boolean.TRUE);
    }

    public void setCrashlyticsCollectionEnabled(boolean z) {
        this.a.d(Boolean.valueOf(z));
    }

    public void setCustomKey(String str, boolean z) {
        this.a.e(str, Boolean.toString(z));
    }

    public void setCustomKeys(d57 d57Var) {
        throw null;
    }

    public void setUserId(String str) {
        aq6 aq6Var = this.a;
        ((jr6) aq6Var.p.c).b(new z21(aq6Var, str, (byte) 9));
    }

    public void setCrashlyticsCollectionEnabled(Boolean bool) {
        this.a.d(bool);
    }

    public void setCustomKey(String str, double d) {
        this.a.e(str, Double.toString(d));
    }

    public void setCustomKey(String str, float f) {
        this.a.e(str, Float.toString(f));
    }

    public void setCustomKey(String str, int i) {
        this.a.e(str, Integer.toString(i));
    }

    public void setCustomKey(String str, long j) {
        this.a.e(str, Long.toString(j));
    }

    public void setCustomKey(String str, String str2) {
        this.a.e(str, str2);
    }
}
