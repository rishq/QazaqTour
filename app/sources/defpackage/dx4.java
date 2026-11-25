package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\nR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0011\u001a\u0004\b\f\u0010\u0012¨\u0006\u0015"}, d2 = {"Ldx4;", "", "", "a", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "hasNextPage", "", "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "itemCount", "c", "e", "totalItemCount", "", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "()Ljava/lang/String;", "prevCursor", "nextCursor", "AllTrails.cmty:cmty-collab-lists-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class dx4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("hasNextPage")
    private final Boolean hasNextPage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("itemCount")
    private final Integer itemCount;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("totalItemCount")
    private final Integer totalItemCount;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("prevCursor")
    private final String prevCursor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @SerializedName("nextCursor")
    private final String nextCursor;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Boolean getHasNextPage() {
        return this.hasNextPage;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Integer getItemCount() {
        return this.itemCount;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getNextCursor() {
        return this.nextCursor;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getPrevCursor() {
        return this.prevCursor;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Integer getTotalItemCount() {
        return this.totalItemCount;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dx4)) {
            return false;
        }
        dx4 dx4Var = (dx4) obj;
        return Intrinsics.f(this.hasNextPage, dx4Var.hasNextPage) && Intrinsics.f(this.itemCount, dx4Var.itemCount) && Intrinsics.f(this.totalItemCount, dx4Var.totalItemCount) && Intrinsics.f(this.prevCursor, dx4Var.prevCursor) && Intrinsics.f(this.nextCursor, dx4Var.nextCursor);
    }

    public final int hashCode() {
        return ((((((((this.hasNextPage == null ? 0 : this.hasNextPage.hashCode()) * 31) + (this.itemCount == null ? 0 : this.itemCount.hashCode())) * 31) + (this.totalItemCount == null ? 0 : this.totalItemCount.hashCode())) * 31) + (this.prevCursor == null ? 0 : this.prevCursor.hashCode())) * 31) + (this.nextCursor != null ? this.nextCursor.hashCode() : 0);
    }

    public final String toString() {
        Boolean bool = this.hasNextPage;
        Integer num = this.itemCount;
        Integer num2 = this.totalItemCount;
        String str = this.prevCursor;
        String str2 = this.nextCursor;
        StringBuilder sb = new StringBuilder("CollaboratorPageInfoApiModel(hasNextPage=");
        sb.append(bool);
        sb.append(", itemCount=");
        sb.append(num);
        sb.append(", totalItemCount=");
        h18.r(sb, num2, ", prevCursor=", str, ", nextCursor=");
        return u.p(sb, str2, ")");
    }
}
