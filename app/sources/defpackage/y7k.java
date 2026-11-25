package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y7k {
    public final boolean a;
    public final boolean b;

    public y7k(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y7k)) {
            return false;
        }
        y7k y7kVar = (y7k) obj;
        return this.a == y7kVar.a && this.b == y7kVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return yjx.k("State(is3dAvailable=", this.a, ", isIn3dMode=", this.b, ")");
    }
}
