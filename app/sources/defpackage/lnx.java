package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class lnx implements nnx {
    public static final lnx INSTANCE = new lnx();
    public static final short b;
    public static final /* synthetic */ xvh c;

    static {
        mnx.INSTANCE.getClass();
        b = (short) 200;
        c = myh.a(f2i.PUBLICATION, new ekx((byte) 8));
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(onx onxVar) {
        return Z(onxVar);
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof lnx);
    }

    @Override // defpackage.onx
    public final String getSerializedName() {
        return "peak";
    }

    public final int hashCode() {
        return -2085394134;
    }

    @Override // defpackage.nnx
    public final int p0() {
        return b;
    }

    public final egh serializer() {
        return (egh) c.getValue();
    }

    public final String toString() {
        return "Peak";
    }
}
