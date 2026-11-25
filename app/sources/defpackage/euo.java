package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0003\u0010\u0010R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0010¨\u0006\u0015"}, d2 = {"Leuo;", "", "", "a", "Ljava/lang/Boolean;", "getHasNextPage", "()Ljava/lang/Boolean;", "hasNextPage", "", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "nextCursor", "", "c", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "itemCount", DateTokenConverter.CONVERTER_KEY, "getTotalItemCount", "totalItemCount", "reviews-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class euo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("hasNextPage")
    private final Boolean hasNextPage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("nextCursor")
    private final String nextCursor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("itemCount")
    private final Integer itemCount;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("totalItemCount")
    private final Integer totalItemCount;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getItemCount() {
        return this.itemCount;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getNextCursor() {
        return this.nextCursor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof euo)) {
            return false;
        }
        euo euoVar = (euo) obj;
        return Intrinsics.f(this.hasNextPage, euoVar.hasNextPage) && Intrinsics.f(this.nextCursor, euoVar.nextCursor) && Intrinsics.f(this.itemCount, euoVar.itemCount) && Intrinsics.f(this.totalItemCount, euoVar.totalItemCount);
    }

    public final int hashCode() {
        return ((((((this.hasNextPage == null ? 0 : this.hasNextPage.hashCode()) * 31) + (this.nextCursor == null ? 0 : this.nextCursor.hashCode())) * 31) + (this.itemCount == null ? 0 : this.itemCount.hashCode())) * 31) + (this.totalItemCount != null ? this.totalItemCount.hashCode() : 0);
    }

    public final String toString() {
        return "PageInfo(hasNextPage=" + this.hasNextPage + ", nextCursor=" + this.nextCursor + ", itemCount=" + this.itemCount + ", totalItemCount=" + this.totalItemCount + ")";
    }
}
