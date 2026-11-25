package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zfe implements sfe {
    public static final zfe b = new zfe();
    public static final lnx c = lnx.INSTANCE;

    @Override // defpackage.bge
    public final nnx b() {
        return c;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof zfe);
    }

    @Override // defpackage.bge
    public final String getSerializedName() {
        return "us_public_lands_layer";
    }

    public final int hashCode() {
        return -589695334;
    }

    public final String toString() {
        return "UsPublicLands";
    }
}
