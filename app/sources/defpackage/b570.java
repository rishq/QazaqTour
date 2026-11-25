package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class b570 {
    public final Context a;
    public int b;
    public byte c = 0;

    public b570(Context context) {
        this.a = context;
    }

    public final synchronized int a() {
        PackageInfo packageInfoC;
        if (this.b == 0) {
            try {
                packageInfoC = va30.a(this.a).c(0, "com.google.android.gms");
            } catch (PackageManager.NameNotFoundException e) {
                Log.w("Metadata", "Failed to find package ".concat(e.toString()));
                packageInfoC = null;
            }
            if (packageInfoC != null) {
                this.b = packageInfoC.versionCode;
            }
        }
        return this.b;
    }

    public final synchronized int b() {
        byte b = this.c;
        if (b != 0) {
            return b;
        }
        Context context = this.a;
        PackageManager packageManager = context.getPackageManager();
        if (va30.a(context).a.getPackageManager().checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("Metadata", "Google Play services missing or without correct permission.");
            return 0;
        }
        Intent intent = new Intent("com.google.iid.TOKEN_REQUEST");
        intent.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
        if (listQueryBroadcastReceivers != null && !listQueryBroadcastReceivers.isEmpty()) {
            this.c = (byte) 2;
            return 2;
        }
        Log.w("Metadata", "Failed to resolve IID implementation package, falling back");
        this.c = (byte) 2;
        return 2;
    }
}
