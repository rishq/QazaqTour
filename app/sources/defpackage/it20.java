package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class it20 {
    public final long a;
    public final vie b;
    public final String c;
    public final int d;
    public final boolean e;
    public final g50 f;

    public it20(long j, vie vieVar, String str, int i, boolean z, g50 g50Var) {
        vieVar.getClass();
        str.getClass();
        this.a = j;
        this.b = vieVar;
        this.c = str;
        this.d = i;
        this.e = z;
        this.f = g50Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof it20)) {
            return false;
        }
        it20 it20Var = (it20) obj;
        return d50.b(this.a, it20Var.a) && Intrinsics.f(this.b, it20Var.b) && Intrinsics.f(this.c, it20Var.c) && this.d == it20Var.d && this.e == it20Var.e && this.f == it20Var.f;
    }

    public final int hashCode() {
        int iB = jg3.b(d6e.a(this.d, fbu.a(jwo.a(this.b, Long.hashCode(this.a) * 31, 31), 31, this.c), 31), 31, this.e);
        g50 g50Var = this.f;
        return iB + (g50Var == null ? 0 : g50Var.hashCode());
    }

    public final String toString() {
        String strC = d50.c(this.a);
        StringBuilder sb = new StringBuilder("WaypointMarkerModel(canonicalId=");
        sb.append(strC);
        sb.append(", location=");
        sb.append(this.b);
        sb.append(", name=");
        fbu.s(this.d, this.c, ", order=", ", selected=", sb);
        sb.append(this.e);
        sb.append(", waypointCategory=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
