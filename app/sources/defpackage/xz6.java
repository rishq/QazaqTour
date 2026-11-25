package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xz6 {
    public final vie a;
    public final String b;
    public final double c;
    public final h17 d;

    public xz6(vie vieVar, String str, double d, h17 h17Var) {
        this.a = vieVar;
        this.b = str;
        this.c = d;
        this.d = h17Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xz6)) {
            return false;
        }
        xz6 xz6Var = (xz6) obj;
        return this.a.equals(xz6Var.a) && Intrinsics.f(this.b, xz6Var.b) && n3l.g(this.c, xz6Var.c) && this.d.equals(xz6Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.d.hashCode() + jg3.a(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        return "Cue(geoCoordinate=" + this.a + ", navigationDescription=" + this.b + ", distanceFromStart=" + n3l.k(this.c) + ", cueType=" + this.d + ")";
    }
}
