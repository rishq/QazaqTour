package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0005R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005R\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\u000b\u0010\u0005¨\u0006\r"}, d2 = {"Lbf9;", "", "Lve9;", "a", "Lve9;", "()Lve9;", "easyDifficulty", "b", "c", "moderateDifficulty", "hardDifficulty", DateTokenConverter.CONVERTER_KEY, "strenuousDifficulty", "reviews-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class bf9 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("easy")
    private final ve9 easyDifficulty;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("moderate")
    private final ve9 moderateDifficulty;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("hard")
    private final ve9 hardDifficulty;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("strenuous")
    private final ve9 strenuousDifficulty;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ve9 getEasyDifficulty() {
        return this.easyDifficulty;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ve9 getHardDifficulty() {
        return this.hardDifficulty;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final ve9 getModerateDifficulty() {
        return this.moderateDifficulty;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final ve9 getStrenuousDifficulty() {
        return this.strenuousDifficulty;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bf9)) {
            return false;
        }
        bf9 bf9Var = (bf9) obj;
        return Intrinsics.f(this.easyDifficulty, bf9Var.easyDifficulty) && Intrinsics.f(this.moderateDifficulty, bf9Var.moderateDifficulty) && Intrinsics.f(this.hardDifficulty, bf9Var.hardDifficulty) && Intrinsics.f(this.strenuousDifficulty, bf9Var.strenuousDifficulty);
    }

    public final int hashCode() {
        return this.strenuousDifficulty.hashCode() + ((this.hardDifficulty.hashCode() + ((this.moderateDifficulty.hashCode() + (this.easyDifficulty.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "DifficultyBreakdown(easyDifficulty=" + this.easyDifficulty + ", moderateDifficulty=" + this.moderateDifficulty + ", hardDifficulty=" + this.hardDifficulty + ", strenuousDifficulty=" + this.strenuousDifficulty + ")";
    }
}
