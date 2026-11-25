package defpackage;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class uri {
    public static final a Companion = new a(null);
    private static final uri NONE = new uri(-1, "", -1L, null, "", null, null, "", null);
    private final String activityUid;
    private final String dataUid;
    private final String endTime;
    private final long id;
    private final Long mapRemoteId;
    private final Long remoteId;
    private final String sessionUrl;
    private final String startTime;
    private final String timeMarkedSafe;

    public uri(long j, String str, Long l, Long l2, String str2, String str3, String str4, String str5, String str6) {
        d6e.y(str, str2, str5);
        this.id = j;
        this.dataUid = str;
        this.remoteId = l;
        this.mapRemoteId = l2;
        this.startTime = str2;
        this.endTime = str3;
        this.timeMarkedSafe = str4;
        this.activityUid = str5;
        this.sessionUrl = str6;
    }

    public static /* synthetic */ uri copy$default(uri uriVar, long j, String str, Long l, Long l2, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            j = uriVar.id;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = uriVar.dataUid;
        }
        String str7 = str;
        if ((i & 4) != 0) {
            l = uriVar.remoteId;
        }
        return uriVar.copy(j2, str7, l, (i & 8) != 0 ? uriVar.mapRemoteId : l2, (i & 16) != 0 ? uriVar.startTime : str2, (i & 32) != 0 ? uriVar.endTime : str3, (i & 64) != 0 ? uriVar.timeMarkedSafe : str4, (i & 128) != 0 ? uriVar.activityUid : str5, (i & 256) != 0 ? uriVar.sessionUrl : str6);
    }

    public final long component1() {
        return this.id;
    }

    public final String component2() {
        return this.dataUid;
    }

    public final Long component3() {
        return this.remoteId;
    }

    public final Long component4() {
        return this.mapRemoteId;
    }

    public final String component5() {
        return this.startTime;
    }

    public final String component6() {
        return this.endTime;
    }

    public final String component7() {
        return this.timeMarkedSafe;
    }

    public final String component8() {
        return this.activityUid;
    }

    public final String component9() {
        return this.sessionUrl;
    }

    public final uri copy(long j, String str, Long l, Long l2, String str2, String str3, String str4, String str5, String str6) {
        str.getClass();
        str2.getClass();
        str5.getClass();
        return new uri(j, str, l, l2, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uri)) {
            return false;
        }
        uri uriVar = (uri) obj;
        return this.id == uriVar.id && Intrinsics.f(this.dataUid, uriVar.dataUid) && Intrinsics.f(this.remoteId, uriVar.remoteId) && Intrinsics.f(this.mapRemoteId, uriVar.mapRemoteId) && Intrinsics.f(this.startTime, uriVar.startTime) && Intrinsics.f(this.endTime, uriVar.endTime) && Intrinsics.f(this.timeMarkedSafe, uriVar.timeMarkedSafe) && Intrinsics.f(this.activityUid, uriVar.activityUid) && Intrinsics.f(this.sessionUrl, uriVar.sessionUrl);
    }

    public final String getActivityUid() {
        return this.activityUid;
    }

    public final String getDataUid() {
        return this.dataUid;
    }

    public final String getEndTime() {
        return this.endTime;
    }

    public final long getId() {
        return this.id;
    }

    public final Long getMapRemoteId() {
        return this.mapRemoteId;
    }

    public final Long getRemoteId() {
        return this.remoteId;
    }

    public final String getSessionUrl() {
        return this.sessionUrl;
    }

    public final String getStartTime() {
        return this.startTime;
    }

    public final String getTimeMarkedSafe() {
        return this.timeMarkedSafe;
    }

    public int hashCode() {
        int iA = fbu.a(Long.hashCode(this.id) * 31, 31, this.dataUid);
        Long l = this.remoteId;
        int iHashCode = (iA + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.mapRemoteId;
        int iA2 = fbu.a((iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31, 31, this.startTime);
        String str = this.endTime;
        int iHashCode2 = (iA2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.timeMarkedSafe;
        int iA3 = fbu.a((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.activityUid);
        String str3 = this.sessionUrl;
        return iA3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        long j = this.id;
        String str = this.dataUid;
        Long l = this.remoteId;
        Long l2 = this.mapRemoteId;
        String str2 = this.startTime;
        String str3 = this.endTime;
        String str4 = this.timeMarkedSafe;
        String str5 = this.activityUid;
        String str6 = this.sessionUrl;
        StringBuilder sbS = rr4.s(j, "LiveShareEntity(id=", ", dataUid=", str);
        sbS.append(", remoteId=");
        sbS.append(l);
        sbS.append(", mapRemoteId=");
        sbS.append(l2);
        rr4.B(sbS, ", startTime=", str2, ", endTime=", str3);
        rr4.B(sbS, ", timeMarkedSafe=", str4, ", activityUid=", str5);
        return u.q(sbS, ", sessionUrl=", str6, ")");
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final uri getNONE() {
            return uri.NONE;
        }

        private a() {
        }
    }
}
