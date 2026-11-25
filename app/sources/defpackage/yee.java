package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yee implements sfe {
    public static final yee b = new yee();
    public static final lnx c = lnx.INSTANCE;

    @Override // defpackage.bge
    public final nnx b() {
        return c;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof yee);
    }

    @Override // defpackage.bge
    public final String getSerializedName() {
        return "lidar_hillshade_layer";
    }

    public final int hashCode() {
        return -780962987;
    }

    public final String toString() {
        return "LidarHillshadeOverlay";
    }
}
