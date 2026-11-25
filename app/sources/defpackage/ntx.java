package defpackage;

import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ntx extends bt8 {
    public final ww3 o;
    public final tw3 p;
    public bt8 q;
    public ttx r;

    public ntx(Size size, int i) {
        super(size, i);
        tw3 tw3Var = new tw3();
        tw3Var.c = new k8t();
        ww3 ww3Var = new ww3(tw3Var);
        tw3Var.b = ww3Var;
        tw3Var.a = cy3.class;
        try {
            this.p = tw3Var;
            tw3Var.a = "SettableFuture hashCode: " + hashCode();
        } catch (Exception e) {
            ww3Var.a(e);
        }
        this.o = ww3Var;
    }

    @Override // defpackage.bt8
    public final void a() {
        super.a();
        egj.b0(new jtx(this, (byte) 2));
    }

    @Override // defpackage.bt8
    public final lpi f() {
        return this.o;
    }

    public final boolean g(bt8 bt8Var, Runnable runnable) {
        boolean z;
        Size size = this.h;
        egj.R();
        bt8Var.getClass();
        int i = bt8Var.i;
        Size size2 = bt8Var.h;
        bt8 bt8Var2 = this.q;
        if (bt8Var2 == bt8Var) {
            return false;
        }
        oo3.D("A different provider has been set. To change the provider, call SurfaceEdge#invalidate before calling SurfaceEdge#setProvider", bt8Var2 == null);
        oo3.w("The provider's size(" + size + ") must match the parent(" + size2 + ")", size.equals(size2));
        int i2 = this.i;
        oo3.w(fbu.e(i2, i, "The provider's format(", ") must match the parent(", ")"), i2 == i);
        synchronized (this.a) {
            z = this.c;
        }
        oo3.D("The parent is closed. Call SurfaceEdge#invalidate() before setting a new provider.", !z);
        this.q = bt8Var;
        k4q.V(bt8Var.c(), this.p);
        bt8Var.d();
        k4q.U(this.e).k(new ltx(bt8Var, (byte) 1), pg9.b());
        k4q.U(bt8Var.g).k(runnable, doj.D());
        return true;
    }
}
