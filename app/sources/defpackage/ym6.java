package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.view.WindowManager;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ym6 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ n640 c;

    public /* synthetic */ ym6(n640 n640Var, byte b) {
        this.b = b;
        this.c = n640Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        n640 n640Var = this.c;
        switch (b) {
            case 0:
                return new kbo(n640Var.y());
            case 1:
                return ((Context) n640Var.c).getFilesDir();
            case 2:
                return ((Context) n640Var.c).getCacheDir();
            case 3:
                return (ConnectivityManager) iaj.b0((Context) n640Var.c, "connectivity");
            case 4:
                return (ActivityManager) iaj.b0((Context) n640Var.c, ggz.ACTIVITY);
            case 5:
                return n640Var.y();
            case 6:
                return n640Var.y();
            default:
                return (WindowManager) iaj.b0((Context) n640Var.c, "window");
        }
    }
}
