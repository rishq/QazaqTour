package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wvq {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;

    public wvq(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
        this.g = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wvq)) {
            return false;
        }
        wvq wvqVar = (wvq) obj;
        return Float.compare(this.a, wvqVar.a) == 0 && Float.compare(this.b, wvqVar.b) == 0 && Float.compare(this.c, wvqVar.c) == 0 && Float.compare(this.d, wvqVar.d) == 0 && Float.compare(this.e, wvqVar.e) == 0 && Float.compare(this.f, wvqVar.f) == 0 && Float.compare(this.g, wvqVar.g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.g) + h18.b(h18.b(h18.b(h18.b(h18.b(Float.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31);
    }

    public final String toString() {
        StringBuilder sbU = rr4.u("PopoverDimensPx(width=", this.a, ", height=", this.b, ", arrowWidth=");
        sbU.append(this.c);
        sbU.append(", curveWidth=");
        sbU.append(this.d);
        sbU.append(", arrowHeight=");
        sbU.append(this.e);
        sbU.append(", curveHeight=");
        sbU.append(this.f);
        sbU.append(", cornerRadius=");
        return cy3.g(this.g, ")", sbU);
    }
}
