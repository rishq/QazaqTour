package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class ndo implements pdo {
    public static final ndo INSTANCE = new ndo();
    public static final /* synthetic */ xvh a = myh.a(f2i.PUBLICATION, new c3n(20));

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof ndo);
    }

    public final int hashCode() {
        return 1810550641;
    }

    public final egh serializer() {
        return (egh) a.getValue();
    }

    public final String toString() {
        return "Landmark";
    }
}
