package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR\u001a\u0010\u0013\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u0012\u0010\fR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0015\u0010\f¨\u0006\u0017"}, d2 = {"Lnri;", "", "", "a", "Ljava/lang/Long;", "getMapRemoteId", "()Ljava/lang/Long;", "mapRemoteId", "", "b", "Ljava/lang/String;", "getStartTime", "()Ljava/lang/String;", "startTime", "c", "getEndTime", "endTime", DateTokenConverter.CONVERTER_KEY, "getActivity", ggz.ACTIVITY, "e", "getTimezoneIdentifier", "timezoneIdentifier", "navigator-liveshare-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class nri {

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

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @SerializedName("timezone_identifier")
    private final String timezoneIdentifier;

    public nri(Long l, String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.mapRemoteId = l;
        this.startTime = str;
        this.endTime = null;
        this.activity = str2;
        this.timezoneIdentifier = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nri)) {
            return false;
        }
        nri nriVar = (nri) obj;
        return Intrinsics.f(this.mapRemoteId, nriVar.mapRemoteId) && Intrinsics.f(this.startTime, nriVar.startTime) && Intrinsics.f(this.endTime, nriVar.endTime) && Intrinsics.f(this.activity, nriVar.activity) && Intrinsics.f(this.timezoneIdentifier, nriVar.timezoneIdentifier);
    }

    public final int hashCode() {
        return fbu.a((fbu.a((this.mapRemoteId == null ? 0 : this.mapRemoteId.hashCode()) * 31, 31, this.startTime) + (this.endTime == null ? 0 : this.endTime.hashCode())) * 31, 31, this.activity) + (this.timezoneIdentifier != null ? this.timezoneIdentifier.hashCode() : 0);
    }

    public final String toString() {
        Long l = this.mapRemoteId;
        String str = this.startTime;
        String str2 = this.endTime;
        String str3 = this.activity;
        String str4 = this.timezoneIdentifier;
        StringBuilder sbG = hza.g("LiveShareCreateRequest(mapRemoteId=", l, ", startTime=", str, ", endTime=");
        rr4.B(sbG, str2, ", activity=", str3, ", timezoneIdentifier=");
        return u.p(sbG, str4, ")");
    }
}
