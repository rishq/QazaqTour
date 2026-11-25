package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Ll36;", "", "Ldvg;", "status", "<init>", "(Ldvg;)V", "component1", "()Ldvg;", "copy", "(Ldvg;)Ll36;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ldvg;", "getStatus", "QazaqTour.cmty:cmty-connections-service"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class l36 {

    @SerializedName("status")
    private final dvg status;

    public l36(dvg dvgVar) {
        dvgVar.getClass();
        this.status = dvgVar;
    }

    public static /* synthetic */ l36 copy$default(l36 l36Var, dvg dvgVar, int i, Object obj) {
        if ((i & 1) != 0) {
            dvgVar = l36Var.status;
        }
        return l36Var.copy(dvgVar);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final dvg getStatus() {
        return this.status;
    }

    public final l36 copy(dvg status) {
        status.getClass();
        return new l36(status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof l36) && this.status == ((l36) other).status;
    }

    public final dvg getStatus() {
        return this.status;
    }

    public int hashCode() {
        return this.status.hashCode();
    }

    public String toString() {
        return "ConnectionsFormUploadResult(status=" + this.status + ")";
    }
}
