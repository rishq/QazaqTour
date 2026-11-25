package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zsr implements un6, iog {
    public final float b;

    public zsr(float f) {
        this.b = f;
    }

    @Override // defpackage.un6
    public final float a(long j, j39 j39Var) {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zsr) && Float.compare(this.b, ((zsr) obj).b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b);
    }

    public final String toString() {
        return cy3.g(this.b, ".px)", new StringBuilder("CornerSize(size = "));
    }
}
