package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qee implements bge {
    public static final qee b = new qee();
    public static final mnx c = mnx.INSTANCE;
    public static final a2r d = a2r.CachedOfflineMaps;

    @Override // defpackage.bge
    public final nnx b() {
        return c;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof qee);
    }

    @Override // defpackage.bge
    public final String getSerializedName() {
        return "cached_offline_maps";
    }

    public final int hashCode() {
        return -546680527;
    }

    public final String toString() {
        return "CachedOfflineMaps";
    }
}
