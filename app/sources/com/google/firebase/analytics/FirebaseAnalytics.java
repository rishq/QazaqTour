package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.tasks.Tasks;
import defpackage.a3d;
import defpackage.bwm;
import defpackage.cn1;
import defpackage.hn50;
import defpackage.je50;
import defpackage.jg50;
import defpackage.m3d;
import defpackage.mh9;
import defpackage.n350;
import defpackage.n3d;
import defpackage.ut60;
import defpackage.v5r;
import defpackage.w470;
import defpackage.wf50;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class FirebaseAnalytics {
    public static volatile FirebaseAnalytics c;
    public final je50 a;
    public v5r b;

    public FirebaseAnalytics(je50 je50Var) {
        cn1.x(je50Var);
        this.a = je50Var;
    }

    public static FirebaseAnalytics getInstance(Context context) {
        if (c == null) {
            synchronized (FirebaseAnalytics.class) {
                try {
                    if (c == null) {
                        c = new FirebaseAnalytics(je50.e(context, null, null, null, null));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    public static ut60 getScionFrontendApiImplementation(Context context, Bundle bundle) {
        je50 je50VarE = je50.e(context, null, null, null, bundle);
        if (je50VarE == null) {
            return null;
        }
        return new n350(je50VarE);
    }

    public final w470 a() {
        v5r v5rVar;
        try {
            synchronized (FirebaseAnalytics.class) {
                try {
                    v5rVar = this.b;
                    if (v5rVar == null) {
                        v5rVar = new v5r(new ArrayBlockingQueue(100));
                        this.b = v5rVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return Tasks.b(v5rVar, new mh9(this, (byte) 8));
        } catch (RuntimeException e) {
            je50 je50Var = this.a;
            je50Var.getClass();
            je50Var.g(new hn50(je50Var, "Failed to schedule task for getAppInstanceId", (Object) null));
            return Tasks.c(e);
        }
    }

    public final void b(String str, String str2) {
        je50 je50Var = this.a;
        je50Var.getClass();
        je50Var.g(new wf50(je50Var, (String) null, str, (Object) str2, false));
    }

    public final String getFirebaseInstanceId() {
        try {
            Object obj = m3d.l;
            return (String) Tasks.a(((m3d) a3d.c().b(n3d.class)).c(), 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            bwm.r(e);
            return null;
        } catch (ExecutionException e2) {
            bwm.r(e2.getCause());
            return null;
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    @Deprecated
    public final void setCurrentScreen(Activity activity, String str, String str2) {
        je50 je50Var = this.a;
        je50Var.getClass();
        je50Var.g(new jg50(je50Var, activity, str, str2));
    }
}
