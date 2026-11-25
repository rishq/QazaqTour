package defpackage;

import android.text.Layout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f010 {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public dky r;
    public String t;
    public String u;
    public String v;
    public int f = -1;
    public int g = -1;
    public int h = -1;
    public int i = -1;
    public int j = -1;
    public int m = -1;
    public int n = -1;
    public int q = -1;
    public float s = Float.MAX_VALUE;

    public final void a(f010 f010Var) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (f010Var != null) {
            if (!this.c && f010Var.c) {
                this.b = f010Var.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = f010Var.h;
            }
            if (this.i == -1) {
                this.i = f010Var.i;
            }
            if (this.a == null && (str = f010Var.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = f010Var.f;
            }
            if (this.g == -1) {
                this.g = f010Var.g;
            }
            if (this.n == -1) {
                this.n = f010Var.n;
            }
            if (this.o == null && (alignment2 = f010Var.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = f010Var.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = f010Var.q;
            }
            if (this.j == -1) {
                this.j = f010Var.j;
                this.k = f010Var.k;
            }
            if (this.r == null) {
                this.r = f010Var.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = f010Var.s;
            }
            if (this.t == null) {
                this.t = f010Var.t;
            }
            if (this.u == null) {
                this.u = f010Var.u;
            }
            if (this.v == null) {
                this.v = f010Var.v;
            }
            if (!this.e && f010Var.e) {
                this.d = f010Var.d;
                this.e = true;
            }
            if (this.m != -1 || (i = f010Var.m) == -1) {
                return;
            }
            this.m = i;
        }
    }
}
