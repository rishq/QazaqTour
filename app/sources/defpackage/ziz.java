package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ziz {
    public final apy a;
    public final apy b;
    public final apy c;
    public final apy d;
    public final apy e;
    public final sf9 f;
    public final boolean g;
    public final boolean h;
    public final nf5 i;
    public final pm9 j;
    public final boolean k;
    public final boolean l;
    public final String m;
    public final boolean n;
    public final int o;
    public final String p;
    public final long q;
    public final xiz r;
    public final viz s;

    public ziz(apy apyVar, apy apyVar2, apy apyVar3, apy apyVar4, apy apyVar5, sf9 sf9Var, boolean z, boolean z2, nf5 nf5Var, pm9 pm9Var, boolean z3, boolean z4, String str, boolean z5, int i, String str2, long j, xiz xizVar, viz vizVar) {
        sf9Var.getClass();
        pm9Var.getClass();
        str2.getClass();
        this.a = apyVar;
        this.b = apyVar2;
        this.c = apyVar3;
        this.d = apyVar4;
        this.e = apyVar5;
        this.f = sf9Var;
        this.g = z;
        this.h = z2;
        this.i = nf5Var;
        this.j = pm9Var;
        this.k = z3;
        this.l = z4;
        this.m = str;
        this.n = z5;
        this.o = i;
        this.p = str2;
        this.q = j;
        this.r = xizVar;
        this.s = vizVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ziz)) {
            return false;
        }
        ziz zizVar = (ziz) obj;
        return Intrinsics.f(this.a, zizVar.a) && Intrinsics.f(this.b, zizVar.b) && Intrinsics.f(this.c, zizVar.c) && Intrinsics.f(this.d, zizVar.d) && Intrinsics.f(this.e, zizVar.e) && this.f == zizVar.f && this.g == zizVar.g && this.h == zizVar.h && Intrinsics.f(this.i, zizVar.i) && Intrinsics.f(this.j, zizVar.j) && this.k == zizVar.k && this.l == zizVar.l && Intrinsics.f(this.m, zizVar.m) && this.n == zizVar.n && this.o == zizVar.o && odg.m582equalsimpl0(this.p, zizVar.p) && v30.b(this.q, zizVar.q) && Intrinsics.f(this.r, zizVar.r) && Intrinsics.f(this.s, zizVar.s);
    }

    public final int hashCode() {
        int iB = jg3.b(jg3.b((this.j.hashCode() + ((this.i.hashCode() + jg3.b(jg3.b((this.f.hashCode() + cy3.b(cy3.b(cy3.b(cy3.b(this.a.a.hashCode() * 31, 31, this.b.a), 31, this.c.a), 31, this.d.a), 31, this.e.a)) * 31, 31, this.g), 31, this.h)) * 31)) * 31, 31, this.k), 31, this.l);
        String str = this.m;
        int iB2 = u.b((odg.m583hashCodeimpl(this.p) + d6e.a(this.o, jg3.b((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.n), 31)) * 31, 31, this.q);
        xiz xizVar = this.r;
        int iHashCode = (iB2 + (xizVar == null ? 0 : xizVar.hashCode())) * 31;
        viz vizVar = this.s;
        return iHashCode + (vizVar != null ? vizVar.hashCode() : 0);
    }

    public final String toString() {
        String strM585toStringimpl = odg.m585toStringimpl(this.p);
        String strD = v30.d(this.q);
        StringBuilder sb = new StringBuilder("TrailCardViewStateLegacy(trailTitle=");
        sb.append(this.a);
        sb.append(", cityName=");
        sb.append(this.b);
        sb.append(", ratingSubtitle=");
        sb.append(this.c);
        sb.append(", reviewCount=");
        sb.append(this.d);
        sb.append(", difficultySubtitle=");
        sb.append(this.e);
        sb.append(", difficultyIcon=");
        sb.append(this.f);
        sb.append(", isSaved=");
        cy3.r(", isInEditMode=", ", completedStatus=", sb, this.g, this.h);
        sb.append(this.i);
        sb.append(", downloadIndicatorViewState=");
        sb.append(this.j);
        sb.append(", showDownloadButton=");
        cy3.r(", showCompletedBadgeExpanded=", ", mapInsetUrl=", sb, this.k, this.l);
        hza.j(this.m, ", shouldAnimateSavedIconState=", ", imageCount=", sb, this.n);
        jwo.n(this.o, ", trailProfilePhotoUrl=", strM585toStringimpl, ", trailCanonicalId=", sb);
        sb.append(strD);
        sb.append(", ugcContent=");
        sb.append(this.r);
        sb.append(", badge=");
        sb.append(this.s);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ ziz(apy apyVar, apy apyVar2, apy apyVar3, apy apyVar4, apy apyVar5, sf9 sf9Var, boolean z, boolean z2, nf5 nf5Var, pm9 pm9Var, boolean z3, boolean z4, String str, boolean z5, int i, String str2, long j) {
        this(apyVar, apyVar2, apyVar3, apyVar4, apyVar5, sf9Var, z, z2, nf5Var, pm9Var, z3, z4, str, z5, i, str2, j, null, null);
    }
}
