package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class woc extends xpc {
    public final long b;
    public final String c;
    public final long d;
    public final Long e;

    public woc(long j, String str, long j2, Long l) {
        super(j);
        this.b = j;
        this.c = str;
        this.d = j2;
        this.e = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof woc)) {
            return false;
        }
        woc wocVar = (woc) obj;
        return this.b == wocVar.b && this.c.equals(wocVar.c) && this.d == wocVar.d && Intrinsics.f(this.e, wocVar.e);
    }

    public final int hashCode() {
        int iB = u.b(fbu.a(Long.hashCode(this.b) * 31, 31, this.c), 31, this.d);
        Long l = this.e;
        return iB + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.b, "AddReviewLinkModel(id=", ", feedPostRemoteId=", vzs.a(this.c));
        u.B(this.d, ", activityMapRemoteId=", ", trailRemoteId=", sbS);
        return h18.m(sbS, this.e, ")");
    }
}
