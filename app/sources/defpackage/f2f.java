package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class f2f {
    public final m2f a;
    public final Double b;
    public final long c;

    public f2f(m2f m2fVar, Double d, long j) {
        m2fVar.getClass();
        this.a = m2fVar;
        this.b = d;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f2f)) {
            return false;
        }
        f2f f2fVar = (f2f) obj;
        return this.a == f2fVar.a && Intrinsics.f(this.b, f2fVar.b) && this.c == f2fVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Double d = this.b;
        return Long.hashCode(this.c) + ((iHashCode + (d == null ? 0 : d.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GpsFrame(status=");
        sb.append(this.a);
        sb.append(", accuracyMeters=");
        sb.append(this.b);
        sb.append(", elapsedNanos=");
        return d6e.r(sb, ")", this.c);
    }
}
