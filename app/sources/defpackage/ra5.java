package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0003\u0010\u000bR\u001a\u0010\u0010\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\t\u0010\u000f¨\u0006\u0011"}, d2 = {"Lra5;", "", "", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "displayDifficulty", "", "b", "D", "()D", "averageDifficultyPercentage", "Lbf9;", "Lbf9;", "()Lbf9;", "difficultyBreakdown", "reviews-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class ra5 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("displayDifficulty")
    private final String displayDifficulty;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("averageDifficultyPercentage")
    private final double averageDifficultyPercentage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("difficultyBreakdown")
    private final bf9 difficultyBreakdown;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final double getAverageDifficultyPercentage() {
        return this.averageDifficultyPercentage;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final bf9 getDifficultyBreakdown() {
        return this.difficultyBreakdown;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDisplayDifficulty() {
        return this.displayDifficulty;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ra5)) {
            return false;
        }
        ra5 ra5Var = (ra5) obj;
        return Intrinsics.f(this.displayDifficulty, ra5Var.displayDifficulty) && Double.compare(this.averageDifficultyPercentage, ra5Var.averageDifficultyPercentage) == 0 && Intrinsics.f(this.difficultyBreakdown, ra5Var.difficultyBreakdown);
    }

    public final int hashCode() {
        return this.difficultyBreakdown.hashCode() + jg3.a(this.averageDifficultyPercentage, this.displayDifficulty.hashCode() * 31, 31);
    }

    public final String toString() {
        return "CommunityRating(displayDifficulty=" + this.displayDifficulty + ", averageDifficultyPercentage=" + this.averageDifficultyPercentage + ", difficultyBreakdown=" + this.difficultyBreakdown + ")";
    }
}
