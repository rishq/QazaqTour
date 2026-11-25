package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rj7 {
    public final ag7 a;
    public final zf7 b;
    public final qj7 c;
    public final int d;
    public final boolean e;
    public final double f;
    public final String g;
    public final String h;
    public final String i;
    public final boolean j;

    public rj7(ag7 ag7Var, yf7 yf7Var, int i, boolean z, double d, String str, String str2, String str3, int i2) {
        this((i2 & 1) != 0 ? ag7.f : ag7Var, (i2 & 2) != 0 ? xf7.a : yf7Var, ij7.a, (i2 & 8) != 0 ? 390 : i, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? 0.0d : d, (i2 & 64) != 0 ? "" : str, (i2 & 128) != 0 ? "" : str2, (i2 & 256) != 0 ? "" : str3, false);
    }

    public static rj7 a(rj7 rj7Var, ag7 ag7Var, yf7 yf7Var, qj7 qj7Var, int i, boolean z, boolean z2, int i2) {
        if ((i2 & 1) != 0) {
            ag7Var = rj7Var.a;
        }
        ag7 ag7Var2 = ag7Var;
        zf7 zf7Var = (i2 & 2) != 0 ? rj7Var.b : yf7Var;
        qj7 qj7Var2 = (i2 & 4) != 0 ? rj7Var.c : qj7Var;
        int i3 = (i2 & 8) != 0 ? rj7Var.d : i;
        boolean z3 = (i2 & 16) != 0 ? rj7Var.e : z;
        double d = rj7Var.f;
        String str = rj7Var.g;
        String str2 = rj7Var.h;
        String str3 = rj7Var.i;
        boolean z4 = (i2 & 512) != 0 ? rj7Var.j : z2;
        rj7Var.getClass();
        ag7Var2.getClass();
        zf7Var.getClass();
        qj7Var2.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new rj7(ag7Var2, zf7Var, qj7Var2, i3, z3, d, str, str2, str3, z4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rj7)) {
            return false;
        }
        rj7 rj7Var = (rj7) obj;
        return Intrinsics.f(this.a, rj7Var.a) && Intrinsics.f(this.b, rj7Var.b) && Intrinsics.f(this.c, rj7Var.c) && this.d == rj7Var.d && this.e == rj7Var.e && Double.compare(this.f, rj7Var.f) == 0 && Intrinsics.f(this.g, rj7Var.g) && Intrinsics.f(this.h, rj7Var.h) && Intrinsics.f(this.i, rj7Var.i) && this.j == rj7Var.j;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.j) + fbu.a(fbu.a(fbu.a(jg3.a(this.f, jg3.b(d6e.a(this.d, (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31), 31, this.e), 31), 31, this.g), 31, this.h), 31, this.i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomRouteEditorSheetContentViewState(headerViewState=");
        sb.append(this.a);
        sb.append(", elevationGraphViewState=");
        sb.append(this.b);
        sb.append(", customRouteContentScreen=");
        sb.append(this.c);
        sb.append(", sheetMidExpandedHeight=");
        sb.append(this.d);
        sb.append(", saveAvailable=");
        sb.append(this.e);
        sb.append(", length=");
        sb.append(this.f);
        rr4.B(sb, ", routeLocation=", this.g, ", locationPolyline=", this.h);
        sb.append(", elevationPolyline=");
        sb.append(this.i);
        sb.append(", isLoading=");
        sb.append(this.j);
        sb.append(")");
        return sb.toString();
    }

    public rj7(ag7 ag7Var, zf7 zf7Var, qj7 qj7Var, int i, boolean z, double d, String str, String str2, String str3, boolean z2) {
        ag7Var.getClass();
        zf7Var.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = ag7Var;
        this.b = zf7Var;
        this.c = qj7Var;
        this.d = i;
        this.e = z;
        this.f = d;
        this.g = str;
        this.h = str2;
        this.i = str3;
        this.j = z2;
    }
}
