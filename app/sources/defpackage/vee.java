package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vee implements sfe {
    public static final vee b = new vee();
    public static final mnx c = mnx.INSTANCE;

    @Override // defpackage.bge
    public final nnx b() {
        return c;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof vee);
    }

    @Override // defpackage.bge
    public final String getSerializedName() {
        return "fall_foliage";
    }

    public final int hashCode() {
        return -336498025;
    }

    public final String toString() {
        return "FallFoliage";
    }
}
