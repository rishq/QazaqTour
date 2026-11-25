package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class noc {
    public static final int $stable = 8;
    private final ec00.b area;
    private final ec00.g defaultActivityStats;
    private final ec00.h defaultMap;
    private final long id;
    private final ec00.k location;
    private final String name;
    private final String nameWithoutTags;
    private final String slug;
    private final ec00.t trailCounts;
    private final ec00.u trailGeoStats;

    public noc(long j, ec00.g gVar, String str, String str2, String str3, ec00.t tVar, ec00.u uVar, ec00.b bVar, ec00.k kVar, ec00.h hVar) {
        gVar.getClass();
        str.getClass();
        str3.getClass();
        tVar.getClass();
        uVar.getClass();
        this.id = j;
        this.defaultActivityStats = gVar;
        this.name = str;
        this.nameWithoutTags = str2;
        this.slug = str3;
        this.trailCounts = tVar;
        this.trailGeoStats = uVar;
        this.area = bVar;
        this.location = kVar;
        this.defaultMap = hVar;
    }

    public static /* synthetic */ noc copy$default(noc nocVar, long j, ec00.g gVar, String str, String str2, String str3, ec00.t tVar, ec00.u uVar, ec00.b bVar, ec00.k kVar, ec00.h hVar, int i, Object obj) {
        if ((i & 1) != 0) {
            j = nocVar.id;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            gVar = nocVar.defaultActivityStats;
        }
        return nocVar.copy(j2, gVar, (i & 4) != 0 ? nocVar.name : str, (i & 8) != 0 ? nocVar.nameWithoutTags : str2, (i & 16) != 0 ? nocVar.slug : str3, (i & 32) != 0 ? nocVar.trailCounts : tVar, (i & 64) != 0 ? nocVar.trailGeoStats : uVar, (i & 128) != 0 ? nocVar.area : bVar, (i & 256) != 0 ? nocVar.location : kVar, (i & 512) != 0 ? nocVar.defaultMap : hVar);
    }

    public final long component1() {
        return this.id;
    }

    public final ec00.h component10() {
        return this.defaultMap;
    }

    public final ec00.g component2() {
        return this.defaultActivityStats;
    }

    public final String component3() {
        return this.name;
    }

    public final String component4() {
        return this.nameWithoutTags;
    }

    public final String component5() {
        return this.slug;
    }

    public final ec00.t component6() {
        return this.trailCounts;
    }

    public final ec00.u component7() {
        return this.trailGeoStats;
    }

    public final ec00.b component8() {
        return this.area;
    }

    public final ec00.k component9() {
        return this.location;
    }

    public final noc copy(long j, ec00.g gVar, String str, String str2, String str3, ec00.t tVar, ec00.u uVar, ec00.b bVar, ec00.k kVar, ec00.h hVar) {
        gVar.getClass();
        str.getClass();
        str3.getClass();
        tVar.getClass();
        uVar.getClass();
        return new noc(j, gVar, str, str2, str3, tVar, uVar, bVar, kVar, hVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof noc)) {
            return false;
        }
        noc nocVar = (noc) obj;
        return this.id == nocVar.id && Intrinsics.f(this.defaultActivityStats, nocVar.defaultActivityStats) && Intrinsics.f(this.name, nocVar.name) && Intrinsics.f(this.nameWithoutTags, nocVar.nameWithoutTags) && Intrinsics.f(this.slug, nocVar.slug) && Intrinsics.f(this.trailCounts, nocVar.trailCounts) && Intrinsics.f(this.trailGeoStats, nocVar.trailGeoStats) && Intrinsics.f(this.area, nocVar.area) && Intrinsics.f(this.location, nocVar.location) && Intrinsics.f(this.defaultMap, nocVar.defaultMap);
    }

    public final ec00.b getArea() {
        return this.area;
    }

    public final ec00.g getDefaultActivityStats() {
        return this.defaultActivityStats;
    }

    public final ec00.h getDefaultMap() {
        return this.defaultMap;
    }

    public final long getId() {
        return this.id;
    }

    public final ec00.k getLocation() {
        return this.location;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNameWithoutTags() {
        return this.nameWithoutTags;
    }

    public final String getSlug() {
        return this.slug;
    }

    public final ec00.t getTrailCounts() {
        return this.trailCounts;
    }

    public final ec00.u getTrailGeoStats() {
        return this.trailGeoStats;
    }

    public int hashCode() {
        int iA = fbu.a((this.defaultActivityStats.hashCode() + (Long.hashCode(this.id) * 31)) * 31, 31, this.name);
        String str = this.nameWithoutTags;
        int iHashCode = (this.trailGeoStats.hashCode() + ((this.trailCounts.hashCode() + fbu.a((iA + (str == null ? 0 : str.hashCode())) * 31, 31, this.slug)) * 31)) * 31;
        ec00.b bVar = this.area;
        int iHashCode2 = (iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31;
        ec00.k kVar = this.location;
        int iHashCode3 = (iHashCode2 + (kVar == null ? 0 : kVar.hashCode())) * 31;
        ec00.h hVar = this.defaultMap;
        return iHashCode3 + (hVar != null ? hVar.hashCode() : 0);
    }

    public String toString() {
        long j = this.id;
        ec00.g gVar = this.defaultActivityStats;
        String str = this.name;
        String str2 = this.nameWithoutTags;
        String str3 = this.slug;
        ec00.t tVar = this.trailCounts;
        ec00.u uVar = this.trailGeoStats;
        ec00.b bVar = this.area;
        ec00.k kVar = this.location;
        ec00.h hVar = this.defaultMap;
        StringBuilder sb = new StringBuilder("FeedTrail(id=");
        sb.append(j);
        sb.append(", defaultActivityStats=");
        sb.append(gVar);
        rr4.B(sb, ", name=", str, ", nameWithoutTags=", str2);
        sb.append(", slug=");
        sb.append(str3);
        sb.append(", trailCounts=");
        sb.append(tVar);
        sb.append(", trailGeoStats=");
        sb.append(uVar);
        sb.append(", area=");
        sb.append(bVar);
        sb.append(", location=");
        sb.append(kVar);
        sb.append(", defaultMap=");
        sb.append(hVar);
        sb.append(")");
        return sb.toString();
    }
}
