package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lr15;", "", "", "a", "Ljava/lang/String;", "getComment", "()Ljava/lang/String;", "comment", "", "b", "Ljava/util/List;", "getChips", "()Ljava/util/List;", "chips", "AllTrails:explore-report-issue-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class r15 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("comment")
    private final String comment;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("chips")
    private final List<String> chips;

    public r15(String str, List list) {
        str.getClass();
        this.comment = str;
        this.chips = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r15)) {
            return false;
        }
        r15 r15Var = (r15) obj;
        return Intrinsics.f(this.comment, r15Var.comment) && Intrinsics.f(this.chips, r15Var.chips);
    }

    public final int hashCode() {
        return (this.comment.hashCode() * 31) + (this.chips == null ? 0 : this.chips.hashCode());
    }

    public final String toString() {
        return coi.h("Comment(comment=", this.comment, ", chips=", this.chips, ")");
    }
}
