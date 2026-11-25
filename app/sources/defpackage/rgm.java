package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rgm {
    public static final rgm a = new rgm();

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof rgm);
    }

    public final int hashCode() {
        return ta20.r.hashCode() + ((ta20.q.hashCode() + ((ta20.p.hashCode() + ((ta20.o.hashCode() + ((ta20.n.hashCode() + ((ta20.m.hashCode() + ((ta20.l.hashCode() + (ta20.k.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "NavigatorMapLayerSlots(routeLine=" + ta20.k + ", recordedTrack=" + ta20.l + ", trailingLine=" + ta20.m + ", routeEndpoints=" + ta20.n + ", recordingEndpoints=" + ta20.o + ", photoPins=" + ta20.p + ", elevationScrubMarker=" + ta20.q + ", overlayScrubPin=" + ta20.r + ")";
    }
}
