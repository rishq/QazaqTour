package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class mnx implements nnx {
    public static final mnx INSTANCE = new mnx();
    public static final /* synthetic */ xvh b = myh.a(f2i.PUBLICATION, new ekx(9));

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(onx onxVar) {
        return Z(onxVar);
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof mnx);
    }

    @Override // defpackage.onx
    public final String getSerializedName() {
        return "plus";
    }

    public final int hashCode() {
        return -2085386779;
    }

    @Override // defpackage.nnx
    public final int p0() {
        return 100;
    }

    public final egh serializer() {
        return (egh) b.getValue();
    }

    public final String toString() {
        return "Plus";
    }
}
