package defpackage;

import android.text.Layout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gy30 {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public cy30 r;
    public String t;
    public String u;
    public int f = -1;
    public int g = -1;
    public int h = -1;
    public int i = -1;
    public int j = -1;
    public int m = -1;
    public int n = -1;
    public int q = -1;
    public float s = Float.MAX_VALUE;

    public final void a(gy30 gy30Var) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (gy30Var != null) {
            if (!this.c && gy30Var.c) {
                this.b = gy30Var.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = gy30Var.h;
            }
            if (this.i == -1) {
                this.i = gy30Var.i;
            }
            if (this.a == null && (str = gy30Var.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = gy30Var.f;
            }
            if (this.g == -1) {
                this.g = gy30Var.g;
            }
            if (this.n == -1) {
                this.n = gy30Var.n;
            }
            if (this.o == null && (alignment2 = gy30Var.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = gy30Var.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = gy30Var.q;
            }
            if (this.j == -1) {
                this.j = gy30Var.j;
                this.k = gy30Var.k;
            }
            if (this.r == null) {
                this.r = gy30Var.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = gy30Var.s;
            }
            if (this.t == null) {
                this.t = gy30Var.t;
            }
            if (this.u == null) {
                this.u = gy30Var.u;
            }
            if (!this.e && gy30Var.e) {
                this.d = gy30Var.d;
                this.e = true;
            }
            if (this.m != -1 || (i = gy30Var.m) == -1) {
                return;
            }
            this.m = i;
        }
    }
}
