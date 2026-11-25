package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lf20 {
    public final g0r a;
    public final boolean b;
    public final boolean c;
    public final String d;
    public final int e;
    public final int f;
    public final String g;

    public lf20(g0r g0rVar, Context context) throws PackageManager.NameNotFoundException {
        g0rVar.getClass();
        this.a = g0rVar;
        this.g = rr4.f();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        int i = g0rVar.a.getInt("APP_VERSION_CODE", -1);
        this.e = i;
        int i2 = packageInfo.versionCode;
        this.f = i2;
        String str = packageInfo.versionName;
        this.d = str == null ? "UNKNOWN" : str;
        boolean z = i == -1;
        this.b = z;
        boolean z2 = i < i2;
        this.c = z2;
        y.e("VersionManager", i2 + " - previously " + i + " - " + z + " - " + z2);
    }
}
