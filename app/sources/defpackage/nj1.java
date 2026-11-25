package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nj1 extends IllegalStateException {
    public static final nj1 b = new nj1();

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof nj1);
    }

    public final int hashCode() {
        return 1447832850;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return "NoConnection";
    }
}
