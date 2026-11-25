package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class rcc implements scc {
    public static final rcc INSTANCE = new rcc();
    public static final /* synthetic */ xvh a = myh.a(f2i.PUBLICATION, new jyb(10));

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof rcc);
    }

    public final int hashCode() {
        return 1406586594;
    }

    public final egh serializer() {
        return (egh) a.getValue();
    }

    public final String toString() {
        return "FailedToClaimWebRetentionDiscount";
    }
}
