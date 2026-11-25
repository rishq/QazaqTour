package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pqq {
    public final long a;
    public final b40.a b;
    public final long c;

    public pqq(long j, b40.a aVar, long j2) {
        this.a = j;
        this.b = aVar;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pqq)) {
            return false;
        }
        pqq pqqVar = (pqq) obj;
        return v30.b(this.a, pqqVar.a) && Intrinsics.f(this.b, pqqVar.b) && b40.c.m32equalsimpl0(this.c, pqqVar.c);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        b40.a aVar = this.b;
        return b40.c.m33hashCodeimpl(this.c) + ((iHashCode + (aVar == null ? 0 : b40.a.m26hashCodeimpl(aVar.m28unboximpl()))) * 31);
    }

    public final String toString() {
        String strD = v30.d(this.a);
        String strM34toStringimpl = b40.c.m34toStringimpl(this.c);
        StringBuilder sb = new StringBuilder("PoiSettings(trailId=");
        sb.append(strD);
        sb.append(", customRouteCanonicalId=");
        sb.append(this.b);
        sb.append(", mapLocalId=");
        return u.p(sb, strM34toStringimpl, ")");
    }
}
