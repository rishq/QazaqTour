package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ.\u0010\f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, d2 = {"Ls9k;", "", "", "", "issueReasons", "issueComment", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "copy", "(Ljava/util/List;Ljava/lang/String;)Ls9k;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getIssueReasons", "Ljava/lang/String;", "getIssueComment", "AllTrails.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class s9k {

    @SerializedName("issueComment")
    private final String issueComment;

    @SerializedName("issueReasons")
    private final List<String> issueReasons;

    public /* synthetic */ s9k(List list, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ s9k copy$default(s9k s9kVar, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = s9kVar.issueReasons;
        }
        if ((i & 2) != 0) {
            str = s9kVar.issueComment;
        }
        return s9kVar.copy(list, str);
    }

    public final List<String> component1() {
        return this.issueReasons;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIssueComment() {
        return this.issueComment;
    }

    public final s9k copy(List<String> issueReasons, String issueComment) {
        return new s9k(issueReasons, issueComment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof s9k)) {
            return false;
        }
        s9k s9kVar = (s9k) other;
        return Intrinsics.f(this.issueReasons, s9kVar.issueReasons) && Intrinsics.f(this.issueComment, s9kVar.issueComment);
    }

    public final String getIssueComment() {
        return this.issueComment;
    }

    public final List<String> getIssueReasons() {
        return this.issueReasons;
    }

    public int hashCode() {
        return ((this.issueReasons == null ? 0 : this.issueReasons.hashCode()) * 31) + (this.issueComment != null ? this.issueComment.hashCode() : 0);
    }

    public String toString() {
        return "MapReportedIssue(issueReasons=" + this.issueReasons + ", issueComment=" + this.issueComment + ")";
    }

    public s9k(List<String> list, String str) {
        this.issueReasons = list;
        this.issueComment = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public s9k() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
