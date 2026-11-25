package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h110 {
    public final k03 a;
    public final boolean b;
    public final boolean c;

    public h110(k03 k03Var, boolean z, boolean z2) {
        this.a = k03Var;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h110)) {
            return false;
        }
        h110 h110Var = (h110) obj;
        return Intrinsics.f(this.a, h110Var.a) && this.b == h110Var.b && this.c == h110Var.c;
    }

    public final int hashCode() {
        k03 k03Var = this.a;
        return Boolean.hashCode(this.c) + jg3.b((k03Var == null ? 0 : k03Var.hashCode()) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BannerTransition(nextKey=");
        sb.append(this.a);
        sb.append(", unexpected=");
        sb.append(this.b);
        sb.append(", routeChanged=");
        return u.m(")", sb, this.c);
    }
}
