package defpackage;

import android.text.SpannableString;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mlb extends olb {
    public final int a;
    public final y60 b;
    public final tc5 c;
    public final String d;
    public final String e;
    public final SpannableString f;
    public final SpannableString g;
    public final h80 h;
    public final int i;
    public final nf5 j;
    public final boolean k;
    public final String l;
    public final String m;
    public final int n;
    public final llb o;
    public final klb p;
    public final int q;
    public final boolean r;

    public mlb(int i, y60 y60Var, tc5 tc5Var, String str, String str2, SpannableString spannableString, SpannableString spannableString2, h80 h80Var, int i2, nf5 nf5Var, boolean z, String str3, String str4, int i3, llb llbVar, klb klbVar, int i4) {
        y60Var.getClass();
        str.getClass();
        str2.getClass();
        h80Var.getClass();
        str4.getClass();
        this.a = i;
        this.b = y60Var;
        this.c = tc5Var;
        this.d = str;
        this.e = str2;
        this.f = spannableString;
        this.g = spannableString2;
        this.h = h80Var;
        this.i = i2;
        this.j = nf5Var;
        this.k = z;
        this.l = str3;
        this.m = str4;
        this.n = i3;
        this.o = llbVar;
        this.p = klbVar;
        this.q = i4;
        this.r = i2 > 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mlb)) {
            return false;
        }
        mlb mlbVar = (mlb) obj;
        return this.a == mlbVar.a && Intrinsics.f(this.b, mlbVar.b) && Intrinsics.f(this.c, mlbVar.c) && Intrinsics.f(this.d, mlbVar.d) && Intrinsics.f(this.e, mlbVar.e) && this.f.equals(mlbVar.f) && this.g.equals(mlbVar.g) && Intrinsics.f(this.h, mlbVar.h) && this.i == mlbVar.i && this.j.equals(mlbVar.j) && this.k == mlbVar.k && Intrinsics.f(this.l, mlbVar.l) && odg.m582equalsimpl0(this.m, mlbVar.m) && this.n == mlbVar.n && Intrinsics.f(this.o, mlbVar.o) && Intrinsics.f(this.p, mlbVar.p) && this.q == mlbVar.q;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31;
        tc5 tc5Var = this.c;
        int iB = jg3.b((this.j.hashCode() + jg3.b(d6e.a(this.i, (this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + fbu.a(fbu.a((iHashCode + (tc5Var == null ? 0 : tc5Var.hashCode())) * 31, 31, this.d), 31, this.e)) * 31)) * 31)) * 31, 31), 31, false)) * 31, 31, this.k);
        String str = this.l;
        int iA = d6e.a(this.n, (odg.m583hashCodeimpl(this.m) + ((iB + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31);
        llb llbVar = this.o;
        int iHashCode2 = (iA + (llbVar == null ? 0 : llbVar.hashCode())) * 31;
        klb klbVar = this.p;
        return Integer.hashCode(this.q) + ((iHashCode2 + (klbVar != null ? klbVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String strM585toStringimpl = odg.m585toStringimpl(this.m);
        StringBuilder sb = new StringBuilder("Trail(position=");
        sb.append(this.a);
        sb.append(", trailId=");
        sb.append(this.b);
        sb.append(", mapIdentifier=");
        sb.append(this.c);
        sb.append(", trailTitle=");
        sb.append(this.d);
        sb.append(", locationText=");
        sb.append(this.e);
        sb.append(", ratingSubtitleSpan=");
        sb.append((Object) this.f);
        sb.append(", difficultyAndTimeSubtitleSpan=");
        sb.append((Object) this.g);
        sb.append(", difficulty=");
        sb.append(this.h);
        sb.append(", inListsCount=");
        sb.append(this.i);
        sb.append(", isInEditMode=false, completedStatus=");
        sb.append(this.j);
        sb.append(", showDownloadButton=");
        jg3.n(", mapInsetUrl=", this.l, ", profilePhotoUrl=", sb, this.k);
        fbu.s(this.n, strM585toStringimpl, ", imageCount=", ", ugcContent=", sb);
        sb.append(this.o);
        sb.append(", badge=");
        sb.append(this.p);
        sb.append(", reviewCount=");
        return d6e.q(sb, ")", this.q);
    }
}
