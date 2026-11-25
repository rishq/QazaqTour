package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class z2f {
    public final m2f a;
    public final boolean b;
    public final Double c;
    public final Long d;
    public final boolean e;

    public z2f(m2f m2fVar, boolean z, Double d, Long l, boolean z2) {
        m2fVar.getClass();
        this.a = m2fVar;
        this.b = z;
        this.c = d;
        this.d = l;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z2f)) {
            return false;
        }
        z2f z2fVar = (z2f) obj;
        return this.a == z2fVar.a && this.b == z2fVar.b && Intrinsics.f(this.c, z2fVar.c) && Intrinsics.f(this.d, z2fVar.d) && this.e == z2fVar.e;
    }

    public final int hashCode() {
        int iB = jg3.b(this.a.hashCode() * 31, 31, this.b);
        Double d = this.c;
        int iHashCode = (iB + (d == null ? 0 : d.hashCode())) * 31;
        Long l = this.d;
        return Boolean.hashCode(this.e) + ((iHashCode + (l != null ? l.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GpsStatusViewState(status=");
        sb.append(this.a);
        sb.append(", isVisible=");
        sb.append(this.b);
        sb.append(", accuracyMeters=");
        sb.append(this.c);
        sb.append(", lastLocationElapsedRealtimeNanos=");
        sb.append(this.d);
        sb.append(", isMetric=");
        return u.m(")", sb, this.e);
    }
}
