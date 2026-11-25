package defpackage;

import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\u000b"}, d2 = {"Ljt4;", "", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", LinkHeader.Parameters.Title, "description", "c", LinkHeader.Parameters.Type, "QazaqTour.cmty:cmty-collab-lists-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class jt4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName(LinkHeader.Parameters.Title)
    private final String title;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("description")
    private final String description;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName(LinkHeader.Parameters.Type)
    private final String type;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jt4)) {
            return false;
        }
        jt4 jt4Var = (jt4) obj;
        return Intrinsics.f(this.title, jt4Var.title) && Intrinsics.f(this.description, jt4Var.description) && Intrinsics.f(this.type, jt4Var.type);
    }

    public final int hashCode() {
        return ((((this.title == null ? 0 : this.title.hashCode()) * 31) + (this.description == null ? 0 : this.description.hashCode())) * 31) + (this.type != null ? this.type.hashCode() : 0);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.description;
        return u.p(rr4.w("CollabListAlertDialogApiModel(title=", str, ", description=", str2, ", type="), this.type, ")");
    }
}
