package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ot2 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public ot2(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ot2) {
            ot2 ot2Var = (ot2) obj;
            if (Float.floatToIntBits(this.a) == Float.floatToIntBits(ot2Var.a) && Float.floatToIntBits(this.b) == Float.floatToIntBits(ot2Var.b) && Float.floatToIntBits(this.c) == Float.floatToIntBits(ot2Var.c) && Float.floatToIntBits(this.d) == Float.floatToIntBits(ot2Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.d) ^ ((((((Float.floatToIntBits(this.a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.b)) * 1000003) ^ Float.floatToIntBits(this.c)) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImmutableZoomState{zoomRatio=");
        sb.append(this.a);
        sb.append(", maxZoomRatio=");
        sb.append(this.b);
        sb.append(", minZoomRatio=");
        sb.append(this.c);
        sb.append(", linearZoom=");
        return cy3.g(this.d, "}", sb);
    }
}
