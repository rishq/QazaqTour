package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0004R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Ldc00;", "", "", "Lec00;", "a", "Ljava/util/List;", "()Ljava/util/List;", "trails", "Ldc00$a;", "b", "Ldc00$a;", "getMeta", "()Ldc00$a;", "meta", "AllTrails.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class dc00 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("trails")
    private final List<ec00> trails;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("meta")
    private final a meta;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006¨\u0006\u0011"}, d2 = {"Ldc00$a;", "", "", "a", "Ljava/lang/String;", "getStatus", "()Ljava/lang/String;", "status", "", "b", "I", "getItems", "()I", "items", "c", "getTimestamp", "timestamp", "AllTrails.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("status")
        private final String status;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("items")
        private final int items;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("timestamp")
        private final String timestamp;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.status, aVar.status) && this.items == aVar.items && Intrinsics.f(this.timestamp, aVar.timestamp);
        }

        public final int hashCode() {
            return this.timestamp.hashCode() + d6e.a(this.items, this.status.hashCode() * 31, 31);
        }

        public final String toString() {
            String str = this.status;
            int i = this.items;
            return u.p(u.s(i, "Meta(status=", str, ", items=", ", timestamp="), this.timestamp, ")");
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getTrails() {
        return this.trails;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dc00)) {
            return false;
        }
        dc00 dc00Var = (dc00) obj;
        return Intrinsics.f(this.trails, dc00Var.trails) && Intrinsics.f(this.meta, dc00Var.meta);
    }

    public final int hashCode() {
        return this.meta.hashCode() + (this.trails.hashCode() * 31);
    }

    public final String toString() {
        return "TrailPageApiCollectionModel(trails=" + this.trails + ", meta=" + this.meta + ")";
    }
}
