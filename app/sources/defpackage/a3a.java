package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a3a {
    public final int a;
    public final int b;
    public final long c;

    public a3a(int i, int i2, long j) {
        this.a = i;
        this.b = i2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a3a)) {
            return false;
        }
        a3a a3aVar = (a3a) obj;
        if (this.a != a3aVar.a || this.b != a3aVar.b) {
            return false;
        }
        long j = a3aVar.c;
        int i = vz4.k;
        return l610.a(this.c, j);
    }

    public final int hashCode() {
        int iA = d6e.a(this.b, Integer.hashCode(this.a) * 31, 31);
        int i = vz4.k;
        k610 k610Var = l610.c;
        return Long.hashCode(this.c) + iA;
    }

    public final String toString() {
        return u.p(d6e.s(this.a, this.b, "TerrainTypeSection(fromIndex=", ", toIndex=", ", terrainTypeColor="), vz4.i(this.c), ")");
    }
}
