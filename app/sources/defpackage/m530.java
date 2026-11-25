package defpackage;

import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m530 extends l530 {
    public m530(Window window, c6j c6jVar) {
        super(window, c6jVar);
    }

    @Override // defpackage.l530, defpackage.qpy
    public final boolean c() {
        return (this.a.getSystemBarsAppearance() & 16) != 0;
    }

    @Override // defpackage.l530, defpackage.qpy
    public final boolean d() {
        return (this.a.getSystemBarsAppearance() & 8) != 0;
    }

    @Override // defpackage.l530, defpackage.qpy
    public final void f(boolean z) {
        this.a.setSystemBarsAppearance(z ? 16 : 0, 16);
    }

    @Override // defpackage.l530, defpackage.qpy
    public final void g(boolean z) {
        this.a.setSystemBarsAppearance(z ? 8 : 0, 8);
    }

    @Override // defpackage.l530, defpackage.qpy
    public final void h() {
        this.a.setSystemBarsBehavior(2);
    }

    public m530(WindowInsetsController windowInsetsController, c6j c6jVar) {
        super(windowInsetsController, c6jVar);
    }
}
