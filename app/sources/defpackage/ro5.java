package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\u000b¨\u0006 "}, d2 = {"Lro5;", "", "", "uid", "", "latitude", "longitude", "reportedAt", "<init>", "(Ljava/lang/String;DDLjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()D", "component3", "component4", "copy", "(Ljava/lang/String;DDLjava/lang/String;)Lro5;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUid", "D", "getLatitude", "getLongitude", "getReportedAt", "AllTrails.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class ro5 {

    @SerializedName("latitude")
    @iuj
    private final double latitude;

    @SerializedName("longitude")
    @iuj
    private final double longitude;

    @SerializedName("reported_at")
    @iuj
    private final String reportedAt;

    @SerializedName("at_attribute_uid")
    @iuj
    private final String uid;

    public ro5(String str, double d, double d2, String str2) {
        str.getClass();
        str2.getClass();
        this.uid = str;
        this.latitude = d;
        this.longitude = d2;
        this.reportedAt = str2;
    }

    public static /* synthetic */ ro5 copy$default(ro5 ro5Var, String str, double d, double d2, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ro5Var.uid;
        }
        if ((i & 2) != 0) {
            d = ro5Var.latitude;
        }
        if ((i & 4) != 0) {
            d2 = ro5Var.longitude;
        }
        if ((i & 8) != 0) {
            str2 = ro5Var.reportedAt;
        }
        String str3 = str2;
        return ro5Var.copy(str, d, d2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getReportedAt() {
        return this.reportedAt;
    }

    public final ro5 copy(String uid, double latitude, double longitude, String reportedAt) {
        uid.getClass();
        reportedAt.getClass();
        return new ro5(uid, latitude, longitude, reportedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ro5)) {
            return false;
        }
        ro5 ro5Var = (ro5) other;
        return Intrinsics.f(this.uid, ro5Var.uid) && Double.compare(this.latitude, ro5Var.latitude) == 0 && Double.compare(this.longitude, ro5Var.longitude) == 0 && Intrinsics.f(this.reportedAt, ro5Var.reportedAt);
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final String getReportedAt() {
        return this.reportedAt;
    }

    public final String getUid() {
        return this.uid;
    }

    public int hashCode() {
        return this.reportedAt.hashCode() + jg3.a(this.longitude, jg3.a(this.latitude, this.uid.hashCode() * 31, 31), 31);
    }

    public String toString() {
        String str = this.uid;
        double d = this.latitude;
        double d2 = this.longitude;
        String str2 = this.reportedAt;
        StringBuilder sb = new StringBuilder("ConditionReportResponse(uid=");
        sb.append(str);
        sb.append(", latitude=");
        sb.append(d);
        jg3.o(sb, ", longitude=", d2, ", reportedAt=");
        return u.p(sb, str2, ")");
    }
}
