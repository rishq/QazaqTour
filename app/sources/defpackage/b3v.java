package defpackage;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b3v {
    private final String algoliaId;
    private final String areaType;
    private final String countryName;
    private final long createdAt;
    private final yob.a exploreCollectionInfo;
    private final String filterAttribute;
    private final yob.b guideSearchInfo;
    private final long id;
    private final String name;
    private final List<yob.b> relatedGuides;
    private final epb reviewItem;
    private final yob.c sponsoredListInfo;
    private final String stateName;
    private final cpb subType;
    private final String subtext;
    private final dpb type;

    public /* synthetic */ b3v(long j, String str, String str2, dpb dpbVar, String str3, long j2, cpb cpbVar, String str4, yob.b bVar, List list, String str5, String str6, String str7, epb epbVar, yob.c cVar, yob.a aVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, str2, dpbVar, str3, j2, (i & 64) != 0 ? null : cpbVar, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : bVar, (i & 512) != 0 ? null : list, (i & 1024) != 0 ? null : str5, (i & 2048) != 0 ? null : str6, (i & 4096) != 0 ? null : str7, (i & 8192) != 0 ? null : epbVar, (i & 16384) != 0 ? null : cVar, (i & 32768) != 0 ? null : aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ b3v copy$default(b3v b3vVar, long j, String str, String str2, dpb dpbVar, String str3, long j2, cpb cpbVar, String str4, yob.b bVar, List list, String str5, String str6, String str7, epb epbVar, yob.c cVar, yob.a aVar, int i, Object obj) {
        long j3 = (i & 1) != 0 ? b3vVar.id : j;
        return b3vVar.copy(j3, (i & 2) != 0 ? b3vVar.name : str, (i & 4) != 0 ? b3vVar.subtext : str2, (i & 8) != 0 ? b3vVar.type : dpbVar, (i & 16) != 0 ? b3vVar.algoliaId : str3, (i & 32) != 0 ? b3vVar.createdAt : j2, (i & 64) != 0 ? b3vVar.subType : cpbVar, (i & 128) != 0 ? b3vVar.filterAttribute : str4, (i & 256) != 0 ? b3vVar.guideSearchInfo : bVar, (i & 512) != 0 ? b3vVar.relatedGuides : list, (i & 1024) != 0 ? b3vVar.areaType : str5, (i & 2048) != 0 ? b3vVar.stateName : str6, (i & 4096) != 0 ? b3vVar.countryName : str7, (i & 8192) != 0 ? b3vVar.reviewItem : epbVar, (i & 16384) != 0 ? b3vVar.sponsoredListInfo : cVar, (i & 32768) != 0 ? b3vVar.exploreCollectionInfo : aVar);
    }

    public final long component1() {
        return this.id;
    }

    public final List<yob.b> component10() {
        return this.relatedGuides;
    }

    public final String component11() {
        return this.areaType;
    }

    public final String component12() {
        return this.stateName;
    }

    public final String component13() {
        return this.countryName;
    }

    public final epb component14() {
        return this.reviewItem;
    }

    public final yob.c component15() {
        return this.sponsoredListInfo;
    }

    public final yob.a component16() {
        return this.exploreCollectionInfo;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.subtext;
    }

    public final dpb component4() {
        return this.type;
    }

    public final String component5() {
        return this.algoliaId;
    }

    public final long component6() {
        return this.createdAt;
    }

    public final cpb component7() {
        return this.subType;
    }

    public final String component8() {
        return this.filterAttribute;
    }

    public final yob.b component9() {
        return this.guideSearchInfo;
    }

    public final b3v copy(long j, String str, String str2, dpb dpbVar, String str3, long j2, cpb cpbVar, String str4, yob.b bVar, List<yob.b> list, String str5, String str6, String str7, epb epbVar, yob.c cVar, yob.a aVar) {
        str.getClass();
        str2.getClass();
        dpbVar.getClass();
        str3.getClass();
        return new b3v(j, str, str2, dpbVar, str3, j2, cpbVar, str4, bVar, list, str5, str6, str7, epbVar, cVar, aVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b3v)) {
            return false;
        }
        b3v b3vVar = (b3v) obj;
        return this.id == b3vVar.id && Intrinsics.f(this.name, b3vVar.name) && Intrinsics.f(this.subtext, b3vVar.subtext) && this.type == b3vVar.type && Intrinsics.f(this.algoliaId, b3vVar.algoliaId) && this.createdAt == b3vVar.createdAt && this.subType == b3vVar.subType && Intrinsics.f(this.filterAttribute, b3vVar.filterAttribute) && Intrinsics.f(this.guideSearchInfo, b3vVar.guideSearchInfo) && Intrinsics.f(this.relatedGuides, b3vVar.relatedGuides) && Intrinsics.f(this.areaType, b3vVar.areaType) && Intrinsics.f(this.stateName, b3vVar.stateName) && Intrinsics.f(this.countryName, b3vVar.countryName) && Intrinsics.f(this.reviewItem, b3vVar.reviewItem) && Intrinsics.f(this.sponsoredListInfo, b3vVar.sponsoredListInfo) && Intrinsics.f(this.exploreCollectionInfo, b3vVar.exploreCollectionInfo);
    }

    public final String getAlgoliaId() {
        return this.algoliaId;
    }

    public final String getAreaType() {
        return this.areaType;
    }

    public final String getCountryName() {
        return this.countryName;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final yob.a getExploreCollectionInfo() {
        return this.exploreCollectionInfo;
    }

    public final String getFilterAttribute() {
        return this.filterAttribute;
    }

    public final yob.b getGuideSearchInfo() {
        return this.guideSearchInfo;
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final List<yob.b> getRelatedGuides() {
        return this.relatedGuides;
    }

    public final epb getReviewItem() {
        return this.reviewItem;
    }

    public final yob.c getSponsoredListInfo() {
        return this.sponsoredListInfo;
    }

    public final String getStateName() {
        return this.stateName;
    }

    public final cpb getSubType() {
        return this.subType;
    }

    public final String getSubtext() {
        return this.subtext;
    }

    public final dpb getType() {
        return this.type;
    }

    public int hashCode() {
        int iB = u.b(fbu.a((this.type.hashCode() + fbu.a(fbu.a(Long.hashCode(this.id) * 31, 31, this.name), 31, this.subtext)) * 31, 31, this.algoliaId), 31, this.createdAt);
        cpb cpbVar = this.subType;
        int iHashCode = (iB + (cpbVar == null ? 0 : cpbVar.hashCode())) * 31;
        String str = this.filterAttribute;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        yob.b bVar = this.guideSearchInfo;
        int iHashCode3 = (iHashCode2 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        List<yob.b> list = this.relatedGuides;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.areaType;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.stateName;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.countryName;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        epb epbVar = this.reviewItem;
        int iHashCode8 = (iHashCode7 + (epbVar == null ? 0 : epbVar.hashCode())) * 31;
        yob.c cVar = this.sponsoredListInfo;
        int iHashCode9 = (iHashCode8 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        yob.a aVar = this.exploreCollectionInfo;
        return iHashCode9 + (aVar != null ? aVar.hashCode() : 0);
    }

    public String toString() {
        long j = this.id;
        String str = this.name;
        String str2 = this.subtext;
        dpb dpbVar = this.type;
        String str3 = this.algoliaId;
        long j2 = this.createdAt;
        cpb cpbVar = this.subType;
        String str4 = this.filterAttribute;
        yob.b bVar = this.guideSearchInfo;
        List<yob.b> list = this.relatedGuides;
        String str5 = this.areaType;
        String str6 = this.stateName;
        String str7 = this.countryName;
        epb epbVar = this.reviewItem;
        yob.c cVar = this.sponsoredListInfo;
        yob.a aVar = this.exploreCollectionInfo;
        StringBuilder sbS = rr4.s(j, "SearchHistoryItem(id=", ", name=", str);
        sbS.append(", subtext=");
        sbS.append(str2);
        sbS.append(", type=");
        sbS.append(dpbVar);
        cy3.s(sbS, ", algoliaId=", str3, ", createdAt=");
        sbS.append(j2);
        sbS.append(", subType=");
        sbS.append(cpbVar);
        sbS.append(", filterAttribute=");
        sbS.append(str4);
        sbS.append(", guideSearchInfo=");
        sbS.append(bVar);
        sbS.append(", relatedGuides=");
        sbS.append(list);
        sbS.append(", areaType=");
        sbS.append(str5);
        rr4.B(sbS, ", stateName=", str6, ", countryName=", str7);
        sbS.append(", reviewItem=");
        sbS.append(epbVar);
        sbS.append(", sponsoredListInfo=");
        sbS.append(cVar);
        sbS.append(", exploreCollectionInfo=");
        sbS.append(aVar);
        sbS.append(")");
        return sbS.toString();
    }

    public b3v(long j, String str, String str2, dpb dpbVar, String str3, long j2, cpb cpbVar, String str4, yob.b bVar, List<yob.b> list, String str5, String str6, String str7, epb epbVar, yob.c cVar, yob.a aVar) {
        str.getClass();
        str2.getClass();
        dpbVar.getClass();
        str3.getClass();
        this.id = j;
        this.name = str;
        this.subtext = str2;
        this.type = dpbVar;
        this.algoliaId = str3;
        this.createdAt = j2;
        this.subType = cpbVar;
        this.filterAttribute = str4;
        this.guideSearchInfo = bVar;
        this.relatedGuides = list;
        this.areaType = str5;
        this.stateName = str6;
        this.countryName = str7;
        this.reviewItem = epbVar;
        this.sponsoredListInfo = cVar;
        this.exploreCollectionInfo = aVar;
    }
}
