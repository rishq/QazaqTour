package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vb10 {
    public final float a;
    public final float b;

    public vb10(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vb10)) {
            return false;
        }
        vb10 vb10Var = (vb10) obj;
        return Float.compare(this.a, vb10Var.a) == 0 && Float.compare(this.b, vb10Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "UnitTick(offset=" + this.a + ", unitValue=" + this.b + ")";
    }
}
