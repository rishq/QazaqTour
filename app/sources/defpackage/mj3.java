package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mj3 {
    public final Exception a;

    public mj3(Exception exc) {
        this.a = exc;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mj3) && this.a.equals(((mj3) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() - 1048329989;
    }

    public final String toString() {
        return "BoundsLayerError(tag=BoundsLayer, message=Error getting features from geometryJson, e=" + this.a + ")";
    }
}
