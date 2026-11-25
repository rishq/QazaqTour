package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rf00 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rf00) && Float.compare(12.0f, 12.0f) == 0 && Float.compare(7.0f, 7.0f) == 0 && Float.compare(51.0f, 51.0f) == 0 && Float.compare(22.0f, 22.0f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(22.0f) + h18.b(h18.b(Float.hashCode(12.0f) * 31, 7.0f, 31), 51.0f, 31);
    }

    public final String toString() {
        return "ContentZone(left=12.0, top=7.0, right=51.0, bottom=22.0)";
    }
}
