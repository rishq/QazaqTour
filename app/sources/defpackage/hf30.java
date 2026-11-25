package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class hf30 {
    public final float a;

    public hf30(float f) {
        this.a = f;
    }

    public final float a(long j) {
        return cb60.D(j) * 1.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof hf30) {
            return Float.compare(1.0f, 1.0f) == 0 && Float.compare(this.a, ((hf30) obj).a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.a) + (Float.hashCode(1.0f) * 31);
    }

    public final String toString() {
        return u.i("ZoomRange(minZoomAsRatioOfBaseZoom=1.0, maxZoomAsRatioOfSize=", this.a, ")");
    }
}
