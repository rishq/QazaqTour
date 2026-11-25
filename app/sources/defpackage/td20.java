package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class td20 extends rd20 {
    public final String b;
    public final List c;
    public final int d;
    public final yl3 e;
    public final float f;
    public final yl3 g;
    public final float h;
    public final float i;
    public final int j;
    public final int k;
    public final float l;
    public final float m;
    public final float n;
    public final float o;

    public td20(String str, List list, int i, yl3 yl3Var, float f, yl3 yl3Var2, float f2, float f3, int i2, int i3, float f4, float f5, float f6, float f7) {
        this.b = str;
        this.c = list;
        this.d = i;
        this.e = yl3Var;
        this.f = f;
        this.g = yl3Var2;
        this.h = f2;
        this.i = f3;
        this.j = i2;
        this.k = i3;
        this.l = f4;
        this.m = f5;
        this.n = f6;
        this.o = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || td20.class != obj.getClass()) {
            return false;
        }
        td20 td20Var = (td20) obj;
        return this.b.equals(td20Var.b) && Intrinsics.f(this.e, td20Var.e) && this.f == td20Var.f && Intrinsics.f(this.g, td20Var.g) && this.h == td20Var.h && this.i == td20Var.i && this.j == td20Var.j && this.k == td20Var.k && this.l == td20Var.l && this.m == td20Var.m && this.n == td20Var.n && this.o == td20Var.o && this.d == td20Var.d && Intrinsics.f(this.c, td20Var.c);
    }

    public final int hashCode() {
        int iB = fbu.b(this.b.hashCode() * 31, 31, this.c);
        yl3 yl3Var = this.e;
        int iB2 = h18.b((iB + (yl3Var != null ? yl3Var.hashCode() : 0)) * 31, this.f, 31);
        yl3 yl3Var2 = this.g;
        return Integer.hashCode(this.d) + h18.b(h18.b(h18.b(h18.b(d6e.a(this.k, d6e.a(this.j, h18.b(h18.b((iB2 + (yl3Var2 != null ? yl3Var2.hashCode() : 0)) * 31, this.h, 31), this.i, 31), 31), 31), this.l, 31), this.m, 31), this.n, 31), this.o, 31);
    }
}
