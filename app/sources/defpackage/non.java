package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class non {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public non(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof non)) {
            return false;
        }
        non nonVar = (non) obj;
        return Float.compare(this.a, nonVar.a) == 0 && Float.compare(this.b, nonVar.b) == 0 && Float.compare(this.c, nonVar.c) == 0 && Float.compare(this.d, nonVar.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + h18.b(h18.b(Float.hashCode(this.a) * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sbU = rr4.u("ObservationImageCropSpec(x=", this.a, ", y=", this.b, ", width=");
        sbU.append(this.c);
        sbU.append(", height=");
        sbU.append(this.d);
        sbU.append(")");
        return sbU.toString();
    }
}
