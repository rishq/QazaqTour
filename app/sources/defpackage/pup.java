package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pup implements un6, iog {
    public final float b;

    public pup(float f) {
        this.b = f;
        if (f < 0.0f || f > 100.0f) {
            jmg.a("The percent should be in the range of [0, 100]");
        }
    }

    @Override // defpackage.un6
    public final float a(long j, j39 j39Var) {
        return (this.b / 100.0f) * bhw.d(j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pup) && Float.compare(this.b, ((pup) obj).b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b);
    }

    public final String toString() {
        return cy3.g(this.b, "%)", new StringBuilder("CornerSize(size = "));
    }
}
