package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mee implements pee {
    public static final mee b = new mee();
    public static final mnx c = mnx.INSTANCE;
    public static final z1r d = z1r.AdvancedConditions;

    @Override // defpackage.pee
    public final z1r a() {
        return d;
    }

    @Override // defpackage.bge
    public final nnx b() {
        return c;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof mee);
    }

    @Override // defpackage.bge
    public final String getSerializedName() {
        return "advanced_conditions";
    }

    public final int hashCode() {
        return -1753737471;
    }

    public final String toString() {
        return "AdvancedConditions";
    }
}
