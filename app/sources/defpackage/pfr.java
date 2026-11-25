package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pfr implements rfr {
    public final float a;
    public final r03 b = r03.DropOverlaps;

    public pfr(float f) {
        this.a = f;
    }

    @Override // defpackage.rfr
    public final r03 b() {
        return this.b;
    }

    @Override // defpackage.rfr
    public final float c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pfr) && fp9.b(this.a, ((pfr) obj).a);
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return d6e.B("Fixed(spacing=", fp9.c(this.a), ")");
    }
}
