package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000bJ\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u0019"}, d2 = {"Lg26;", "", "", "hasNextPage", "", "itemCount", "<init>", "(ZI)V", "component1", "()Z", "component2", "()I", "copy", "(ZI)Lg26;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getHasNextPage", "I", "getItemCount", "AllTrails.cmty:cmty-connections-service"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class g26 {

    @SerializedName("hasNextPage")
    private final boolean hasNextPage;

    @SerializedName("itemCount")
    private final int itemCount;

    public g26(boolean z, int i) {
        this.hasNextPage = z;
        this.itemCount = i;
    }

    public static /* synthetic */ g26 copy$default(g26 g26Var, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = g26Var.hasNextPage;
        }
        if ((i2 & 2) != 0) {
            i = g26Var.itemCount;
        }
        return g26Var.copy(z, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getHasNextPage() {
        return this.hasNextPage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getItemCount() {
        return this.itemCount;
    }

    public final g26 copy(boolean hasNextPage, int itemCount) {
        return new g26(hasNextPage, itemCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof g26)) {
            return false;
        }
        g26 g26Var = (g26) other;
        return this.hasNextPage == g26Var.hasNextPage && this.itemCount == g26Var.itemCount;
    }

    public final boolean getHasNextPage() {
        return this.hasNextPage;
    }

    public final int getItemCount() {
        return this.itemCount;
    }

    public int hashCode() {
        return Integer.hashCode(this.itemCount) + (Boolean.hashCode(this.hasNextPage) * 31);
    }

    public String toString() {
        return "ConnectionPageInfo(hasNextPage=" + this.hasNextPage + ", itemCount=" + this.itemCount + ")";
    }
}
