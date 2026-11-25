package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0003\u0010\u0011R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\t\u0010\u0011¨\u0006\u0015"}, d2 = {"Lj520;", "", "", "a", "I", "getItemCount", "()I", "itemCount", "", "b", "Z", "getHasNextPage", "()Z", "hasNextPage", "", "c", "Ljava/lang/String;", "()Ljava/lang/String;", "nextCursor", DateTokenConverter.CONVERTER_KEY, "prevCursor", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class j520 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("itemCount")
    private final int itemCount;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("hasNextPage")
    private final boolean hasNextPage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("nextCursor")
    private final String nextCursor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("prevCursor")
    private final String prevCursor;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getNextCursor() {
        return this.nextCursor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getPrevCursor() {
        return this.prevCursor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j520)) {
            return false;
        }
        j520 j520Var = (j520) obj;
        return this.itemCount == j520Var.itemCount && this.hasNextPage == j520Var.hasNextPage && Intrinsics.f(this.nextCursor, j520Var.nextCursor) && Intrinsics.f(this.prevCursor, j520Var.prevCursor);
    }

    public final int hashCode() {
        return ((jg3.b(Integer.hashCode(this.itemCount) * 31, 31, this.hasNextPage) + (this.nextCursor == null ? 0 : this.nextCursor.hashCode())) * 31) + (this.prevCursor != null ? this.prevCursor.hashCode() : 0);
    }

    public final String toString() {
        int i = this.itemCount;
        boolean z = this.hasNextPage;
        String str = this.nextCursor;
        String str2 = this.prevCursor;
        StringBuilder sb = new StringBuilder("UserReviewsPageInfo(itemCount=");
        sb.append(i);
        sb.append(", hasNextPage=");
        sb.append(z);
        sb.append(", nextCursor=");
        return rr4.r(sb, str, ", prevCursor=", str2, ")");
    }
}
