package defpackage;

import android.view.View;
import android.view.Window;
import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j530 extends qpy {
    public final Window a;
    public final c6j b;

    public j530(Window window, c6j c6jVar) {
        this.a = window;
        this.b = c6jVar;
    }

    @Override // defpackage.qpy
    public final void b() {
        for (int i = 1; i <= 512; i <<= 1) {
            if ((519 & i) != 0) {
                if (i == 1) {
                    k(4);
                } else if (i == 2) {
                    k(2);
                } else if (i == 8) {
                    ((c6j) this.b.c).v();
                }
            }
        }
    }

    @Override // defpackage.qpy
    public final boolean c() {
        return (this.a.getDecorView().getSystemUiVisibility() & 16) != 0;
    }

    @Override // defpackage.qpy
    public final boolean d() {
        return (this.a.getDecorView().getSystemUiVisibility() & 8192) != 0;
    }

    @Override // defpackage.qpy
    public final void f(boolean z) {
        if (!z) {
            l(16);
            return;
        }
        Window window = this.a;
        window.clearFlags(134217728);
        window.addFlags(Level.ALL_INT);
        k(16);
    }

    @Override // defpackage.qpy
    public final void g(boolean z) {
        if (!z) {
            l(8192);
            return;
        }
        Window window = this.a;
        window.clearFlags(67108864);
        window.addFlags(Level.ALL_INT);
        k(8192);
    }

    @Override // defpackage.qpy
    public final void h() {
        this.a.getDecorView().setTag(356039078, 2);
        l(2048);
        k(4096);
    }

    @Override // defpackage.qpy
    public final void i() {
        for (int i = 1; i <= 512; i <<= 1) {
            if ((519 & i) != 0) {
                if (i == 1) {
                    l(4);
                    this.a.clearFlags(1024);
                } else if (i == 2) {
                    l(2);
                } else if (i == 8) {
                    ((c6j) this.b.c).G();
                }
            }
        }
    }

    public final void k(int i) {
        View decorView = this.a.getDecorView();
        decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
    }

    public final void l(int i) {
        View decorView = this.a.getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }
}
