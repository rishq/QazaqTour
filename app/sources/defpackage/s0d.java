package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s0d {
    public final boolean a;
    public final g1d b;

    public s0d(boolean z, g1d g1dVar) {
        g1dVar.getClass();
        this.a = z;
        this.b = g1dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0d)) {
            return false;
        }
        s0d s0dVar = (s0d) obj;
        return this.a == s0dVar.a && this.b == s0dVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "FilterSheetState(isSheetOpen=" + this.a + ", filterType=" + this.b + ")";
    }
}
