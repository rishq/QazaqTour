package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sz20 {
    public final float a;
    public final long b;

    public sz20(long j, float f) {
        this.a = f;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof sz20) {
            sz20 sz20Var = (sz20) obj;
            return Float.compare(this.a, sz20Var.a) == 0 && this.b == sz20Var.b;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "GradientStep(offset=" + this.a + ", color=" + d6e.j(this.b, "RgbColor(value=", ")") + ")";
    }
}
