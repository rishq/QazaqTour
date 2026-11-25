package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bfe implements sfe {
    public static final bfe b = new bfe();
    public static final mnx c = mnx.INSTANCE;

    @Override // defpackage.bge
    public final nnx b() {
        return c;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof bfe);
    }

    @Override // defpackage.bge
    public final String getSerializedName() {
        return "member_deals";
    }

    public final int hashCode() {
        return -1080360346;
    }

    public final String toString() {
        return "MemberDeals";
    }
}
