package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hvd {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hvd) && Float.compare(0.33f, 0.33f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(0.33f);
    }

    public final String toString() {
        return "FractionalThreshold(fraction=0.33)";
    }
}
