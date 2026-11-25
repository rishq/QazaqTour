package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.login.c;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vhj {
    public static final ScheduledExecutorService d = Executors.newSingleThreadScheduledExecutor();
    public final String a;
    public final un8 b;
    public final String c;

    public vhj(Context context, String str) {
        PackageInfo packageInfo;
        str.getClass();
        this.a = str;
        this.b = new un8(context, str);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (packageInfo = packageManager.getPackageInfo("com.facebook.katana", 0)) == null) {
                return;
            }
            this.c = packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public final void a(String str) {
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            Bundle bundleD = uhj.D(str);
            bundleD.putString("2_result", "failure");
            this.b.C(bundleD, "fb_mobile_login_status_complete");
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }

    public final void b(String str, String str2) {
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            Bundle bundleD = uhj.D("");
            bundleD.putString("2_result", c.ERROR.getLoggingValue());
            bundleD.putString("5_error_message", "Unexpected call to logCompleteLogin with null pendingAuthorizationRequest.");
            bundleD.putString("3_method", str2);
            this.b.C(bundleD, str);
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }
}
