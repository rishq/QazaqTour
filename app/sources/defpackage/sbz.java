package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sbz {
    public final long a;
    public final long b;
    public final b40.a c;
    public final v30 d;
    public final long e;
    public final long f;
    public final long g;
    public final String h;
    public final rdz i;

    public sbz(long j, long j2, b40.a aVar, v30 v30Var, long j3, long j4, long j5, String str, rdz rdzVar) {
        this.a = j;
        this.b = j2;
        this.c = aVar;
        this.d = v30Var;
        this.e = j3;
        this.f = j4;
        this.g = j5;
        this.h = str;
        this.i = rdzVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sbz)) {
            return false;
        }
        sbz sbzVar = (sbz) obj;
        return wu9.d(this.a, sbzVar.a) && b40.c.m32equalsimpl0(this.b, sbzVar.b) && Intrinsics.f(this.c, sbzVar.c) && Intrinsics.f(this.d, sbzVar.d) && wu9.d(this.e, sbzVar.e) && wu9.d(this.f, sbzVar.f) && wu9.d(this.g, sbzVar.g) && Intrinsics.f(this.h, sbzVar.h) && Intrinsics.f(this.i, sbzVar.i);
    }

    public final int hashCode() {
        vu9 vu9Var = wu9.c;
        int iM33hashCodeimpl = (b40.c.m33hashCodeimpl(this.b) + (Long.hashCode(this.a) * 31)) * 31;
        b40.a aVar = this.c;
        int iM26hashCodeimpl = (iM33hashCodeimpl + (aVar == null ? 0 : b40.a.m26hashCodeimpl(aVar.m28unboximpl()))) * 31;
        v30 v30Var = this.d;
        int iB = u.b(u.b(u.b((iM26hashCodeimpl + (v30Var == null ? 0 : Long.hashCode(v30Var.a))) * 31, 31, this.e), 31, this.f), 31, this.g);
        String str = this.h;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        rdz rdzVar = this.i;
        return iHashCode + (rdzVar != null ? rdzVar.hashCode() : 0);
    }

    public final String toString() {
        String strR = wu9.r(this.a);
        String strM34toStringimpl = b40.c.m34toStringimpl(this.b);
        String strR2 = wu9.r(this.e);
        String strR3 = wu9.r(this.f);
        String strR4 = wu9.r(this.g);
        StringBuilder sbW = rr4.w("PendingBackgroundTermination(navigatorSessionTimestamp=", strR, ", mapLocalId=", strM34toStringimpl, ", mapRemoteId=");
        sbW.append(this.c);
        sbW.append(", trailRemoteId=");
        sbW.append(this.d);
        sbW.append(", timeSinceLastPoint=");
        rr4.B(sbW, strR2, ", systemUptime=", strR3, ", lastTrackPointTime=");
        rr4.B(sbW, strR4, ", activityType=", this.h, ", exitReason=");
        sbW.append(this.i);
        sbW.append(")");
        return sbW.toString();
    }
}
