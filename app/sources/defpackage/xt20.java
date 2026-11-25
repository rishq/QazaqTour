package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xt20 implements zt20 {
    public final String a;
    public final g50 b;
    public final boolean c;
    public final tfg d;
    public final boolean e;

    public xt20(String str, g50 g50Var, boolean z, tfg tfgVar, boolean z2) {
        str.getClass();
        g50Var.getClass();
        this.a = str;
        this.b = g50Var;
        this.c = z;
        this.d = tfgVar;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xt20)) {
            return false;
        }
        xt20 xt20Var = (xt20) obj;
        return Intrinsics.f(this.a, xt20Var.a) && this.b == xt20Var.b && this.c == xt20Var.c && Intrinsics.f(this.d, xt20Var.d) && this.e == xt20Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + fbu.b(jg3.b((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31, this.d.b);
    }

    public final String toString() {
        String strB = d6e.B("Name(value=", this.a, ")");
        StringBuilder sb = new StringBuilder("Header(name=");
        sb.append(strB);
        sb.append(", waypointCategory=");
        sb.append(this.b);
        sb.append(", isPublic=");
        sb.append(this.c);
        sb.append(", overflowMenuItems=");
        sb.append(this.d);
        sb.append(", isCommunityWaypoint=");
        return u.m(")", sb, this.e);
    }
}
