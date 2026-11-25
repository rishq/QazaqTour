package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0003\u0010\u0015¨\u0006\u0017"}, d2 = {"Lmw4;", "", "Lfx4;", "a", "Lfx4;", DateTokenConverter.CONVERTER_KEY, "()Lfx4;", "user", "", "Lxw4;", "b", "Ljava/util/List;", "()Ljava/util/List;", "links", "Lzw4;", "c", "Lzw4;", "()Lzw4;", "metadata", "Lf06;", "Lf06;", "()Lf06;", "connection", "QazaqTour.cmty:cmty-collab-lists-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class mw4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("user")
    private final fx4 user;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("links")
    private final List<xw4> links;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("metadata")
    private final zw4 metadata;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("connection")
    private final f06 connection;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final f06 getConnection() {
        return this.connection;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getLinks() {
        return this.links;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final zw4 getMetadata() {
        return this.metadata;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final fx4 getUser() {
        return this.user;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mw4)) {
            return false;
        }
        mw4 mw4Var = (mw4) obj;
        return Intrinsics.f(this.user, mw4Var.user) && Intrinsics.f(this.links, mw4Var.links) && Intrinsics.f(this.metadata, mw4Var.metadata) && Intrinsics.f(this.connection, mw4Var.connection);
    }

    public final int hashCode() {
        return ((((((this.user == null ? 0 : this.user.hashCode()) * 31) + (this.links == null ? 0 : this.links.hashCode())) * 31) + (this.metadata == null ? 0 : this.metadata.hashCode())) * 31) + (this.connection != null ? this.connection.hashCode() : 0);
    }

    public final String toString() {
        return "CollaboratorApiModel(user=" + this.user + ", links=" + this.links + ", metadata=" + this.metadata + ", connection=" + this.connection + ")";
    }
}
