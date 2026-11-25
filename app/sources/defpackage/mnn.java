package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mnn {
    public final zun a;
    public final vie b;
    public final long c;

    public mnn(zun zunVar, vie vieVar, long j) {
        this.a = zunVar;
        this.b = vieVar;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mnn)) {
            return false;
        }
        mnn mnnVar = (mnn) obj;
        return Intrinsics.f(this.a, mnnVar.a) && Intrinsics.f(this.b, mnnVar.b) && this.c == mnnVar.c;
    }

    public final int hashCode() {
        zun zunVar = this.a;
        int iHashCode = (zunVar == null ? 0 : zunVar.hashCode()) * 31;
        vie vieVar = this.b;
        return Long.hashCode(this.c) + ((iHashCode + (vieVar != null ? vieVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ObservationDetails(trail=");
        sb.append(this.a);
        sb.append(", coordinates=");
        sb.append(this.b);
        sb.append(", datetimeMillis=");
        return d6e.r(sb, ")", this.c);
    }
}
