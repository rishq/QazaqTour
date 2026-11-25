package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J@\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0010J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b \u0010\u0010¨\u0006!"}, d2 = {"Lvd3;", "", "", "itemCount", "", "hasNextPage", "", "nextCursor", "prevCursor", "<init>", "(Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/Boolean;", "component3", "()Ljava/lang/String;", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lvd3;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getItemCount", "Ljava/lang/Boolean;", "getHasNextPage", "Ljava/lang/String;", "getNextCursor", "getPrevCursor", "QazaqTour.cmty:cmty-reactions-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class vd3 {

    @SerializedName("hasNextPage")
    private final Boolean hasNextPage;

    @SerializedName("itemCount")
    private final Integer itemCount;

    @SerializedName("nextCursor")
    private final String nextCursor;

    @SerializedName("prevCursor")
    private final String prevCursor;

    public vd3(Integer num, Boolean bool, String str, String str2) {
        this.itemCount = num;
        this.hasNextPage = bool;
        this.nextCursor = str;
        this.prevCursor = str2;
    }

    public static /* synthetic */ vd3 copy$default(vd3 vd3Var, Integer num, Boolean bool, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = vd3Var.itemCount;
        }
        if ((i & 2) != 0) {
            bool = vd3Var.hasNextPage;
        }
        if ((i & 4) != 0) {
            str = vd3Var.nextCursor;
        }
        if ((i & 8) != 0) {
            str2 = vd3Var.prevCursor;
        }
        return vd3Var.copy(num, bool, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getItemCount() {
        return this.itemCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getHasNextPage() {
        return this.hasNextPage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNextCursor() {
        return this.nextCursor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrevCursor() {
        return this.prevCursor;
    }

    public final vd3 copy(Integer itemCount, Boolean hasNextPage, String nextCursor, String prevCursor) {
        return new vd3(itemCount, hasNextPage, nextCursor, prevCursor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof vd3)) {
            return false;
        }
        vd3 vd3Var = (vd3) other;
        return Intrinsics.f(this.itemCount, vd3Var.itemCount) && Intrinsics.f(this.hasNextPage, vd3Var.hasNextPage) && Intrinsics.f(this.nextCursor, vd3Var.nextCursor) && Intrinsics.f(this.prevCursor, vd3Var.prevCursor);
    }

    public final Boolean getHasNextPage() {
        return this.hasNextPage;
    }

    public final Integer getItemCount() {
        return this.itemCount;
    }

    public final String getNextCursor() {
        return this.nextCursor;
    }

    public final String getPrevCursor() {
        return this.prevCursor;
    }

    public int hashCode() {
        return ((((((this.itemCount == null ? 0 : this.itemCount.hashCode()) * 31) + (this.hasNextPage == null ? 0 : this.hasNextPage.hashCode())) * 31) + (this.nextCursor == null ? 0 : this.nextCursor.hashCode())) * 31) + (this.prevCursor != null ? this.prevCursor.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.itemCount;
        Boolean bool = this.hasNextPage;
        String str = this.nextCursor;
        String str2 = this.prevCursor;
        StringBuilder sb = new StringBuilder("BlazesCommentPageInfo(itemCount=");
        sb.append(num);
        sb.append(", hasNextPage=");
        sb.append(bool);
        sb.append(", nextCursor=");
        return rr4.r(sb, str, ", prevCursor=", str2, ")");
    }
}
