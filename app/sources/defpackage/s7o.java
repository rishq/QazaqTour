package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s7o extends bg8 {
    public final long d;

    public s7o(long j) {
        super(d6e.i(j, "trail_blue_dot_distance_"), (byte) 6);
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s7o) && this.d == ((s7o) obj).d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d);
    }

    public final String toString() {
        return d6e.j(this.d, "DistanceOnTrail(mapId=", ")");
    }
}
