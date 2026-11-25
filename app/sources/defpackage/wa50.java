package defpackage;

import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wa50 implements le50 {
    public final v140 a;
    public final gm50 b;

    public wa50(gm50 gm50Var, ao40 ao40Var, v140 v140Var) {
        this.b = gm50Var;
        this.a = v140Var;
    }

    @Override // defpackage.le50
    public final void a(Object obj) {
        this.b.getClass();
        ul50 ul50Var = ((mu40) obj).zzc;
        if (ul50Var.e) {
            ul50Var.e = false;
        }
        throw jwo.i(obj);
    }

    @Override // defpackage.le50
    public final void b(Object obj, Object obj2) {
        xf50.p(this.b, obj, obj2);
    }

    @Override // defpackage.le50
    public final mu40 c() {
        v140 v140Var = this.a;
        return v140Var instanceof mu40 ? (mu40) ((mu40) v140Var).c(4, null) : ((xs40) ((mu40) v140Var).c(5, null)).b();
    }

    @Override // defpackage.le50
    public final boolean d(Object obj) {
        fbu.u(obj);
        throw null;
    }

    @Override // defpackage.le50
    public final int e(v140 v140Var) {
        this.b.getClass();
        ul50 ul50Var = ((mu40) v140Var).zzc;
        int i = ul50Var.d;
        if (i != -1) {
            return i;
        }
        int iO = 0;
        for (int i2 = 0; i2 < ul50Var.a; i2++) {
            int i3 = ul50Var.b[i2] >>> 3;
            re40 re40Var = (re40) ul50Var.c[i2];
            Logger logger = qh40.e;
            int iK = re40Var.k();
            int iO2 = qh40.o(iK) + iK;
            int iO3 = qh40.o(16);
            int iO4 = qh40.o(i3);
            int iO5 = qh40.o(8);
            iO += qh40.o(24) + iO2 + iO3 + iO4 + iO5 + iO5;
        }
        ul50Var.d = iO;
        return iO;
    }

    @Override // defpackage.le50
    public final void f(Object obj, w030 w030Var) {
        fbu.u(obj);
        throw null;
    }

    @Override // defpackage.le50
    public final boolean g(mu40 mu40Var, mu40 mu40Var2) {
        this.b.getClass();
        return mu40Var.zzc.equals(mu40Var2.zzc);
    }

    @Override // defpackage.le50
    public final int h(mu40 mu40Var) {
        this.b.getClass();
        return mu40Var.zzc.hashCode();
    }
}
