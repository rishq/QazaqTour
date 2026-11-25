package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zs9 implements bt9 {
    public final rs9 a;
    public final float b;

    public zs9(rs9 rs9Var, float f) {
        rs9Var.getClass();
        this.a = rs9Var;
        this.b = f;
    }

    @Override // defpackage.bt9
    public final rs9 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zs9)) {
            return false;
        }
        zs9 zs9Var = (zs9) obj;
        return this.a == zs9Var.a && Float.compare(this.b, zs9Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Dragging(edge=" + this.a + ", openFraction=" + this.b + ")";
    }
}
