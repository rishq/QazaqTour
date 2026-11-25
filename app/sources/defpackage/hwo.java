package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hwo implements iwo {
    public final float b;

    public hwo(float f) {
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hwo)) {
            return false;
        }
        return fp9.b(this.b, ((hwo) obj).b);
    }

    @Override // defpackage.iwo
    public final int g(mzh mzhVar, int i) {
        return mzhVar.c.N(this.b);
    }

    public final int hashCode() {
        return Float.hashCode(this.b);
    }
}
