package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class ey9 {
    public abstract void a(Window window);

    public void b(f3y f3yVar, f3y f3yVar2, Window window, View view, boolean z, boolean z2) {
        qpy l530Var;
        f3yVar.getClass();
        f3yVar2.getClass();
        window.getClass();
        view.getClass();
        roy.n(window, false);
        window.setStatusBarColor(z ? f3yVar.b : f3yVar.a);
        window.setNavigationBarColor(z2 ? f3yVar2.b : f3yVar2.a);
        c6j c6jVar = new c6j(view);
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            l530Var = new m530(window, c6jVar);
        } else {
            l530Var = i >= 30 ? new l530(window, c6jVar) : new j530(window, c6jVar);
        }
        l530Var.g(!z);
        l530Var.f(!z2);
    }
}
