package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i90 implements k90 {
    public final double a;
    public final o90 b;
    public final String c;
    public final x1a d;
    public final uoy e;
    public final cpy f;
    public final cpy g;

    public i90(double d, o90 o90Var, String str, x1a x1aVar, uoy uoyVar, cpy cpyVar, cpy cpyVar2) {
        str.getClass();
        x1aVar.getClass();
        this.a = d;
        this.b = o90Var;
        this.c = str;
        this.d = x1aVar;
        this.e = uoyVar;
        this.f = cpyVar;
        this.g = cpyVar2;
    }

    @Override // defpackage.k90
    public final double a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i90)) {
            return false;
        }
        i90 i90Var = (i90) obj;
        return n3l.g(this.a, i90Var.a) && Intrinsics.f(this.b, i90Var.b) && Intrinsics.f(this.c, i90Var.c) && this.d == i90Var.d && this.e.equals(i90Var.e) && this.f.equals(i90Var.f) && this.g.equals(i90Var.g);
    }

    public final int hashCode() {
        int iHashCode = Double.hashCode(this.a) * 31;
        o90 o90Var = this.b;
        return this.g.hashCode() + rr4.b(this.f, (this.e.hashCode() + ((this.d.hashCode() + fbu.a((iHashCode + (o90Var == null ? 0 : o90Var.hashCode())) * 31, 31, this.c)) * 31)) * 31, 31);
    }

    public final String toString() {
        return "Climb(distanceAlongTrail=" + n3l.k(this.a) + ", status=" + this.b + ", climbId=" + pq4.a(this.c) + ", difficulty=" + this.d + ", listLabel=" + this.e + ", distanceTotal=" + this.f + ", gainTotal=" + this.g + ")";
    }
}
