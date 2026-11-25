package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tee implements pee {
    public static final tee b = new tee();
    public static final lnx c = lnx.INSTANCE;
    public static final z1r d = z1r.CustomRoutes;

    @Override // defpackage.pee
    public final z1r a() {
        return d;
    }

    @Override // defpackage.bge
    public final nnx b() {
        return c;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof tee);
    }

    @Override // defpackage.bge
    public final String getSerializedName() {
        return "build_your_own_trail";
    }

    public final int hashCode() {
        return 2054096354;
    }

    public final String toString() {
        return "CustomRoutes";
    }
}
