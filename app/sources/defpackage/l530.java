package defpackage;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class l530 extends qpy {
    public final WindowInsetsController a;
    public final Window b;

    public l530(Window window, c6j c6jVar) {
        this(window.getInsetsController(), c6jVar);
        this.b = window;
    }

    @Override // defpackage.qpy
    public final void b() {
        this.a.hide(519);
    }

    @Override // defpackage.qpy
    public boolean c() {
        return k(16, 16);
    }

    @Override // defpackage.qpy
    public boolean d() {
        return k(8192, 8);
    }

    @Override // defpackage.qpy
    public void f(boolean z) {
        Window window = this.b;
        if (window != null) {
            if (!z) {
                l(16);
                return;
            } else {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
                return;
            }
        }
        WindowInsetsController windowInsetsController = this.a;
        if (z) {
            windowInsetsController.setSystemBarsAppearance(16, 16);
        } else {
            windowInsetsController.setSystemBarsAppearance(0, 16);
        }
    }

    @Override // defpackage.qpy
    public void g(boolean z) {
        Window window = this.b;
        if (window != null) {
            if (!z) {
                l(8192);
                return;
            } else {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
                return;
            }
        }
        WindowInsetsController windowInsetsController = this.a;
        if (z) {
            windowInsetsController.setSystemBarsAppearance(8, 8);
        } else {
            windowInsetsController.setSystemBarsAppearance(0, 8);
        }
    }

    @Override // defpackage.qpy
    public void h() {
        Window window = this.b;
        if (window == null) {
            this.a.setSystemBarsBehavior(2);
            return;
        }
        window.getDecorView().setTag(356039078, 2);
        l(2048);
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 4096);
    }

    @Override // defpackage.qpy
    public final void i() {
        this.a.show(519);
    }

    public final boolean k(int i, int i2) {
        Window window = this.b;
        if (window == null) {
            this.a.setSystemBarsAppearance(0, 0);
            if ((this.a.getSystemBarsAppearance() & i2) != 0) {
                return true;
            }
        } else if ((window.getDecorView().getSystemUiVisibility() & i) != 0) {
            return true;
        }
        return false;
    }

    public final void l(int i) {
        View decorView = this.b.getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }

    public l530(WindowInsetsController windowInsetsController, c6j c6jVar) {
        this.a = windowInsetsController;
    }
}
