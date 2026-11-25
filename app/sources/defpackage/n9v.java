package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n9v implements q9v {
    public final float a;

    public n9v(int i, float f) {
        this.a = (i & 2) != 0 ? 0.0f : f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n9v) {
            return Float.compare(1.0f, 1.0f) == 0 && fp9.b(this.a, ((n9v) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.a) + (Float.hashCode(1.0f) * 31);
    }

    public final String toString() {
        return d6e.B("Scroll(fraction=1.0, topMargin=", fp9.c(this.a), ")");
    }
}
