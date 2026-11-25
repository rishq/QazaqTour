package defpackage;

import android.app.Activity;
import android.graphics.Insets;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowMetrics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mqo implements dne {
    public final cne a;
    public final int b;
    public cne c;

    public mqo(Activity activity) {
        Object fctVar;
        cne cneVar;
        try {
            ect ectVar = gct.c;
            if (Build.VERSION.SDK_INT >= 30) {
                WindowMetrics currentWindowMetrics = activity.getWindowManager().getCurrentWindowMetrics();
                currentWindowMetrics.getClass();
                Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(519);
                insetsIgnoringVisibility.getClass();
                fctVar = new cne((currentWindowMetrics.getBounds().width() - insetsIgnoringVisibility.left) - insetsIgnoringVisibility.right, (currentWindowMetrics.getBounds().height() - insetsIgnoringVisibility.top) - insetsIgnoringVisibility.bottom);
            } else {
                DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
                fctVar = new cne(displayMetrics.widthPixels, displayMetrics.heightPixels);
            }
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB == null) {
            cneVar = (cne) fctVar;
            y.a("OverridableGetCurrentMapViewportContextUseCase", "Activity-based viewport size calculated as " + cneVar);
        } else {
            y.b("OverridableGetCurrentMapViewportContextUseCase", "Problem getting device size metrics", thB);
            cneVar = new cne(0, 0);
        }
        this.a = cneVar;
        this.b = gmk.b((activity.getResources().getDisplayMetrics().xdpi / 160.0f) * 56.0f);
    }
}
