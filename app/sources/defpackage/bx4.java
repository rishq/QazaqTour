package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006R\u001a\u0010\f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\r"}, d2 = {"Lbx4;", "", "", "Lmw4;", "a", "Ljava/util/List;", "()Ljava/util/List;", "collaborators", "Ldx4;", "b", "Ldx4;", "()Ldx4;", "pageInfo", "AllTrails.cmty:cmty-collab-lists-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class bx4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("collaborators")
    private final List<mw4> collaborators;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("pageInfo")
    private final dx4 pageInfo;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getCollaborators() {
        return this.collaborators;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final dx4 getPageInfo() {
        return this.pageInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bx4)) {
            return false;
        }
        bx4 bx4Var = (bx4) obj;
        return Intrinsics.f(this.collaborators, bx4Var.collaborators) && Intrinsics.f(this.pageInfo, bx4Var.pageInfo);
    }

    public final int hashCode() {
        return this.pageInfo.hashCode() + (this.collaborators.hashCode() * 31);
    }

    public final String toString() {
        return "CollaboratorPageApiModel(collaborators=" + this.collaborators + ", pageInfo=" + this.pageInfo + ")";
    }
}
