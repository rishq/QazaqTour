package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR\u001a\u0010\u0013\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u0012\u0010\f¨\u0006\u0014"}, d2 = {"Ldxi;", "", "", "a", "Ljava/lang/Long;", "getMapRemoteId", "()Ljava/lang/Long;", "mapRemoteId", "", "b", "Ljava/lang/String;", "getStartTime", "()Ljava/lang/String;", "startTime", "c", "getEndTime", "endTime", DateTokenConverter.CONVERTER_KEY, "getActivity", ggz.ACTIVITY, "navigator-liveshare-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class dxi {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("at_map_id")
    private final Long mapRemoteId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("start_time")
    private final String startTime;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("end_time")
    private final String endTime;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName(ggz.ACTIVITY)
    private final String activity;

    public dxi(Long l, String str, String str2, String str3) {
        str.getClass();
        str3.getClass();
        this.mapRemoteId = l;
        this.startTime = str;
        this.endTime = str2;
        this.activity = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dxi)) {
            return false;
        }
        dxi dxiVar = (dxi) obj;
        return Intrinsics.f(this.mapRemoteId, dxiVar.mapRemoteId) && Intrinsics.f(this.startTime, dxiVar.startTime) && Intrinsics.f(this.endTime, dxiVar.endTime) && Intrinsics.f(this.activity, dxiVar.activity);
    }

    public final int hashCode() {
        return this.activity.hashCode() + ((fbu.a((this.mapRemoteId == null ? 0 : this.mapRemoteId.hashCode()) * 31, 31, this.startTime) + (this.endTime != null ? this.endTime.hashCode() : 0)) * 31);
    }

    public final String toString() {
        Long l = this.mapRemoteId;
        String str = this.startTime;
        return rr4.r(hza.g("LiveShareUpdateRequest(mapRemoteId=", l, ", startTime=", str, ", endTime="), this.endTime, ", activity=", this.activity, ")");
    }
}
