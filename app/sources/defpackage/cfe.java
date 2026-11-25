package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cfe implements sfe {
    public static final cfe b = new cfe();
    public static final lnx c = lnx.INSTANCE;

    @Override // defpackage.bge
    public final nnx b() {
        return c;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof cfe);
    }

    @Override // defpackage.bge
    public final String getSerializedName() {
        return "map_overlays_multi_select";
    }

    public final int hashCode() {
        return -1824932408;
    }

    public final String toString() {
        return "MultipleMapOverlays";
    }
}
