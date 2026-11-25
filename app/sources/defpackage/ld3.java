package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ld3 {
    public final kd3 a;
    public final jd3 b;
    public final int c;
    public final int d;
    public final int e;
    public final float f;

    public ld3(kd3 kd3Var, jd3 jd3Var) {
        kd3Var.getClass();
        this.a = kd3Var;
        this.b = jd3Var;
        int iIntValue = ((Number) jd3Var.getWidth$infra_ui_bitmap_video().invoke(kd3Var)).intValue();
        this.c = iIntValue;
        int iIntValue2 = ((Number) jd3Var.getHeight$infra_ui_bitmap_video().invoke(kd3Var)).intValue();
        this.d = iIntValue2;
        this.e = kd3Var.getBitrate();
        this.f = iIntValue / iIntValue2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ld3)) {
            return false;
        }
        ld3 ld3Var = (ld3) obj;
        return this.a == ld3Var.a && this.b == ld3Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BitmapVideoFormat(size=" + this.a + ", layout=" + this.b + ")";
    }
}
