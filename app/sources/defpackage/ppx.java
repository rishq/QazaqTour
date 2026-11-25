package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ppx {
    public final Long a;
    public final String b;
    public final Double c;
    public final cke d;
    public final cke e;
    public final String f;
    public final String g;
    public final String h;

    public ppx(Long l, String str, Double d, cke ckeVar, cke ckeVar2, String str2, String str3, String str4) {
        this.a = l;
        this.b = str;
        this.c = d;
        this.d = ckeVar;
        this.e = ckeVar2;
        this.f = str2;
        this.g = str3;
        this.h = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ppx)) {
            return false;
        }
        ppx ppxVar = (ppx) obj;
        return Intrinsics.f(this.a, ppxVar.a) && Intrinsics.f(this.b, ppxVar.b) && Intrinsics.f(this.c, ppxVar.c) && Intrinsics.f(this.d, ppxVar.d) && Intrinsics.f(this.e, ppxVar.e) && Intrinsics.f(this.f, ppxVar.f) && Intrinsics.f(this.g, ppxVar.g) && Intrinsics.f(this.h, ppxVar.h);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Double d = this.c;
        int iHashCode3 = (iHashCode2 + (d == null ? 0 : d.hashCode())) * 31;
        cke ckeVar = this.d;
        int iHashCode4 = (iHashCode3 + (ckeVar == null ? 0 : ckeVar.hashCode())) * 31;
        cke ckeVar2 = this.e;
        int iHashCode5 = (iHashCode4 + (ckeVar2 == null ? 0 : ckeVar2.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        return iHashCode7 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbG = hza.g("SuggestionLocationInfo(id=", this.a, ", slug=", this.b, ", popularity=");
        sbG.append(this.c);
        sbG.append(", geoLoc=");
        sbG.append(this.d);
        sbG.append(", clusterGeoLoc=");
        sbG.append(this.e);
        sbG.append(", cityName=");
        sbG.append(this.f);
        sbG.append(", stateName=");
        return rr4.r(sbG, this.g, ", countryName=", this.h, ")");
    }
}
