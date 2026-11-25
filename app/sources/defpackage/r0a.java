package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class r0a {
    public final float a;
    public final float b;
    public final f3f c;
    public final int d;
    public final int e;

    public r0a(float f, float f2, f3f f3fVar, int i, int i2) {
        this.a = f;
        this.b = f2;
        this.c = f3fVar;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0a)) {
            return false;
        }
        r0a r0aVar = (r0a) obj;
        return Float.compare(this.a, r0aVar.a) == 0 && Float.compare(this.b, r0aVar.b) == 0 && this.c == r0aVar.c && this.d == r0aVar.d && this.e == r0aVar.e;
    }

    public final int hashCode() {
        int iB = h18.b(Float.hashCode(this.a) * 31, this.b, 31);
        f3f f3fVar = this.c;
        return Integer.hashCode(this.e) + d6e.a(this.d, (iB + (f3fVar == null ? 0 : f3fVar.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbU = rr4.u("ElevationGradeDifficultySegment(x0=", this.a, ", x1=", this.b, ", difficultyEstimate=");
        sbU.append(this.c);
        sbU.append(", x0Index=");
        sbU.append(this.d);
        sbU.append(", x1Index=");
        return d6e.q(sbU, ")", this.e);
    }
}
