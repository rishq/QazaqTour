package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\r"}, d2 = {"Lget;", "", "", "a", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "difficulty", "", "", "b", "Ljava/util/List;", "()Ljava/util/List;", "difficultyChipUids", "reviews-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class get {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("difficulty")
    private final Integer difficulty;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("difficultyChipUids")
    private final List<String> difficultyChipUids;

    public get(Integer num, List list) {
        this.difficulty = num;
        this.difficultyChipUids = list;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getDifficulty() {
        return this.difficulty;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getDifficultyChipUids() {
        return this.difficultyChipUids;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof get)) {
            return false;
        }
        get getVar = (get) obj;
        return Intrinsics.f(this.difficulty, getVar.difficulty) && Intrinsics.f(this.difficultyChipUids, getVar.difficultyChipUids);
    }

    public final int hashCode() {
        return ((this.difficulty == null ? 0 : this.difficulty.hashCode()) * 31) + (this.difficultyChipUids != null ? this.difficultyChipUids.hashCode() : 0);
    }

    public final String toString() {
        return "Review(difficulty=" + this.difficulty + ", difficultyChipUids=" + this.difficultyChipUids + ")";
    }
}
