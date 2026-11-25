package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class if30 {
    public final float a;
    public final hf30 b;

    public if30(int i) {
        float f = (i & 1) != 0 ? 2.0f : 3.0f;
        this.a = f;
        this.b = new hf30(f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof if30) && Float.compare(this.a, ((if30) obj).a) == 0;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return u.i("ZoomSpec(maxZoomFactor=", this.a, ", preventOverOrUnderZoom=true)");
    }
}
