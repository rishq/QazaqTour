package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pfe implements sfe {
    public static final pfe b = new pfe();
    public static final mnx c = mnx.INSTANCE;

    @Override // defpackage.bge
    public final nnx b() {
        return c;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof pfe);
    }

    @Override // defpackage.bge
    public final String getSerializedName() {
        return "share_elevation_asset";
    }

    public final int hashCode() {
        return 681745067;
    }

    public final String toString() {
        return "ShareElevationAsset";
    }
}
