package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jri {
    private final String activity;
    private final String dataUid;
    private final String endTime;
    private final long localId;
    private final Long mapRemoteId;
    private final Long remoteId;
    private final String sessionUrl;
    private final String startTime;
    private final String timeMarkedSafe;

    public jri(long j, String str, Long l, Long l2, String str2, String str3, String str4, String str5, String str6) {
        d6e.y(str, str2, str5);
        this.localId = j;
        this.dataUid = str;
        this.remoteId = l;
        this.mapRemoteId = l2;
        this.startTime = str2;
        this.endTime = str3;
        this.timeMarkedSafe = str4;
        this.activity = str5;
        this.sessionUrl = str6;
    }

    public static jri a(jri jriVar, long j, Long l, String str, String str2, String str3, int i) {
        long j2 = (i & 1) != 0 ? jriVar.localId : j;
        String str4 = jriVar.dataUid;
        Long l2 = jriVar.remoteId;
        Long l3 = (i & 8) != 0 ? jriVar.mapRemoteId : l;
        String str5 = (i & 16) != 0 ? jriVar.startTime : str;
        String str6 = (i & 32) != 0 ? jriVar.endTime : str2;
        String str7 = jriVar.timeMarkedSafe;
        String str8 = (i & 128) != 0 ? jriVar.activity : str3;
        String str9 = jriVar.sessionUrl;
        jriVar.getClass();
        str4.getClass();
        str5.getClass();
        str8.getClass();
        return new jri(j2, str4, l2, l3, str5, str6, str7, str8, str9);
    }

    public final String b() {
        return this.activity;
    }

    public final String c() {
        return this.dataUid;
    }

    public final String d() {
        return this.endTime;
    }

    public final long e() {
        return this.localId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jri)) {
            return false;
        }
        jri jriVar = (jri) obj;
        return this.localId == jriVar.localId && Intrinsics.f(this.dataUid, jriVar.dataUid) && Intrinsics.f(this.remoteId, jriVar.remoteId) && Intrinsics.f(this.mapRemoteId, jriVar.mapRemoteId) && Intrinsics.f(this.startTime, jriVar.startTime) && Intrinsics.f(this.endTime, jriVar.endTime) && Intrinsics.f(this.timeMarkedSafe, jriVar.timeMarkedSafe) && Intrinsics.f(this.activity, jriVar.activity) && Intrinsics.f(this.sessionUrl, jriVar.sessionUrl);
    }

    public final Long f() {
        return this.mapRemoteId;
    }

    public final Long g() {
        return this.remoteId;
    }

    public final String h() {
        return this.sessionUrl;
    }

    public final int hashCode() {
        int iA = fbu.a(Long.hashCode(this.localId) * 31, 31, this.dataUid);
        Long l = this.remoteId;
        int iHashCode = (iA + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.mapRemoteId;
        int iA2 = fbu.a((iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31, 31, this.startTime);
        String str = this.endTime;
        int iHashCode2 = (iA2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.timeMarkedSafe;
        int iA3 = fbu.a((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.activity);
        String str3 = this.sessionUrl;
        return iA3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String i() {
        return this.startTime;
    }

    public final String j() {
        return this.timeMarkedSafe;
    }

    public final String toString() {
        long j = this.localId;
        String str = this.dataUid;
        Long l = this.remoteId;
        Long l2 = this.mapRemoteId;
        String str2 = this.startTime;
        String str3 = this.endTime;
        String str4 = this.timeMarkedSafe;
        String str5 = this.activity;
        String str6 = this.sessionUrl;
        StringBuilder sbS = rr4.s(j, "LiveShare(localId=", ", dataUid=", str);
        sbS.append(", remoteId=");
        sbS.append(l);
        sbS.append(", mapRemoteId=");
        sbS.append(l2);
        rr4.B(sbS, ", startTime=", str2, ", endTime=", str3);
        rr4.B(sbS, ", timeMarkedSafe=", str4, ", activity=", str5);
        return u.q(sbS, ", sessionUrl=", str6, ")");
    }
}
