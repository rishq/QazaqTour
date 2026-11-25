package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xb00 {
    public final long a;
    public final apy b;
    public final apy c;
    public final sf9 d;
    public final double e;
    public final cpy f;
    public final cpy g;
    public final boolean h;
    public final nf5 i;

    public xb00(long j, apy apyVar, apy apyVar2, sf9 sf9Var, double d, cpy cpyVar, cpy cpyVar2, boolean z, nf5 nf5Var) {
        sf9Var.getClass();
        this.a = j;
        this.b = apyVar;
        this.c = apyVar2;
        this.d = sf9Var;
        this.e = d;
        this.f = cpyVar;
        this.g = cpyVar2;
        this.h = z;
        this.i = nf5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xb00)) {
            return false;
        }
        xb00 xb00Var = (xb00) obj;
        return v30.b(this.a, xb00Var.a) && this.b.equals(xb00Var.b) && this.c.equals(xb00Var.c) && this.d == xb00Var.d && Double.compare(this.e, xb00Var.e) == 0 && this.f.equals(xb00Var.f) && Intrinsics.f(this.g, xb00Var.g) && this.h == xb00Var.h && this.i.equals(xb00Var.i);
    }

    public final int hashCode() {
        int iB = rr4.b(this.f, jg3.a(this.e, (this.d.hashCode() + cy3.b(cy3.b(Long.hashCode(this.a) * 31, 31, this.b.a), 961, this.c.a)) * 31, 31), 31);
        cpy cpyVar = this.g;
        return this.i.hashCode() + jg3.b((iB + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31, 31, this.h);
    }

    public final String toString() {
        return "TrailMiniCardViewState(trailId=" + v30.d(this.a) + ", title=" + this.b + ", location=" + this.c + ", profilePhotoUrl=null, difficultyIcon=" + this.d + ", rating=" + this.e + ", lengthText=" + this.f + ", durationText=" + this.g + ", isSaved=" + this.h + ", completedStatus=" + this.i + ")";
    }
}
