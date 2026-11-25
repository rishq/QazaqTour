package defpackage;

import android.text.SpannableString;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jhz {
    public final int a;
    public final y60 b;
    public final tc5 c;
    public final String d;
    public final String e;
    public final SpannableString f;
    public final SpannableString g;
    public final boolean h;
    public final boolean i;
    public final nf5 j;
    public final boolean k;
    public final tfg l;
    public final String m;
    public final String n;
    public final int o;
    public final h80 p;
    public final int q;

    public jhz(int i, y60 y60Var, tc5 tc5Var, String str, String str2, SpannableString spannableString, SpannableString spannableString2, boolean z, boolean z2, nf5 nf5Var, boolean z3, tfg tfgVar, String str3, String str4, int i2, h80 h80Var, int i3) {
        y60Var.getClass();
        str.getClass();
        str2.getClass();
        str4.getClass();
        h80Var.getClass();
        this.a = i;
        this.b = y60Var;
        this.c = tc5Var;
        this.d = str;
        this.e = str2;
        this.f = spannableString;
        this.g = spannableString2;
        this.h = z;
        this.i = z2;
        this.j = nf5Var;
        this.k = z3;
        this.l = tfgVar;
        this.m = str3;
        this.n = str4;
        this.o = i2;
        this.p = h80Var;
        this.q = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jhz)) {
            return false;
        }
        jhz jhzVar = (jhz) obj;
        return this.a == jhzVar.a && Intrinsics.f(this.b, jhzVar.b) && Intrinsics.f(this.c, jhzVar.c) && Intrinsics.f(this.d, jhzVar.d) && Intrinsics.f(this.e, jhzVar.e) && this.f.equals(jhzVar.f) && this.g.equals(jhzVar.g) && this.h == jhzVar.h && this.i == jhzVar.i && this.j.equals(jhzVar.j) && this.k == jhzVar.k && this.l.equals(jhzVar.l) && Intrinsics.f(this.m, jhzVar.m) && odg.m582equalsimpl0(this.n, jhzVar.n) && this.o == jhzVar.o && Intrinsics.f(this.p, jhzVar.p) && this.q == jhzVar.q;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31;
        tc5 tc5Var = this.c;
        int iB = fbu.b(jg3.b((this.j.hashCode() + jg3.b(jg3.b((this.g.hashCode() + ((this.f.hashCode() + fbu.a(fbu.a((iHashCode + (tc5Var == null ? 0 : tc5Var.hashCode())) * 31, 31, this.d), 31, this.e)) * 31)) * 31, 31, this.h), 31, this.i)) * 31, 31, this.k), 31, this.l.b);
        String str = this.m;
        return Integer.hashCode(this.q) + ((this.p.hashCode() + d6e.a(this.o, (odg.m583hashCodeimpl(this.n) + ((iB + (str != null ? str.hashCode() : 0)) * 31)) * 31, 961)) * 31);
    }

    public final String toString() {
        String strM585toStringimpl = odg.m585toStringimpl(this.n);
        StringBuilder sb = new StringBuilder("TrailCardGroupItemViewState(position=");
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
        sb.append(", isSaved=");
        sb.append(this.h);
        sb.append(", isInEditMode=");
        sb.append(this.i);
        sb.append(", completedStatus=");
        sb.append(this.j);
        sb.append(", showDownloadButton=");
        sb.append(this.k);
        sb.append(", images=");
        sb.append(this.l);
        sb.append(", mapInsetUrl=");
        rr4.B(sb, this.m, ", profilePhotoUrl=", strM585toStringimpl, ", imageCount=");
        sb.append(this.o);
        sb.append(", parkId=null, difficulty=");
        sb.append(this.p);
        sb.append(", reviewCount=");
        return d6e.q(sb, ")", this.q);
    }
}
