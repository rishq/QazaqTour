package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.gms.common.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class q560 {
    public static final x860 c = new x860("AgeSignalsService", (byte) 4);
    public final Context a;
    public final mx60 b;

    public q560(Context context) {
        this.a = context;
        x860 x860Var = a170.a;
        try {
            if (context.getPackageManager().getApplicationInfo(a.GOOGLE_PLAY_STORE_PACKAGE, 0).enabled) {
                try {
                    if (a170.a(context.getPackageManager().getPackageInfo(a.GOOGLE_PLAY_STORE_PACKAGE, 64).signatures)) {
                        this.b = new mx60(context, c, nq30.a);
                        return;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    x860Var.e("Play Store package is not found.", new Object[0]);
                }
            } else {
                x860Var.e("Play Store package is disabled.", new Object[0]);
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            x860Var.e("Play Store package is not found.", new Object[0]);
        }
        this.b = null;
    }
}
