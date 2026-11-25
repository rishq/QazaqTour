package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jf7 implements kf7 {
    public final int a;
    public final hf7 b;
    public final int c;
    public final vie d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public jf7(int i, hf7 hf7Var, int i2, vie vieVar, boolean z, boolean z2, boolean z3, boolean z4) {
        hf7Var.getClass();
        vieVar.getClass();
        this.a = i;
        this.b = hf7Var;
        this.c = i2;
        this.d = vieVar;
        this.e = z;
        this.f = z2;
        this.g = z3;
        this.h = z4;
    }

    @Override // defpackage.kf7
    public final tfg b() {
        if (this.c == 1) {
            return isg.G(new hd7(isg.H(sc7.a, xc7.a)));
        }
        int i = if7.a[this.b.ordinal()];
        dd7 dd7Var = null;
        if (i == 1) {
            if (this.f) {
                dd7Var = wc7.a;
            } else if (this.h) {
                dd7Var = cd7.a;
            }
            return isg.G(new hd7(isg.c0(w52.v(new dd7[]{yc7.a, uc7.a, tc7.a, sc7.a, dd7Var, xc7.a}))));
        }
        if (i == 2) {
            if (this.e) {
                dd7Var = vc7.a;
            } else if (this.g) {
                dd7Var = bd7.a;
            }
            return isg.G(new hd7(isg.c0(w52.v(new dd7[]{yc7.a, uc7.a, tc7.a, sc7.a, dd7Var, xc7.a}))));
        }
        if (i == 3) {
            return this.a == 0 ? isg.G(new hd7(isg.H(yc7.a, zc7.a, sc7.a, xc7.a))) : isg.G(new hd7(isg.H(sc7.a, xc7.a)));
        }
        if (i == 4) {
            return isg.G(new hd7(isg.H(yc7.a, ad7.a, sc7.a, xc7.a)));
        }
        k530.a();
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jf7)) {
            return false;
        }
        jf7 jf7Var = (jf7) obj;
        return this.a == jf7Var.a && this.b == jf7Var.b && this.c == jf7Var.c && Intrinsics.f(this.d, jf7Var.d) && this.e == jf7Var.e && this.f == jf7Var.f && this.g == jf7Var.g && this.h == jf7Var.h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + jg3.b(jg3.b(jg3.b(jwo.a(this.d, d6e.a(this.c, (this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31, 31), 31), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RouteHandleMenuViewState(index=");
        sb.append(this.a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", handlesCount=");
        sb.append(this.c);
        sb.append(", coordinate=");
        sb.append(this.d);
        sb.append(", canLinkToNext=");
        cy3.r(", canLinkToPrevious=", ", isLinkedToNext=", sb, this.e, this.f);
        return rr4.m(", isLinkedToPrevious=", ")", sb, this.g, this.h);
    }
}
