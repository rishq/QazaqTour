package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ:\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n¨\u0006\u001d"}, d2 = {"Lmb10;", "", "", "distance", "pace", "elevation", "avgSpeed", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lmb10;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDistance", "getPace", "getElevation", "getAvgSpeed", "AllTrails.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class mb10 {

    @SerializedName("avg_speed")
    private final String avgSpeed;
    private final String distance;
    private final String elevation;
    private final String pace;

    public mb10(String str, String str2, String str3, String str4) {
        d6e.y(str, str2, str3);
        this.distance = str;
        this.pace = str2;
        this.elevation = str3;
        this.avgSpeed = str4;
    }

    public static /* synthetic */ mb10 copy$default(mb10 mb10Var, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mb10Var.distance;
        }
        if ((i & 2) != 0) {
            str2 = mb10Var.pace;
        }
        if ((i & 4) != 0) {
            str3 = mb10Var.elevation;
        }
        if ((i & 8) != 0) {
            str4 = mb10Var.avgSpeed;
        }
        return mb10Var.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDistance() {
        return this.distance;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPace() {
        return this.pace;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getElevation() {
        return this.elevation;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAvgSpeed() {
        return this.avgSpeed;
    }

    public final mb10 copy(String distance, String pace, String elevation, String avgSpeed) {
        distance.getClass();
        pace.getClass();
        elevation.getClass();
        return new mb10(distance, pace, elevation, avgSpeed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof mb10)) {
            return false;
        }
        mb10 mb10Var = (mb10) other;
        return Intrinsics.f(this.distance, mb10Var.distance) && Intrinsics.f(this.pace, mb10Var.pace) && Intrinsics.f(this.elevation, mb10Var.elevation) && Intrinsics.f(this.avgSpeed, mb10Var.avgSpeed);
    }

    public final String getAvgSpeed() {
        return this.avgSpeed;
    }

    public final String getDistance() {
        return this.distance;
    }

    public final String getElevation() {
        return this.elevation;
    }

    public final String getPace() {
        return this.pace;
    }

    public int hashCode() {
        return fbu.a(fbu.a(this.distance.hashCode() * 31, 31, this.pace), 31, this.elevation) + (this.avgSpeed == null ? 0 : this.avgSpeed.hashCode());
    }

    public String toString() {
        String str = this.distance;
        String str2 = this.pace;
        return rr4.r(rr4.w("UnitInfo(distance=", str, ", pace=", str2, ", elevation="), this.elevation, ", avgSpeed=", this.avgSpeed, ")");
    }
}
