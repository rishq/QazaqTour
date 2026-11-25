package defpackage;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Build;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class p440 {
    public static final String[] e = {"android:establish_vpn_service", "android:establish_vpn_manager"};
    public long a;
    public long b;
    public long c;
    public boolean d;

    public static p440 a(Context context, Executor executor) {
        String[] strArr = e;
        p440 p440Var = new p440();
        p440Var.a = 0L;
        p440Var.b = 0L;
        p440Var.c = -1L;
        p440Var.d = false;
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                ((AppOpsManager) context.getSystemService("appops")).startWatchingActive(strArr, executor, new o440(p440Var));
            } catch (IllegalArgumentException | NoSuchMethodError unused) {
            }
        }
        return p440Var;
    }
}
