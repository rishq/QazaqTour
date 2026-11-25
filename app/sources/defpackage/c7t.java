package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class c7t {
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final Integer e;
    public final Long f;
    public final Long g;
    public final String h;
    public final String i;
    public final String j;

    public c7t(String str, String str2, long j, long j2, Integer num, Long l, Long l2, String str3, String str4, String str5, int i) {
        l = (i & 32) != 0 ? null : l;
        l2 = (i & 64) != 0 ? null : l2;
        str3 = (i & 128) != 0 ? null : str3;
        str4 = (i & 256) != 0 ? null : str4;
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = num;
        this.f = l;
        this.g = l2;
        this.h = str3;
        this.i = str4;
        this.j = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c7t)) {
            return false;
        }
        c7t c7tVar = (c7t) obj;
        return this.a.equals(c7tVar.a) && Intrinsics.f(this.b, c7tVar.b) && this.c == c7tVar.c && this.d == c7tVar.d && Intrinsics.f(this.e, c7tVar.e) && Intrinsics.f(this.f, c7tVar.f) && Intrinsics.f(this.g, c7tVar.g) && Intrinsics.f(this.h, c7tVar.h) && Intrinsics.f(this.i, c7tVar.i) && Intrinsics.f(this.j, c7tVar.j);
    }

    public final int hashCode() {
        int iB = u.b(u.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        Integer num = this.e;
        int iHashCode = (iB + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.f;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.g;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.h;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.i;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.j;
        return ((((iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31) - 1015101340) * 31) + 1532707101;
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("RequestEndData(id=", this.a, ", url=", this.b, ", sdkClockStartTime=");
        sbW.append(this.c);
        u.B(this.d, ", sdkClockEndTime=", ", statusCode=", sbW);
        sbW.append(this.e);
        sbW.append(", bytesSent=");
        sbW.append(this.f);
        sbW.append(", bytesReceived=");
        h18.s(sbW, this.g, ", errorType=", this.h, ", errorMessage=");
        return rr4.r(sbW, this.i, ", traceId=", this.j, ", userAgentName=okhttp, userAgentVersion=4.12.0)");
    }
}
