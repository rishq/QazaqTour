package defpackage;

import android.os.Build;
import android.view.View;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dog extends bi4 implements Runnable, x3o, View.OnAttachStateChangeListener {
    public final p530 e;
    public boolean f;
    public boolean g;
    public i530 h;

    public dog(p530 p530Var) {
        super(!p530Var.u ? 1 : 0);
        this.e = p530Var;
    }

    @Override // defpackage.x3o
    public final i530 K(i530 i530Var, View view) {
        this.h = i530Var;
        p530 p530Var = this.e;
        fc20 fc20Var = p530Var.s;
        f530 f530Var = i530Var.a;
        fc20Var.f(bty.c(f530Var.i(8)));
        if (this.f) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.g) {
            p530Var.t.f(bty.c(f530Var.i(8)));
            p530.b(p530Var, i530Var);
        }
        return p530Var.u ? i530.b : i530Var;
    }

    @Override // defpackage.bi4
    public final void f(o430 o430Var) {
        this.f = false;
        this.g = false;
        i530 i530Var = this.h;
        if (o430Var.a.b() > 0 && i530Var != null) {
            f530 f530Var = i530Var.a;
            p530 p530Var = this.e;
            p530Var.t.f(bty.c(f530Var.i(8)));
            p530Var.s.f(bty.c(f530Var.i(8)));
            p530.b(p530Var, i530Var);
        }
        this.h = null;
    }

    @Override // defpackage.bi4
    public final void g(o430 o430Var) {
        this.f = true;
        this.g = true;
    }

    @Override // defpackage.bi4
    public final i530 h(i530 i530Var, List list) {
        p530 p530Var = this.e;
        p530.b(p530Var, i530Var);
        return p530Var.u ? i530.b : i530Var;
    }

    @Override // defpackage.bi4
    public final z930 i(o430 o430Var, z930 z930Var) {
        this.f = false;
        return z930Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f) {
            this.f = false;
            this.g = false;
            i530 i530Var = this.h;
            if (i530Var != null) {
                p530 p530Var = this.e;
                p530Var.t.f(bty.c(i530Var.a.i(8)));
                p530.b(p530Var, i530Var);
                this.h = null;
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
