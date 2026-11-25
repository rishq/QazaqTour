package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class id2 {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final pc2 g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;

    public id2(hd2 hd2Var) {
        this.a = hd2Var.a;
        this.b = hd2Var.b;
        this.c = hd2Var.c;
        this.d = hd2Var.d;
        this.e = hd2Var.e;
        this.f = hd2Var.f;
        this.g = hd2Var.g;
        this.h = hd2Var.h;
        this.i = hd2Var.i;
        this.j = hd2Var.j;
        this.k = hd2Var.k;
    }

    public final hd2 a() {
        hd2 hd2Var = new hd2();
        hd2Var.a = this.a;
        hd2Var.b = this.b;
        hd2Var.c = this.c;
        hd2Var.d = this.d;
        hd2Var.e = this.e;
        hd2Var.f = this.f;
        hd2Var.g = this.g;
        hd2Var.h = this.h;
        hd2Var.i = this.i;
        hd2Var.j = this.j;
        hd2Var.k = this.k;
        return hd2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || id2.class != obj.getClass()) {
            return false;
        }
        id2 id2Var = (id2) obj;
        return this.a == id2Var.a && this.b == id2Var.b && this.c == id2Var.c && this.d == id2Var.d && this.e == id2Var.e && this.f == id2Var.f && this.h == id2Var.h && this.i == id2Var.i && this.j == id2Var.j && this.k == id2Var.k && this.g.equals(id2Var.g);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Boolean.valueOf(this.d), Boolean.valueOf(this.e), Integer.valueOf(this.f), this.g, Integer.valueOf(this.h), Integer.valueOf(this.i), Boolean.valueOf(this.k), Boolean.valueOf(this.j));
    }
}
