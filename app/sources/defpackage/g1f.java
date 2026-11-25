package defpackage;

import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import ch.qos.logback.core.joran.action.Action;
import com.appsflyer.AppsFlyerProperties;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class g1f {
    public final a3d a;
    public final k2l b;
    public final ldu c;
    public final Cfor d;
    public final Cfor e;
    public final n3d f;

    public g1f(a3d a3dVar, k2l k2lVar, Cfor cfor, Cfor cfor2, n3d n3dVar) {
        a3dVar.a();
        ldu lduVar = new ldu(a3dVar.a);
        this.a = a3dVar;
        this.b = k2lVar;
        this.c = lduVar;
        this.d = cfor;
        this.e = cfor2;
        this.f = n3dVar;
    }

    public final Task a(Task task) {
        return task.continueWith(new lz1((byte) 1), new rbc(this));
    }

    public final void b(String str, String str2, Bundle bundle) {
        int i;
        String str3;
        String strEncodeToString;
        boolean zJ;
        xlf xlfVar;
        PackageInfo packageInfoC;
        bundle.putString(Action.SCOPE_ATTRIBUTE, str2);
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        a3d a3dVar = this.a;
        a3dVar.a();
        bundle.putString("gmp_app_id", a3dVar.c.b);
        k2l k2lVar = this.b;
        synchronized (k2lVar) {
            try {
                if (k2lVar.d == 0 && (packageInfoC = k2lVar.c("com.google.android.gms")) != null) {
                    k2lVar.d = packageInfoC.versionCode;
                }
                i = k2lVar.d;
            } catch (Throwable th) {
                throw th;
            }
        }
        bundle.putString("gmsv", Integer.toString(i));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.b.a());
        k2l k2lVar2 = this.b;
        synchronized (k2lVar2) {
            try {
                if (k2lVar2.c == null) {
                    k2lVar2.e();
                }
                str3 = k2lVar2.c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        bundle.putString("app_ver_name", str3);
        a3d a3dVar2 = this.a;
        a3dVar2.a();
        try {
            strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(a3dVar2.b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            strEncodeToString = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", strEncodeToString);
        try {
            String str4 = ((rt2) Tasks.await(((m3d) this.f).d())).a;
            if (TextUtils.isEmpty(str4)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", str4);
            }
        } catch (InterruptedException e) {
            e = e;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        } catch (ExecutionException e2) {
            e = e2;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString(AppsFlyerProperties.APP_ID, (String) Tasks.await(((m3d) this.f).c()));
        bundle.putString("cliv", "fcm-24.1.0");
        ylf ylfVar = (ylf) this.e.get();
        js8 js8Var = (js8) this.d.get();
        if (ylfVar == null || js8Var == null) {
            return;
        }
        hn8 hn8Var = (hn8) ylfVar;
        synchronized (hn8Var) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            z6 z6Var = (z6) hn8Var.a.get();
            synchronized (z6Var) {
                zJ = z6Var.j(jCurrentTimeMillis);
            }
            if (zJ) {
                synchronized (z6Var) {
                    String strE = z6Var.e(System.currentTimeMillis());
                    z6Var.a.edit().putString("last-used-date", strE).commit();
                    z6Var.i(strE);
                }
                xlfVar = xlf.GLOBAL;
            } else {
                xlfVar = xlf.NONE;
            }
        }
        if (xlfVar != xlf.NONE) {
            bundle.putString("Firebase-Client-Log-Type", Integer.toString(xlfVar.getCode()));
            bundle.putString("Firebase-Client", js8Var.a());
        }
    }

    public final Task c(String str, String str2, Bundle bundle) {
        int i;
        try {
            b(str, str2, bundle);
            ldu lduVar = this.c;
            og9 og9Var = og9.d;
            b570 b570Var = lduVar.c;
            if (b570Var.a() < 12000000) {
                return b570Var.b() != 0 ? lduVar.a(bundle).continueWithTask(og9Var, new m330(lduVar, bundle, (byte) 27)) : Tasks.c(new IOException("MISSING_INSTANCEID_SERVICE"));
            }
            b470 b470VarA = b470.a(lduVar.b);
            synchronized (b470VarA) {
                i = b470VarA.a;
                b470VarA.a = i + 1;
            }
            return b470VarA.b(new z070(i, 1, bundle, (byte) 1)).continueWith(og9Var, jy9.K);
        } catch (InterruptedException | ExecutionException e) {
            return Tasks.c(e);
        }
    }
}
