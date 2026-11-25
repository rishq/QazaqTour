package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\f"}, d2 = {"Lftq;", "", "", "a", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "displayCount", "", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "paginationMessage", "shared-poi-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class ftq {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("displayCount")
    private final Integer displayCount;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("paginationMessage")
    private final String paginationMessage;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getDisplayCount() {
        return this.displayCount;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getPaginationMessage() {
        return this.paginationMessage;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ftq)) {
            return false;
        }
        ftq ftqVar = (ftq) obj;
        return Intrinsics.f(this.displayCount, ftqVar.displayCount) && Intrinsics.f(this.paginationMessage, ftqVar.paginationMessage);
    }

    public final int hashCode() {
        return ((this.displayCount == null ? 0 : this.displayCount.hashCode()) * 31) + (this.paginationMessage != null ? this.paginationMessage.hashCode() : 0);
    }

    public final String toString() {
        return "PoisDisplayHintsResponse(displayCount=" + this.displayCount + ", paginationMessage=" + this.paginationMessage + ")";
    }
}
