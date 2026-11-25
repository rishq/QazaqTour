package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ah5 implements Cfor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ah5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.Cfor
    public final Object get() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        byte b = this.a;
        boolean z = true;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                bh5 bh5Var = (bh5) obj2;
                yf5 yf5Var = (yf5) obj;
                sg5 sg5Var = yf5Var.f;
                lxc lxcVar = new lxc();
                HashSet hashSet = new HashSet();
                HashSet hashSet2 = new HashSet();
                HashSet hashSet3 = new HashSet();
                HashSet hashSet4 = new HashSet();
                HashSet hashSet5 = new HashSet();
                Set<p39> set = yf5Var.c;
                Set set2 = yf5Var.g;
                for (p39 p39Var : set) {
                    byte b2 = p39Var.c;
                    byte b3 = p39Var.b;
                    boolean z2 = b2 == 0 ? z : false;
                    ftr ftrVar = p39Var.a;
                    if (z2) {
                        if (b3 == 2) {
                            hashSet4.add(ftrVar);
                        } else {
                            hashSet.add(ftrVar);
                        }
                    } else if (b2 == 2) {
                        hashSet3.add(ftrVar);
                    } else if (b3 == 2) {
                        hashSet5.add(ftrVar);
                    } else {
                        hashSet2.add(ftrVar);
                    }
                    z = true;
                }
                if (!set2.isEmpty()) {
                    hashSet.add(ftr.a(jpr.class));
                }
                lxcVar.a = Collections.unmodifiableSet(hashSet);
                lxcVar.b = Collections.unmodifiableSet(hashSet2);
                lxcVar.c = Collections.unmodifiableSet(hashSet3);
                lxcVar.d = Collections.unmodifiableSet(hashSet4);
                lxcVar.e = Collections.unmodifiableSet(hashSet5);
                lxcVar.f = set2;
                lxcVar.g = bh5Var;
                return sg5Var.j(lxcVar);
            case 1:
                return new z6((Context) obj2, (String) obj);
            default:
                a3d a3dVar = (a3d) obj2;
                String strD = a3dVar.d();
                d78 d78Var = new d78();
                Context contextCreateDeviceProtectedStorageContext = ((Context) obj).createDeviceProtectedStorageContext();
                SharedPreferences sharedPreferences = contextCreateDeviceProtectedStorageContext.getSharedPreferences("com.google.firebase.common.prefs:".concat(strD), 0);
                if (sharedPreferences.contains("firebase_data_collection_default_enabled")) {
                    z = sharedPreferences.getBoolean("firebase_data_collection_default_enabled", true);
                } else {
                    try {
                        PackageManager packageManager = contextCreateDeviceProtectedStorageContext.getPackageManager();
                        if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(contextCreateDeviceProtectedStorageContext.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_data_collection_default_enabled")) {
                            z = applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
                        }
                        break;
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
                d78Var.a = z;
                return d78Var;
        }
    }
}
