package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j90 implements k90 {
    public final double a;
    public final o90 b;
    public final long c;
    public final apy d;
    public final apy e;
    public final boolean f;
    public final x8g g;

    public j90(double d, o90 o90Var, long j, apy apyVar, apy apyVar2, boolean z, x8g x8gVar) {
        this.a = d;
        this.b = o90Var;
        this.c = j;
        this.d = apyVar;
        this.e = apyVar2;
        this.f = z;
        this.g = x8gVar;
    }

    @Override // defpackage.k90
    public final double a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j90)) {
            return false;
        }
        j90 j90Var = (j90) obj;
        return n3l.g(this.a, j90Var.a) && Intrinsics.f(this.b, j90Var.b) && ulq.b(this.c, j90Var.c) && this.d.equals(j90Var.d) && this.e.equals(j90Var.e) && this.f == j90Var.f && this.g.equals(j90Var.g);
    }

    public final int hashCode() {
        int iHashCode = Double.hashCode(this.a) * 31;
        o90 o90Var = this.b;
        return this.g.hashCode() + jg3.b(cy3.b(cy3.b(u.b((iHashCode + (o90Var == null ? 0 : o90Var.hashCode())) * 31, 31, this.c), 31, this.d.a), 31, this.e.a), 31, this.f);
    }

    public final String toString() {
        return "Poi(distanceAlongTrail=" + n3l.k(this.a) + ", status=" + this.b + ", id=" + ulq.c(this.c) + ", name=" + this.d + ", type=" + this.e + ", hasPhoto=" + this.f + ", fallbackIconSource=" + this.g + ")";
    }
}
