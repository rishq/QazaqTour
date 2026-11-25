package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class jnx implements onx {
    public static final jnx INSTANCE = new jnx();
    public static final /* synthetic */ xvh b = myh.a(f2i.PUBLICATION, new ekx(7));

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(onx onxVar) {
        return Z(onxVar);
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof jnx);
    }

    @Override // defpackage.onx
    public final String getSerializedName() {
        return "base";
    }

    public final int hashCode() {
        return 663225696;
    }

    public final egh serializer() {
        return (egh) b.getValue();
    }

    public final String toString() {
        return "Free";
    }
}
