package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kbi implements mbi {
    public final tfg a;
    public final long b;

    public kbi(long j, tfg tfgVar) {
        this.a = tfgVar;
        this.b = j;
    }

    @Override // defpackage.obi
    public final tfg a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kbi)) {
            return false;
        }
        kbi kbiVar = (kbi) obj;
        if (!this.a.equals(kbiVar.a)) {
            return false;
        }
        long j = kbiVar.b;
        int i = vz4.k;
        return l610.a(this.b, j);
    }

    public final int hashCode() {
        int iHashCode = this.a.b.hashCode() * 31;
        int i = vz4.k;
        k610 k610Var = l610.c;
        return Long.hashCode(this.b) + iHashCode;
    }

    public final String toString() {
        return "Color(sections=" + this.a + ", color=" + vz4.i(this.b) + ")";
    }
}
