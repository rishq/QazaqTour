package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hfe implements vfe {
    public static final hfe b = new hfe();
    public static final mnx c = mnx.INSTANCE;
    public static final c2r d = c2r.PhotoTour;

    @Override // defpackage.vfe
    public final c2r a() {
        return d;
    }

    @Override // defpackage.bge
    public final nnx b() {
        return c;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof hfe);
    }

    @Override // defpackage.bge
    public final String getSerializedName() {
        return "photo_tour";
    }

    public final int hashCode() {
        return -1967845053;
    }

    public final String toString() {
        return "PhotoTour";
    }
}
