package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lav {
    public final float a;
    public final float b;
    public final float c;

    public lav(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lav)) {
            return false;
        }
        lav lavVar = (lav) obj;
        return Float.compare(this.a, lavVar.a) == 0 && Float.compare(this.b, lavVar.b) == 0 && Float.compare(this.c, lavVar.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + h18.b(Float.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        return cy3.g(this.c, ")", rr4.u("Blend(outgoingAlpha=", this.a, ", incomingAlpha=", this.b, ", heightFraction="));
    }
}
