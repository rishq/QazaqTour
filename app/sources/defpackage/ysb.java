package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ysb {
    public final k60 a;
    public final s60 b;
    public final y60 c;
    public final c900 d;
    public final i70 e;
    public final vie f;
    public final double g;
    public final z70 h;
    public final h80 i;
    public final double j;

    public ysb(k60 k60Var, s60 s60Var, y60 y60Var, c900 c900Var, i70 i70Var, vie vieVar, double d, z70 z70Var, h80 h80Var, double d2) {
        c900Var.getClass();
        i70Var.getClass();
        h80Var.getClass();
        this.a = k60Var;
        this.b = s60Var;
        this.c = y60Var;
        this.d = c900Var;
        this.e = i70Var;
        this.f = vieVar;
        this.g = d;
        this.h = z70Var;
        this.i = h80Var;
        this.j = d2;
    }

    public final y60 a() {
        return this.c;
    }

    public final i70 b() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ysb) {
            ysb ysbVar = (ysb) obj;
            return Intrinsics.f(this.a, ysbVar.a) && Intrinsics.f(this.b, ysbVar.b) && Intrinsics.f(this.c, ysbVar.c) && Intrinsics.f(this.d, ysbVar.d) && Intrinsics.f(this.e, ysbVar.e) && Intrinsics.f(this.f, ysbVar.f) && Double.compare(this.g, ysbVar.g) == 0 && Intrinsics.f(this.h, ysbVar.h) && Intrinsics.f(this.i, ysbVar.i) && Double.compare(this.j, ysbVar.j) == 0;
        }
        return false;
    }

    public final int hashCode() {
        k60 k60Var = this.a;
        int iHashCode = (this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + ((k60Var == null ? 0 : k60Var.hashCode()) * 31)) * 31)) * 31)) * 31)) * 31;
        vie vieVar = this.f;
        return Double.hashCode(this.j) + ((this.i.hashCode() + ((this.h.hashCode() + jg3.a(this.g, (iHashCode + (vieVar != null ? vieVar.hashCode() : 0)) * 31, 31)) * 961)) * 31);
    }

    public final String toString() {
        return "ExploreSearchTrail(area=" + this.a + ", basicInfo=" + this.b + ", identity=" + this.c + ", legacyGeoStats=" + this.d + ", location=" + this.e + ", clusterCoordinates=" + this.f + ", popularity=" + this.g + ", trailAspectCounts=" + this.h + ", trailAttributes=null, trailActivityDifficulty=" + this.i + ", trailActivityRating=" + u.h("ActivityRating(rating=", this.j, ")") + ")";
    }

    public /* synthetic */ ysb(k60 k60Var, s60 s60Var, y60 y60Var, c900 c900Var, i70 i70Var, vie vieVar, double d, z70 z70Var, h80 h80Var, double d2, int i) {
        this(k60Var, s60Var, y60Var, c900Var, i70Var, vieVar, d, z70Var, h80Var, d2);
    }
}
