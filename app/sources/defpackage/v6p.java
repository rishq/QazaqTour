package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class v6p {
    public final long a;
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final boolean h;
    public final t2j i;
    public final zcp j;
    public final ntk k;
    public final boolean l;
    public final String m;

    public v6p(long j, String str, String str2, int i, String str3, String str4, String str5, boolean z, t2j t2jVar, zcp zcpVar, ntk ntkVar, boolean z2) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = z;
        this.i = t2jVar;
        this.j = zcpVar;
        this.k = ntkVar;
        this.l = z2;
        if (str3 != null && str4 != null) {
            str5 = d6e.B(str3, ", ", str4);
        }
        this.m = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v6p)) {
            return false;
        }
        v6p v6pVar = (v6p) obj;
        return q6p.b(this.a, v6pVar.a) && Intrinsics.f(this.b, v6pVar.b) && Intrinsics.f(this.c, v6pVar.c) && this.d == v6pVar.d && Intrinsics.f(this.e, v6pVar.e) && Intrinsics.f(this.f, v6pVar.f) && Intrinsics.f(this.g, v6pVar.g) && this.h == v6pVar.h && Intrinsics.f(this.i, v6pVar.i) && Intrinsics.f(this.j, v6pVar.j) && Intrinsics.f(this.k, v6pVar.k) && this.l == v6pVar.l;
    }

    public final int hashCode() {
        int iA = d6e.a(this.d, fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31);
        String str = this.e;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode2 = (this.i.hashCode() + jg3.b(fbu.a((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.g), 31, this.h)) * 31;
        zcp zcpVar = this.j;
        int iHashCode3 = (iHashCode2 + (zcpVar == null ? 0 : zcpVar.a.hashCode())) * 31;
        ntk ntkVar = this.k;
        return Boolean.hashCode(this.l) + ((iHashCode3 + (ntkVar != null ? Double.hashCode(ntkVar.a) : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ParkCardViewState(parkCanonicalId=", q6p.d(this.a), ", parkImageUrl=", this.b, ", parkNameText=");
        fbu.s(this.d, this.c, ", trailCount=", ", cityName=", sbW);
        rr4.B(sbW, this.e, ", stateName=", this.f, ", locationText=");
        hza.j(this.g, ", hasFilterApplied=", ", variation=", sbW, this.h);
        sbW.append(this.i);
        sbW.append(", parkDownloadViewState=");
        sbW.append(this.j);
        sbW.append(", downloadSizeMb=");
        sbW.append(this.k);
        sbW.append(", isDownloadable=");
        sbW.append(this.l);
        sbW.append(")");
        return sbW.toString();
    }
}
