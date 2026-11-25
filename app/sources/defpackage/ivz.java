package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ivz {
    public final float a;
    public final float b;
    public final float c;

    public ivz(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ivz)) {
            return false;
        }
        ivz ivzVar = (ivz) obj;
        return fp9.b(this.a, ivzVar.a) && Float.compare(this.b, ivzVar.b) == 0 && Float.compare(this.c, ivzVar.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + h18.b(Float.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        String strC = fp9.c(this.a);
        StringBuilder sb = new StringBuilder("Scrim(height=");
        sb.append(strC);
        sb.append(", alpha=");
        sb.append(this.b);
        sb.append(", fadeStartFraction=");
        return cy3.g(this.c, ")", sb);
    }
}
