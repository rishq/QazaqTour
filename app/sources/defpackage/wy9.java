package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006¨\u0006\b"}, d2 = {"Lwy9;", "", "", "Luy9;", "a", "Ljava/util/Set;", "()Ljava/util/Set;", "editGroups", "AllTrails:explore-report-issue-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class wy9 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("editGroups")
    private final Set<uy9> editGroups;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Set getEditGroups() {
        return this.editGroups;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wy9) && Intrinsics.f(this.editGroups, ((wy9) obj).editGroups);
    }

    public final int hashCode() {
        return this.editGroups.hashCode();
    }

    public final String toString() {
        return "EditGroupResponse(editGroups=" + this.editGroups + ")";
    }
}
