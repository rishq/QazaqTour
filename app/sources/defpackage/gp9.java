package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gp9 implements un6, iog {
    public final float b;

    public gp9(float f) {
        this.b = f;
    }

    @Override // defpackage.un6
    public final float a(long j, j39 j39Var) {
        return j39Var.x0(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gp9) && fp9.b(this.b, ((gp9) obj).b);
    }

    public final int hashCode() {
        return Float.hashCode(this.b);
    }

    public final String toString() {
        return cy3.g(this.b, ".dp)", new StringBuilder("CornerSize(size = "));
    }
}
