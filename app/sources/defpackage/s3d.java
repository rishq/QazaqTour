package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.firebase.messaging.FirebaseMessaging;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class s3d {
    public final yhx a;
    public boolean b;
    public rbc c;
    public Boolean d;
    public final /* synthetic */ FirebaseMessaging e;

    public s3d(FirebaseMessaging firebaseMessaging, yhx yhxVar) {
        this.e = firebaseMessaging;
        this.a = yhxVar;
    }

    public final synchronized void a() {
        try {
            if (this.b) {
                return;
            }
            Boolean boolB = b();
            this.d = boolB;
            if (boolB == null) {
                rbc rbcVar = new rbc((byte) 9);
                this.c = rbcVar;
                dxa dxaVar = (dxa) this.a;
                dxaVar.a(dxaVar.c, rbcVar);
            }
            this.b = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final Boolean b() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        a3d a3dVar = this.e.firebaseApp;
        a3dVar.a();
        Context context = a3dVar.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
        if (sharedPreferences.contains("auto_init")) {
            return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }
}
