package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class t7o extends bg8 {
    public final long d;

    public t7o(long j) {
        super(d6e.i(j, "trail_blue_dot_lat_"), (byte) 6);
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t7o) && this.d == ((t7o) obj).d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d);
    }

    public final String toString() {
        return d6e.j(this.d, "Latitude(mapId=", ")");
    }
}
