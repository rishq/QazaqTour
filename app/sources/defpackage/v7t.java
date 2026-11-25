package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v7t {
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final Long e;

    public v7t(long j, Long l, String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
        this.e = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v7t)) {
            return false;
        }
        v7t v7tVar = (v7t) obj;
        return Intrinsics.f(this.a, v7tVar.a) && Intrinsics.f(this.b, v7tVar.b) && this.c == v7tVar.c && Intrinsics.f(this.d, v7tVar.d) && this.e.equals(v7tVar.e);
    }

    public final int hashCode() {
        int iB = u.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return this.e.hashCode() + ((iB + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("RequestStartData(url=", this.a, ", httpMethod=", this.b, ", sdkClockStartTime=");
        jg3.j(this.c, ", traceparent=", this.d, sbW);
        sbW.append(", timeoutMs=");
        sbW.append(this.e);
        sbW.append(")");
        return sbW.toString();
    }
}
