package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0013\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\n\u0010\u001b¨\u0006\u001d"}, d2 = {"Ldst;", "", "", "Lbmt;", "a", "Ljava/util/List;", "e", "()Ljava/util/List;", "reviews", "Lest;", "b", "Lest;", "c", "()Lest;", "facets", "", "I", "f", "()I", "totalReviewsCount", "Leuo;", DateTokenConverter.CONVERTER_KEY, "Leuo;", "()Leuo;", "pageInfo", "Lra5;", "Lra5;", "()Lra5;", "communityRating", "reviews-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class dst {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("trail_reviews")
    private final List<bmt> reviews;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("facets")
    private final est facets;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("exclusiveMaximum")
    private final int totalReviewsCount;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("pageInfo")
    private final euo pageInfo;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @SerializedName("communityRating")
    private final ra5 communityRating;

    public dst(ArrayList arrayList, est estVar, int i, euo euoVar, ra5 ra5Var) {
        this.reviews = arrayList;
        this.facets = estVar;
        this.totalReviewsCount = i;
        this.pageInfo = euoVar;
        this.communityRating = ra5Var;
    }

    public static dst a(dst dstVar, ArrayList arrayList) {
        return new dst(arrayList, dstVar.facets, dstVar.totalReviewsCount, dstVar.pageInfo, dstVar.communityRating);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ra5 getCommunityRating() {
        return this.communityRating;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final est getFacets() {
        return this.facets;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final euo getPageInfo() {
        return this.pageInfo;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final List getReviews() {
        return this.reviews;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dst)) {
            return false;
        }
        dst dstVar = (dst) obj;
        return Intrinsics.f(this.reviews, dstVar.reviews) && Intrinsics.f(this.facets, dstVar.facets) && this.totalReviewsCount == dstVar.totalReviewsCount && Intrinsics.f(this.pageInfo, dstVar.pageInfo) && Intrinsics.f(this.communityRating, dstVar.communityRating);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getTotalReviewsCount() {
        return this.totalReviewsCount;
    }

    public final int hashCode() {
        return ((d6e.a(this.totalReviewsCount, (((this.reviews == null ? 0 : this.reviews.hashCode()) * 31) + (this.facets == null ? 0 : this.facets.hashCode())) * 31, 31) + (this.pageInfo == null ? 0 : this.pageInfo.hashCode())) * 31) + (this.communityRating != null ? this.communityRating.hashCode() : 0);
    }

    public final String toString() {
        return "ReviewsCollectionResponse(reviews=" + this.reviews + ", facets=" + this.facets + ", totalReviewsCount=" + this.totalReviewsCount + ", pageInfo=" + this.pageInfo + ", communityRating=" + this.communityRating + ")";
    }
}
