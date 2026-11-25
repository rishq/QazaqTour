package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ufe implements sfe {
    public static final ufe b = new ufe();
    public static final mnx c = mnx.INSTANCE;

    @Override // defpackage.bge
    public final nnx b() {
        return c;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof ufe);
    }

    @Override // defpackage.bge
    public final String getSerializedName() {
        return "three_d_map";
    }

    public final int hashCode() {
        return 1615600303;
    }

    public final String toString() {
        return "ThreeDMap";
    }
}
