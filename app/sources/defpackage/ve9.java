package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\f"}, d2 = {"Lve9;", "", "", "a", "I", "()I", "count", "", "b", "D", "()D", "percentage", "reviews-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class ve9 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("count")
    private final int count;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("percentage")
    private final double percentage;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final double getPercentage() {
        return this.percentage;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ve9)) {
            return false;
        }
        ve9 ve9Var = (ve9) obj;
        return this.count == ve9Var.count && Double.compare(this.percentage, ve9Var.percentage) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.percentage) + (Integer.hashCode(this.count) * 31);
    }

    public final String toString() {
        return "Difficulty(count=" + this.count + ", percentage=" + this.percentage + ")";
    }
}
