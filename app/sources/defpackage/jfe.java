package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jfe implements sfe {
    public static final jfe b = new jfe();
    public static final mnx c = mnx.INSTANCE;

    @Override // defpackage.bge
    public final nnx b() {
        return c;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof jfe);
    }

    @Override // defpackage.bge
    public final String getSerializedName() {
        return "print_maps";
    }

    public final int hashCode() {
        return 1377922173;
    }

    public final String toString() {
        return "PrintMaps";
    }
}
