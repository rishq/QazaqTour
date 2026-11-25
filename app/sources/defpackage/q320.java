package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0005R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005¨\u0006\u000b"}, d2 = {"Lq320;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "displayText", "b", "c", "listUrl", "imageUrl", "QazaqTour:user-lists-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class q320 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("displayText")
    private final String displayText;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("pageUrl")
    private final String listUrl;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("imageUrl")
    private final String imageUrl;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDisplayText() {
        return this.displayText;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getListUrl() {
        return this.listUrl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q320)) {
            return false;
        }
        q320 q320Var = (q320) obj;
        return Intrinsics.f(this.displayText, q320Var.displayText) && Intrinsics.f(this.listUrl, q320Var.listUrl) && Intrinsics.f(this.imageUrl, q320Var.imageUrl);
    }

    public final int hashCode() {
        return ((((this.displayText == null ? 0 : this.displayText.hashCode()) * 31) + (this.listUrl == null ? 0 : this.listUrl.hashCode())) * 31) + (this.imageUrl != null ? this.imageUrl.hashCode() : 0);
    }

    public final String toString() {
        String str = this.displayText;
        String str2 = this.listUrl;
        return u.p(rr4.w("UserListShareableLinkApiModel(displayText=", str, ", listUrl=", str2, ", imageUrl="), this.imageUrl, ")");
    }
}
