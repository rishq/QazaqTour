package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class q0a {
    public final float a;
    public final float b;
    public final int c;

    public q0a(int i, float f, float f2) {
        this.a = f;
        this.b = f2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0a)) {
            return false;
        }
        q0a q0aVar = (q0a) obj;
        return Float.compare(this.a, q0aVar.a) == 0 && Float.compare(this.b, q0aVar.b) == 0 && this.c == q0aVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + h18.b(Float.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        return d6e.q(rr4.u("ElevationGradeDifficultyPoint(x=", this.a, ", y=", this.b, ", gradePct="), ")", this.c);
    }
}
