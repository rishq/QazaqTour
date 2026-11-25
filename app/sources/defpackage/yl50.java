package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yl50 implements om50 {
    public final ApplicationInfo a;
    public final PackageInfo b;
    public final Context c;

    public yl50(ApplicationInfo applicationInfo, PackageInfo packageInfo, Context context) {
        this.a = applicationInfo;
        this.b = packageInfo;
        this.c = context;
    }

    @Override // defpackage.om50
    public final int b() {
        return 29;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0090  */
    @Override // defpackage.om50
    public final lpi g() {
        String strValueOf;
        String str;
        String str2;
        String installingPackageName;
        Context context = this.c;
        String str3 = this.a.packageName;
        String str4 = null;
        PackageInfo packageInfo = this.b;
        Integer numValueOf = packageInfo == null ? null : Integer.valueOf(packageInfo.versionCode);
        String str5 = packageInfo == null ? null : packageInfo.versionName;
        try {
            rp50 rp50Var = m170.l;
            Context context2 = va30.a(context).a;
            strValueOf = String.valueOf(context2.getPackageManager().getApplicationLabel(context2.getPackageManager().getApplicationInfo(str3, 0)));
        } catch (PackageManager.NameNotFoundException unused) {
            strValueOf = null;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            if (((Boolean) qb40.d.c.a(xa40.qc)).booleanValue()) {
                try {
                    InstallSourceInfo installSourceInfo = context.getPackageManager().getInstallSourceInfo(str3);
                    if (installSourceInfo != null) {
                        installingPackageName = installSourceInfo.getInstallingPackageName();
                        try {
                            if (TextUtils.isEmpty(installingPackageName)) {
                                zvz.N("No installing package name found");
                                installingPackageName = null;
                            }
                            try {
                                String initiatingPackageName = installSourceInfo.getInitiatingPackageName();
                                try {
                                    if (TextUtils.isEmpty(initiatingPackageName)) {
                                        zvz.N("No initiating package name found");
                                        str2 = str4;
                                    } else {
                                        str2 = initiatingPackageName;
                                    }
                                } catch (PackageManager.NameNotFoundException e) {
                                    e = e;
                                    str4 = initiatingPackageName;
                                    g470.A.g.h("PackageInfoSignalSource.getInstallSourceInfo", e);
                                }
                            } catch (PackageManager.NameNotFoundException e2) {
                                e = e2;
                            }
                        } catch (PackageManager.NameNotFoundException e3) {
                            e = e3;
                        }
                        str = installingPackageName;
                    } else {
                        str = null;
                        str2 = null;
                    }
                } catch (PackageManager.NameNotFoundException e4) {
                    e = e4;
                    installingPackageName = null;
                }
            } else {
                str = null;
                str2 = null;
            }
        } else {
            str = null;
            str2 = null;
        }
        return ha50.e(new zl50(str3, numValueOf, str5, strValueOf, str, str2));
    }
}
