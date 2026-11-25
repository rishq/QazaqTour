package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ohy {
    public final long a;
    public final cpy b;

    public ohy(long j, cpy cpyVar) {
        this.a = j;
        this.b = cpyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ohy)) {
            return false;
        }
        ohy ohyVar = (ohy) obj;
        long j = ohyVar.a;
        int i = vz4.k;
        return l610.a(this.a, j) && this.b.equals(ohyVar.b);
    }

    public final int hashCode() {
        int i = vz4.k;
        k610 k610Var = l610.c;
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "TerrainTypeColor(color=" + vz4.i(this.a) + ", label=" + this.b + ")";
    }
}
