package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\f\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\n\u001a\u0004\b\u0004\u0010\u000b¨\u0006\r"}, d2 = {"Lk520;", "", "", "Lfet;", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "reviews", "Lj520;", "Lj520;", "()Lj520;", "pageInfo", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class k520 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("trail_reviews")
    private final List<fet> reviews;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("pageInfo")
    private final j520 pageInfo;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final j520 getPageInfo() {
        return this.pageInfo;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getReviews() {
        return this.reviews;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k520)) {
            return false;
        }
        k520 k520Var = (k520) obj;
        return Intrinsics.f(this.reviews, k520Var.reviews) && Intrinsics.f(this.pageInfo, k520Var.pageInfo);
    }

    public final int hashCode() {
        return (this.reviews.hashCode() * 31) + (this.pageInfo == null ? 0 : this.pageInfo.hashCode());
    }

    public final String toString() {
        return "UserReviewsPageResponse(reviews=" + this.reviews + ", pageInfo=" + this.pageInfo + ")";
    }
}
