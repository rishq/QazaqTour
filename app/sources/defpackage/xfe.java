package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xfe implements sfe {
    public static final xfe b = new xfe();
    public static final mnx c = mnx.INSTANCE;

    @Override // defpackage.bge
    public final nnx b() {
        return c;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof xfe);
    }

    @Override // defpackage.bge
    public final String getSerializedName() {
        return "trail_visitations";
    }

    public final int hashCode() {
        return -1331611766;
    }

    public final String toString() {
        return "TrailVisitations";
    }
}
