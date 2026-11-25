package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class efe implements sfe {
    public static final efe b = new efe();
    public static final lnx c = lnx.INSTANCE;

    @Override // defpackage.bge
    public final nnx b() {
        return c;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof efe);
    }

    @Override // defpackage.bge
    public final String getSerializedName() {
        return "os_great_britain_layer";
    }

    public final int hashCode() {
        return 1387747175;
    }

    public final String toString() {
        return "OsGreatBritainOverlay";
    }
}
