package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k9k {
    public final vie a;
    public final long b;
    public final l9k c;
    public final x8k d;
    public final boolean e;
    public final boolean f;
    public final Integer g;

    public k9k(vie vieVar, long j, l9k l9kVar, x8k x8kVar, boolean z, boolean z2, Integer num) {
        l9kVar.getClass();
        this.a = vieVar;
        this.b = j;
        this.c = l9kVar;
        this.d = x8kVar;
        this.e = z;
        this.f = z2;
        this.g = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k9k)) {
            return false;
        }
        k9k k9kVar = (k9k) obj;
        return this.a.equals(k9kVar.a) && z1o.d(this.b, k9kVar.b) && this.c == k9kVar.c && Intrinsics.f(this.d, k9kVar.d) && this.e == k9kVar.e && this.f == k9kVar.f && Intrinsics.f(this.g, k9kVar.g);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + u.b(this.a.hashCode() * 31, 31, this.b)) * 31;
        x8k x8kVar = this.d;
        int iB = jg3.b(jg3.b((iHashCode + (x8kVar == null ? 0 : x8kVar.hashCode())) * 31, 31, this.e), 31, this.f);
        Integer num = this.g;
        return iB + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        String strK = z1o.k(this.b);
        StringBuilder sb = new StringBuilder("MapPressEvent(geoCoordinate=");
        sb.append(this.a);
        sb.append(", screenOffset=");
        sb.append(strK);
        sb.append(", gesture=");
        sb.append(this.c);
        sb.append(", mapPin=");
        sb.append(this.d);
        sb.append(", isCluster=");
        cy3.r(", hasLegacyPathFeature=", ", routeSegmentIndex=", sb, this.e, this.f);
        return jwo.l(sb, this.g, ")");
    }
}
