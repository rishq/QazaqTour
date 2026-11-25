package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\t\u0010\u0015R\u001a\u0010\u001b\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001e\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\n\u001a\u0004\b\u001d\u0010\fR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\n\u001a\u0004\b\u0013\u0010\fR\u001c\u0010!\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\n\u001a\u0004\b \u0010\fR\u001a\u0010&\u001a\u00020\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010(\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010\n\u001a\u0004\b\u001c\u0010\f¨\u0006)"}, d2 = {"Lkvi;", "", "", "a", "J", "e", "()J", "remoteId", "", "b", "Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "uuid", "c", "Ljava/lang/Long;", "()Ljava/lang/Long;", "atMapId", "Lggz;", DateTokenConverter.CONVERTER_KEY, "Lggz;", "()Lggz;", ggz.ACTIVITY, "", "D", "getCurrentBatteryLevel", "()D", "currentBatteryLevel", "f", "g", "startTime", "endTime", "h", "timeMarkedSafe", "Li2l;", "Li2l;", "getMetadata", "()Li2l;", "metadata", "j", "sessionUrl", "navigator-liveshare-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class kvi {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("id")
    private final long remoteId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("uuid")
    private final String uuid;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("atMapId")
    private final Long atMapId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName(ggz.ACTIVITY)
    private final ggz activity;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @SerializedName("currentBatteryLevel")
    private final double currentBatteryLevel;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @SerializedName("startTime")
    private final String startTime;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @SerializedName("endTime")
    private final String endTime;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @SerializedName("timeMarkedSafe")
    private final String timeMarkedSafe;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @SerializedName("metadata")
    private final i2l metadata;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @SerializedName("sessionUrl")
    private final String sessionUrl;

    public kvi(long j, String str, Long l, ggz ggzVar, double d, String str2, String str3, String str4, i2l i2lVar, String str5) {
        this.remoteId = j;
        this.uuid = str;
        this.atMapId = l;
        this.activity = ggzVar;
        this.currentBatteryLevel = d;
        this.startTime = str2;
        this.endTime = str3;
        this.timeMarkedSafe = str4;
        this.metadata = i2lVar;
        this.sessionUrl = str5;
    }

    public static kvi a(kvi kviVar, ggz ggzVar) {
        long j = kviVar.remoteId;
        String str = kviVar.uuid;
        Long l = kviVar.atMapId;
        double d = kviVar.currentBatteryLevel;
        String str2 = kviVar.startTime;
        String str3 = kviVar.endTime;
        String str4 = kviVar.timeMarkedSafe;
        i2l i2lVar = kviVar.metadata;
        String str5 = kviVar.sessionUrl;
        str.getClass();
        str2.getClass();
        i2lVar.getClass();
        return new kvi(j, str, l, ggzVar, d, str2, str3, str4, i2lVar, str5);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ggz getActivity() {
        return this.activity;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Long getAtMapId() {
        return this.atMapId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getRemoteId() {
        return this.remoteId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kvi)) {
            return false;
        }
        kvi kviVar = (kvi) obj;
        return this.remoteId == kviVar.remoteId && Intrinsics.f(this.uuid, kviVar.uuid) && Intrinsics.f(this.atMapId, kviVar.atMapId) && Intrinsics.f(this.activity, kviVar.activity) && Double.compare(this.currentBatteryLevel, kviVar.currentBatteryLevel) == 0 && Intrinsics.f(this.startTime, kviVar.startTime) && Intrinsics.f(this.endTime, kviVar.endTime) && Intrinsics.f(this.timeMarkedSafe, kviVar.timeMarkedSafe) && Intrinsics.f(this.metadata, kviVar.metadata) && Intrinsics.f(this.sessionUrl, kviVar.sessionUrl);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getSessionUrl() {
        return this.sessionUrl;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getTimeMarkedSafe() {
        return this.timeMarkedSafe;
    }

    public final int hashCode() {
        return ((this.metadata.hashCode() + ((((fbu.a(jg3.a(this.currentBatteryLevel, (((fbu.a(Long.hashCode(this.remoteId) * 31, 31, this.uuid) + (this.atMapId == null ? 0 : this.atMapId.hashCode())) * 31) + (this.activity == null ? 0 : this.activity.hashCode())) * 31, 31), 31, this.startTime) + (this.endTime == null ? 0 : this.endTime.hashCode())) * 31) + (this.timeMarkedSafe == null ? 0 : this.timeMarkedSafe.hashCode())) * 31)) * 31) + (this.sessionUrl != null ? this.sessionUrl.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    public final String toString() {
        long j = this.remoteId;
        String str = this.uuid;
        Long l = this.atMapId;
        ggz ggzVar = this.activity;
        double d = this.currentBatteryLevel;
        String str2 = this.startTime;
        String str3 = this.endTime;
        String str4 = this.timeMarkedSafe;
        i2l i2lVar = this.metadata;
        String str5 = this.sessionUrl;
        StringBuilder sbS = rr4.s(j, "LiveShareSession(remoteId=", ", uuid=", str);
        sbS.append(", atMapId=");
        sbS.append(l);
        sbS.append(", activity=");
        sbS.append(ggzVar);
        jg3.o(sbS, ", currentBatteryLevel=", d, ", startTime=");
        rr4.B(sbS, str2, ", endTime=", str3, ", timeMarkedSafe=");
        sbS.append(str4);
        sbS.append(", metadata=");
        sbS.append(i2lVar);
        sbS.append(", sessionUrl=");
        return u.p(sbS, str5, ")");
    }
}
