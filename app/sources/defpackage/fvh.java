package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fvh {
    public final bvh a;
    public boolean b;
    public boolean c;
    public boolean e;
    public boolean f;
    public boolean g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public int l;
    public boolean m;
    public boolean n;
    public int o;
    public jkj q;
    public xuh d = xuh.Idle;
    public final lok p = new lok(this);

    public fvh(bvh bvhVar) {
        this.a = bvhVar;
    }

    public final w4n a() {
        return (w4n) this.a.G.e;
    }

    public final void b() {
        xuh xuhVar = this.a.H.d;
        if (xuhVar == xuh.LayingOut || xuhVar == xuh.LookaheadLayingOut) {
            if (this.p.A0()) {
                f(true);
            } else {
                e(true);
            }
        }
        if (xuhVar == xuh.LookaheadLayingOut) {
            jkj jkjVar = this.q;
            if (jkjVar == null || !jkjVar.y0()) {
                g(true);
            } else {
                h(true);
            }
        }
    }

    public final void c(int i) {
        int i2 = this.l;
        this.l = i;
        if ((i2 == 0) != (i == 0)) {
            bvh bvhVarW = this.a.w();
            fvh fvhVar = bvhVarW != null ? bvhVarW.H : null;
            if (fvhVar != null) {
                int i3 = fvhVar.l;
                if (i == 0) {
                    fvhVar.c(i3 - 1);
                } else {
                    fvhVar.c(i3 + 1);
                }
            }
        }
    }

    public final void d(int i) {
        int i2 = this.o;
        this.o = i;
        if ((i2 == 0) != (i == 0)) {
            bvh bvhVarW = this.a.w();
            fvh fvhVar = bvhVarW != null ? bvhVarW.H : null;
            if (fvhVar != null) {
                int i3 = fvhVar.o;
                if (i == 0) {
                    fvhVar.d(i3 - 1);
                } else {
                    fvhVar.d(i3 + 1);
                }
            }
        }
    }

    public final void e(boolean z) {
        if (this.k != z) {
            this.k = z;
            if (z && !this.j) {
                c(this.l + 1);
            } else {
                if (z || this.j) {
                    return;
                }
                c(this.l - 1);
            }
        }
    }

    public final void f(boolean z) {
        if (this.j != z) {
            this.j = z;
            if (z && !this.k) {
                c(this.l + 1);
            } else {
                if (z || this.k) {
                    return;
                }
                c(this.l - 1);
            }
        }
    }

    public final void g(boolean z) {
        if (this.n != z) {
            this.n = z;
            if (z && !this.m) {
                d(this.o + 1);
            } else {
                if (z || this.m) {
                    return;
                }
                d(this.o - 1);
            }
        }
    }

    public final void h(boolean z) {
        if (this.m != z) {
            this.m = z;
            if (z && !this.n) {
                d(this.o + 1);
            } else {
                if (z || this.n) {
                    return;
                }
                d(this.o - 1);
            }
        }
    }

    public final void i() {
        bvh bvhVarW;
        boolean zJ1 = this.p.j1();
        bvh bvhVar = this.a;
        if (zJ1 && (bvhVarW = bvhVar.w()) != null) {
            bvh.X(bvhVarW, false, 7);
        }
        jkj jkjVar = this.q;
        if (jkjVar == null || !jkjVar.d1()) {
            return;
        }
        if (j740.K(bvhVar)) {
            bvh bvhVarW2 = bvhVar.w();
            if (bvhVarW2 != null) {
                bvh.X(bvhVarW2, false, 7);
                return;
            }
            return;
        }
        bvh bvhVarW3 = bvhVar.w();
        if (bvhVarW3 != null) {
            bvh.V(bvhVarW3, false, 7);
        }
    }
}
