package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class og extends rg {
    public final yrj a;
    public final String b;
    public final List c;
    public final sf d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final Long k;
    public final boolean l;
    public final boolean m;
    public final lxm n;
    public final String o;

    public og(yrj yrjVar, String str, List list, sf sfVar, String str2, String str3, String str4, String str5, String str6, String str7, Long l, boolean z, boolean z2, lxm lxmVar, String str8) {
        list.getClass();
        lxmVar.getClass();
        this.a = yrjVar;
        this.b = str;
        this.c = list;
        this.d = sfVar;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = str5;
        this.i = str6;
        this.j = str7;
        this.k = l;
        this.l = z;
        this.m = z2;
        this.n = lxmVar;
        this.o = str8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof og)) {
            return false;
        }
        og ogVar = (og) obj;
        return this.a.equals(ogVar.a) && this.b.equals(ogVar.b) && Intrinsics.f(this.c, ogVar.c) && this.d.equals(ogVar.d) && this.e.equals(ogVar.e) && this.f.equals(ogVar.f) && this.g.equals(ogVar.g) && this.h.equals(ogVar.h) && this.i.equals(ogVar.i) && this.j.equals(ogVar.j) && Intrinsics.f(this.k, ogVar.k) && this.l == ogVar.l && this.m == ogVar.m && Intrinsics.f(this.n, ogVar.n) && Intrinsics.f(this.o, ogVar.o);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(fbu.a(fbu.a(fbu.a(fbu.a((this.d.hashCode() + fbu.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c)) * 31, 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j);
        Long l = this.k;
        int iHashCode = (this.n.hashCode() + jg3.b(jg3.b((iA + (l == null ? 0 : l.hashCode())) * 31, 31, this.l), 31, this.m)) * 31;
        String str = this.o;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CoreUiModel(mapCardIdentifier=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", subtitle=");
        sb.append(this.c);
        sb.append(", activityCardImageConfiguration=");
        sb.append(this.d);
        sb.append(", lengthValue=");
        rr4.B(sb, this.e, ", accessibleLength=", this.f, ", elevationValue=");
        rr4.B(sb, this.g, ", accessibleElevationGain=", this.h, ", timeValue=");
        rr4.B(sb, this.i, ", accessibleTime=", this.j, ", mapOwnerRemoteId=");
        sb.append(this.k);
        sb.append(", showShareButton=");
        sb.append(this.l);
        sb.append(", showSaveButton=");
        sb.append(this.m);
        sb.append(", networkConstraintTier=");
        sb.append(this.n);
        sb.append(", mapImportAttribution=");
        return u.p(sb, this.o, ")");
    }
}
