package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class clf {
    public static final /* synthetic */ clf a = new clf();
    public static final String b;

    static {
        b = Build.VERSION.SDK_INT >= 34 ? "android.health.connect.action.HEALTH_HOME_SETTINGS" : "androidx.health.ACTION_HEALTH_CONNECT_SETTINGS";
    }

    public static String a() {
        return b;
    }

    public static int b(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 34) {
            return 3;
        }
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
            packageInfo.getClass();
            if (!packageInfo.applicationInfo.enabled) {
                return 2;
            }
            if (str.equals("com.google.android.apps.healthdata") && packageInfo.getLongVersionCode() < 68623) {
                return 2;
            }
            Intent intent = new Intent();
            intent.setPackage(str);
            intent.setAction("androidx.health.ACTION_BIND_HEALTH_DATA_SERVICE");
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
            listQueryIntentServices.getClass();
            return !listQueryIntentServices.isEmpty() ? 3 : 2;
        } catch (PackageManager.NameNotFoundException unused) {
            return 2;
        }
    }

    public static /* synthetic */ int c(clf clfVar, Context context) {
        clfVar.getClass();
        return b(context, "com.google.android.apps.healthdata");
    }
}
