package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class n530 {
    public final qpy a;

    public n530(Window window, View view) {
        c6j c6jVar = new c6j(view);
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            this.a = new m530(window, c6jVar);
        } else if (i >= 30) {
            this.a = new l530(window, c6jVar);
        } else {
            this.a = new j530(window, c6jVar);
        }
    }

    public final void a(boolean z) {
        this.a.f(z);
    }

    public final void b(boolean z) {
        this.a.g(z);
    }

    public n530(WindowInsetsController windowInsetsController) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new m530(windowInsetsController, new c6j(windowInsetsController));
        } else {
            this.a = new l530(windowInsetsController, new c6j(windowInsetsController));
        }
    }
}
