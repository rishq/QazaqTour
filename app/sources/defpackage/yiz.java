package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yiz {
    public final cpy a;
    public final cpy b;
    public final boolean c;
    public final nf5 d;
    public final pm9 e;
    public final boolean f;
    public final String g;
    public final uiz h;
    public final sf9 i;
    public final siz j;
    public final tiz k;
    public final long l;
    public final b40.c m;
    public final b40.a n;
    public final boolean o;
    public final int p;
    public final int q;
    public final String r;
    public final q6p s;

    public yiz(cpy cpyVar, cpy cpyVar2, boolean z, nf5 nf5Var, pm9 pm9Var, boolean z2, String str, uiz uizVar, sf9 sf9Var, siz sizVar, tiz tizVar, long j, b40.c cVar, b40.a aVar, boolean z3, int i, int i2, String str2, q6p q6pVar) {
        pm9Var.getClass();
        sf9Var.getClass();
        str2.getClass();
        this.a = cpyVar;
        this.b = cpyVar2;
        this.c = z;
        this.d = nf5Var;
        this.e = pm9Var;
        this.f = z2;
        this.g = str;
        this.h = uizVar;
        this.i = sf9Var;
        this.j = sizVar;
        this.k = tizVar;
        this.l = j;
        this.m = cVar;
        this.n = aVar;
        this.o = z3;
        this.p = i;
        this.q = i2;
        this.r = str2;
        this.s = q6pVar;
    }

    public static yiz a(yiz yizVar, boolean z, int i) {
        cpy cpyVar = yizVar.a;
        cpy cpyVar2 = yizVar.b;
        boolean z2 = yizVar.c;
        yizVar.getClass();
        nf5 nf5Var = yizVar.d;
        pm9 pm9Var = yizVar.e;
        boolean z3 = (i & 64) != 0 ? yizVar.f : false;
        String str = yizVar.g;
        uiz uizVar = yizVar.h;
        sf9 sf9Var = yizVar.i;
        siz sizVar = yizVar.j;
        tiz tizVar = yizVar.k;
        long j = yizVar.l;
        b40.c cVar = yizVar.m;
        b40.a aVar = yizVar.n;
        if ((i & 32768) != 0) {
            z = yizVar.o;
        }
        int i2 = yizVar.p;
        int i3 = yizVar.q;
        String str2 = yizVar.r;
        q6p q6pVar = yizVar.s;
        yizVar.getClass();
        yizVar.getClass();
        yizVar.getClass();
        pm9Var.getClass();
        sf9Var.getClass();
        str2.getClass();
        return new yiz(cpyVar, cpyVar2, z2, nf5Var, pm9Var, z3, str, uizVar, sf9Var, sizVar, tizVar, j, cVar, aVar, z, i2, i3, str2, q6pVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yiz)) {
            return false;
        }
        yiz yizVar = (yiz) obj;
        return this.a.equals(yizVar.a) && this.b.equals(yizVar.b) && this.c == yizVar.c && this.d.equals(yizVar.d) && Intrinsics.f(this.e, yizVar.e) && this.f == yizVar.f && Intrinsics.f(this.g, yizVar.g) && this.h.equals(yizVar.h) && this.i == yizVar.i && this.j.equals(yizVar.j) && this.k.equals(yizVar.k) && v30.b(this.l, yizVar.l) && Intrinsics.f(this.m, yizVar.m) && Intrinsics.f(this.n, yizVar.n) && this.o == yizVar.o && this.p == yizVar.p && this.q == yizVar.q && odg.m582equalsimpl0(this.r, yizVar.r) && Intrinsics.f(this.s, yizVar.s);
    }

    public final int hashCode() {
        int iB = jg3.b((this.e.hashCode() + ((this.d.hashCode() + jg3.b(jg3.b(rr4.b(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31, false)) * 31)) * 31, 31, this.f);
        String str = this.g;
        int iB2 = u.b((this.k.hashCode() + rr4.b(this.j.a, (this.i.hashCode() + ((this.h.hashCode() + ((iB + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31, 31)) * 31, 31, this.l);
        b40.c cVar = this.m;
        int iM33hashCodeimpl = (iB2 + (cVar == null ? 0 : b40.c.m33hashCodeimpl(cVar.m35unboximpl()))) * 31;
        b40.a aVar = this.n;
        int iM583hashCodeimpl = (odg.m583hashCodeimpl(this.r) + d6e.a(this.q, d6e.a(this.p, jg3.b((iM33hashCodeimpl + (aVar == null ? 0 : b40.a.m26hashCodeimpl(aVar.m28unboximpl()))) * 31, 31, this.o), 31), 31)) * 31;
        q6p q6pVar = this.s;
        return (iM583hashCodeimpl + (q6pVar != null ? Long.hashCode(q6pVar.a) : 0)) * 961;
    }

    public final String toString() {
        String strD = v30.d(this.l);
        String strM585toStringimpl = odg.m585toStringimpl(this.r);
        StringBuilder sb = new StringBuilder("TrailCardViewState(trailTitle=");
        sb.append(this.a);
        sb.append(", cityName=");
        sb.append(this.b);
        sb.append(", isSaved=");
        sb.append(this.c);
        sb.append(", isInEditMode=false, completedStatus=");
        sb.append(this.d);
        sb.append(", downloadIndicatorViewState=");
        sb.append(this.e);
        sb.append(", showDownloadButton=");
        sb.append(this.f);
        sb.append(", mapInsetUrl=");
        sb.append(this.g);
        sb.append(", rating=");
        sb.append(this.h);
        sb.append(", difficulty=");
        sb.append(this.i);
        sb.append(", distance=");
        sb.append(this.j);
        sb.append(", estimatedTime=");
        sb.append(this.k);
        sb.append(", trailCanonicalId=");
        sb.append(strD);
        sb.append(", mapRowId=");
        sb.append(this.m);
        sb.append(", mapCanonicalId=");
        sb.append(this.n);
        sb.append(", shouldShowCompletedBadgeExpanded=");
        sb.append(this.o);
        sb.append(", userListItemCount=");
        sb.append(this.p);
        sb.append(", imageCount=");
        jwo.n(this.q, ", trailProfilePhotoUrl=", strM585toStringimpl, ", parkId=", sb);
        sb.append(this.s);
        sb.append(", ugcContent=null, badge=null)");
        return sb.toString();
    }
}
