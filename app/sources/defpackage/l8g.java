package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l8g extends cm60 {
    public final int x;

    public l8g(int i) {
        this.x = i;
    }

    public final int V() {
        return this.x;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l8g) && this.x == ((l8g) obj).x;
    }

    public final int hashCode() {
        return Integer.hashCode(this.x);
    }

    public final String toString() {
        return d6e.h(this.x, "ResourceId(resourceId=", ")");
    }
}
