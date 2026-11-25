package defpackage;

import android.text.SpannableString;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ah {
    public final tfg a;
    public final String b;
    public final apy c;
    public final SpannableString d;
    public final apy e;
    public final String f;
    public final apy g;
    public final String h;
    public final apy i;
    public final String j;
    public final boolean k;
    public final boolean l;
    public final String m;
    public final boolean n;

    public ah(tfg tfgVar, String str, apy apyVar, SpannableString spannableString, apy apyVar2, String str2, apy apyVar3, String str3, apy apyVar4, String str4, boolean z, boolean z2, String str5) {
        this.a = tfgVar;
        this.b = str;
        this.c = apyVar;
        this.d = spannableString;
        this.e = apyVar2;
        this.f = str2;
        this.g = apyVar3;
        this.h = str3;
        this.i = apyVar4;
        this.j = str4;
        this.k = z;
        this.l = z2;
        this.m = str5;
        this.n = tfgVar.b.size() > 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ah)) {
            return false;
        }
        ah ahVar = (ah) obj;
        return this.a.equals(ahVar.a) && Intrinsics.f(this.b, ahVar.b) && this.c.equals(ahVar.c) && Intrinsics.f(this.d, ahVar.d) && this.e.equals(ahVar.e) && this.f.equals(ahVar.f) && this.g.equals(ahVar.g) && this.h.equals(ahVar.h) && this.i.equals(ahVar.i) && this.j.equals(ahVar.j) && this.k == ahVar.k && this.l == ahVar.l && Intrinsics.f(this.m, ahVar.m);
    }

    public final int hashCode() {
        int iHashCode = this.a.b.hashCode() * 31;
        String str = this.b;
        int iB = cy3.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c.a);
        SpannableString spannableString = this.d;
        int iB2 = jg3.b(jg3.b(fbu.a(cy3.b(fbu.a(cy3.b(fbu.a(cy3.b((iB + (spannableString == null ? 0 : spannableString.hashCode())) * 31, 31, this.e.a), 31, this.f), 31, this.g.a), 31, this.h), 31, this.i.a), 31, this.j), 31, this.k), 31, this.l);
        String str2 = this.m;
        return iB2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActivityCardViewState(images=");
        sb.append(this.a);
        sb.append(", mapInsetUrl=");
        sb.append(this.b);
        sb.append(", title=");
        sb.append(this.c);
        sb.append(", subtitle=");
        sb.append((Object) this.d);
        sb.append(", length=");
        sb.append(this.e);
        sb.append(", accessibleLength=");
        sb.append(this.f);
        sb.append(", elevationGain=");
        sb.append(this.g);
        sb.append(", accessibleElevationGain=");
        sb.append(this.h);
        sb.append(", time=");
        sb.append(this.i);
        sb.append(", accessibleTime=");
        sb.append(this.j);
        sb.append(", showShareButton=");
        cy3.r(", showSaveButton=", ", mapImportAttribution=", sb, this.k, this.l);
        return u.p(sb, this.m, ")");
    }
}
