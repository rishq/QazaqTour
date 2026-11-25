package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wfe implements vfe {
    public static final wfe b = new wfe();
    public static final mnx c = mnx.INSTANCE;
    public static final c2r d = c2r.TrailFlyover;

    @Override // defpackage.vfe
    public final c2r a() {
        return d;
    }

    @Override // defpackage.bge
    public final nnx b() {
        return c;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof wfe);
    }

    @Override // defpackage.bge
    public final String getSerializedName() {
        return "trail_flyover";
    }

    public final int hashCode() {
        return -1734092120;
    }

    public final String toString() {
        return "TrailFlyover";
    }
}
