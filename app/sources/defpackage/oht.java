package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u0003\u0010\n¨\u0006\f"}, d2 = {"Loht;", "", "Lget;", "a", "Lget;", "b", "()Lget;", "review", "Ljf9;", "Ljf9;", "()Ljf9;", "difficultyChips", "reviews-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class oht {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("review")
    private final get review;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("difficultyChips")
    private final jf9 difficultyChips = null;

    public oht(get getVar) {
        this.review = getVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final jf9 getDifficultyChips() {
        return this.difficultyChips;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final get getReview() {
        return this.review;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oht)) {
            return false;
        }
        oht ohtVar = (oht) obj;
        return Intrinsics.f(this.review, ohtVar.review) && Intrinsics.f(this.difficultyChips, ohtVar.difficultyChips);
    }

    public final int hashCode() {
        return ((this.review == null ? 0 : this.review.hashCode()) * 31) + (this.difficultyChips != null ? this.difficultyChips.hashCode() : 0);
    }

    public final String toString() {
        return "ReviewDifficultyResponse(review=" + this.review + ", difficultyChips=" + this.difficultyChips + ")";
    }
}
