package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qz9 {
    public final ps4 a;
    public int b;
    public int c;
    public int d;
    public int e;

    public qz9(vf1 vf1Var, long j) {
        String str = vf1Var.c;
        ps4 ps4Var = new ps4();
        ps4Var.d = str;
        ps4Var.b = -1;
        ps4Var.c = -1;
        this.a = ps4Var;
        this.b = tny.f(j);
        this.c = tny.e(j);
        this.d = -1;
        this.e = -1;
        int iF = tny.f(j);
        int iE = tny.e(j);
        if (iF < 0 || iF > str.length()) {
            bwm.j(str.length(), fbu.o(iF, "start (", ") offset is outside of text region "));
            throw null;
        }
        if (iE < 0 || iE > str.length()) {
            bwm.j(str.length(), fbu.o(iE, "end (", ") offset is outside of text region "));
            throw null;
        }
        if (iF <= iE) {
            return;
        }
        k530.l(d6e.l("Do not set reversed range: ", iF, iE, " > "));
        throw null;
    }

    public final void a(int i, int i2) {
        long jA = uny.a(i, i2);
        this.a.m(i, i2, "");
        long jS = z0v.S(uny.a(this.b, this.c), jA);
        h(tny.f(jS));
        g(tny.e(jS));
        int i3 = this.d;
        if (i3 != -1) {
            long jS2 = z0v.S(uny.a(i3, this.e), jA);
            if (tny.c(jS2)) {
                this.d = -1;
                this.e = -1;
            } else {
                this.d = tny.f(jS2);
                this.e = tny.e(jS2);
            }
        }
    }

    public final char b(int i) {
        ps4 ps4Var = this.a;
        sce sceVar = (sce) ps4Var.e;
        if (sceVar == null) {
            return ((String) ps4Var.d).charAt(i);
        }
        if (i < ps4Var.b) {
            return ((String) ps4Var.d).charAt(i);
        }
        int iD = sceVar.b - sceVar.d();
        int i2 = ps4Var.b;
        if (i >= iD + i2) {
            return ((String) ps4Var.d).charAt(i - ((iD - ps4Var.c) + i2));
        }
        int i3 = i - i2;
        int i4 = sceVar.c;
        char[] cArr = (char[]) sceVar.e;
        return i3 < i4 ? cArr[i3] : cArr[(i3 - i4) + sceVar.d];
    }

    public final tny c() {
        int i = this.d;
        if (i != -1) {
            return new tny(uny.a(i, this.e));
        }
        return null;
    }

    public final void d(int i, int i2, String str) {
        ps4 ps4Var = this.a;
        if (i < 0 || i > ps4Var.j()) {
            bwm.j(ps4Var.j(), fbu.o(i, "start (", ") offset is outside of text region "));
            return;
        }
        if (i2 < 0 || i2 > ps4Var.j()) {
            bwm.j(ps4Var.j(), fbu.o(i2, "end (", ") offset is outside of text region "));
        } else {
            if (i > i2) {
                k530.l(d6e.l("Do not set reversed range: ", i, i2, " > "));
                return;
            }
            ps4Var.m(i, i2, str);
            h(str.length() + i);
            g(str.length() + i);
            this.d = -1;
            this.e = -1;
        }
    }

    public final void e(int i, int i2) {
        ps4 ps4Var = this.a;
        if (i < 0 || i > ps4Var.j()) {
            bwm.j(ps4Var.j(), fbu.o(i, "start (", ") offset is outside of text region "));
        } else if (i2 < 0 || i2 > ps4Var.j()) {
            bwm.j(ps4Var.j(), fbu.o(i2, "end (", ") offset is outside of text region "));
        } else if (i >= i2) {
            k530.l(d6e.l("Do not set reversed or empty range: ", i, i2, " > "));
        } else {
            this.d = i;
            this.e = i2;
        }
    }

    public final void f(int i, int i2) {
        ps4 ps4Var = this.a;
        if (i < 0 || i > ps4Var.j()) {
            bwm.j(ps4Var.j(), fbu.o(i, "start (", ") offset is outside of text region "));
        } else if (i2 < 0 || i2 > ps4Var.j()) {
            bwm.j(ps4Var.j(), fbu.o(i2, "end (", ") offset is outside of text region "));
        } else if (i > i2) {
            k530.l(d6e.l("Do not set reversed range: ", i, i2, " > "));
        } else {
            h(i);
            g(i2);
        }
    }

    public final void g(int i) {
        if (!(i >= 0)) {
            hmg.a("Cannot set selectionEnd to a negative value: " + i);
        }
        this.c = i;
    }

    public final void h(int i) {
        if (!(i >= 0)) {
            hmg.a("Cannot set selectionStart to a negative value: " + i);
        }
        this.b = i;
    }

    public final String toString() {
        return this.a.toString();
    }
}
