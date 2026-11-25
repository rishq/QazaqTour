package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j800 implements x3f {
    public final float a;
    public final float b;
    public final uoy c;
    public final uoy d;
    public final int e;
    public final int f;
    public final float g;
    public final float h;

    public j800(float f, float f2, uoy uoyVar, uoy uoyVar2, int i, int i2) {
        this.a = f;
        this.b = f2;
        this.c = uoyVar;
        this.d = uoyVar2;
        this.e = i;
        this.f = i2;
        this.g = f;
        this.h = f2;
    }

    @Override // defpackage.x3f
    public final float b() {
        return this.g;
    }

    @Override // defpackage.x3f
    public final float c() {
        return this.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j800)) {
            return false;
        }
        j800 j800Var = (j800) obj;
        return Float.compare(this.a, j800Var.a) == 0 && Float.compare(this.b, j800Var.b) == 0 && this.c.equals(j800Var.c) && this.d.equals(j800Var.d) && this.e == j800Var.e && this.f == j800Var.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + d6e.a(this.e, (this.d.hashCode() + ((this.c.hashCode() + h18.b(Float.hashCode(this.a) * 31, this.b, 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbU = rr4.u("TrailGalleryTourPoint(distanceToMeters=", this.a, ", elevationMeters=", this.b, ", distance=");
        sbU.append(this.c);
        sbU.append(", elevation=");
        sbU.append(this.d);
        sbU.append(", index=");
        return rr4.g(this.e, this.f, ", photoIndex=", ")", sbU);
    }
}
