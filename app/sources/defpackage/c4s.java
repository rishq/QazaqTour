package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class c4s {
    public final y60 a;
    public final apy b;
    public final apy c;
    public final apy d;
    public final bpy e;
    public final uoy f;
    public final cpy g;
    public final sf9 h;
    public final String i;
    public final boolean j;

    public c4s(y60 y60Var, apy apyVar, apy apyVar2, apy apyVar3, bpy bpyVar, uoy uoyVar, uoy uoyVar2, sf9 sf9Var, String str, boolean z) {
        sf9Var.getClass();
        this.a = y60Var;
        this.b = apyVar;
        this.c = apyVar2;
        this.d = apyVar3;
        this.e = bpyVar;
        this.f = uoyVar;
        this.g = uoyVar2;
        this.h = sf9Var;
        this.i = str;
        this.j = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c4s)) {
            return false;
        }
        c4s c4sVar = (c4s) obj;
        return this.a.equals(c4sVar.a) && this.b.equals(c4sVar.b) && this.c.equals(c4sVar.c) && this.d.equals(c4sVar.d) && this.e.equals(c4sVar.e) && this.f.equals(c4sVar.f) && Intrinsics.f(this.g, c4sVar.g) && this.h == c4sVar.h && this.i.equals(c4sVar.i) && this.j == c4sVar.j;
    }

    public final int hashCode() {
        int iHashCode = (this.f.hashCode() + d6e.a(this.e.a, cy3.b(cy3.b(cy3.b(this.a.hashCode() * 31, 31, this.b.a), 31, this.c.a), 31, this.d.a), 31)) * 31;
        cpy cpyVar = this.g;
        return Boolean.hashCode(this.j) + fbu.a((this.h.hashCode() + ((iHashCode + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31)) * 31, 31, this.i);
    }

    public final String toString() {
        return "RecentTrailUiModel(trailId=" + this.a + ", trailTitle=" + this.b + ", locationText=" + this.c + ", ratingText=" + this.d + ", difficultyText=" + this.e + ", distanceText=" + this.f + ", durationText=" + this.g + ", difficultyIcon=" + this.h + ", profilePhotoUrl=" + this.i + ", isSaved=" + this.j + ")";
    }
}
