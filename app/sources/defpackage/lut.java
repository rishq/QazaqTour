package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lut implements xig {
    public final boolean a;
    public final float b;
    public final long c;

    public lut(float f, long j, boolean z) {
        this.a = z;
        this.b = f;
        this.c = j;
    }

    @Override // defpackage.xig
    public final wt8 a(lgl lglVar) {
        return new su8(lglVar, this.a, this.b, new ru8(this, (byte) 1));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lut)) {
            return false;
        }
        lut lutVar = (lut) obj;
        if (this.a != lutVar.a || !fp9.b(this.b, lutVar.b)) {
            return false;
        }
        long j = lutVar.c;
        int i = vz4.k;
        return l610.a(this.c, j);
    }

    @Override // defpackage.xig
    public final int hashCode() {
        int iB = h18.b(Boolean.hashCode(this.a) * 31, this.b, 961);
        int i = vz4.k;
        k610 k610Var = l610.c;
        return Long.hashCode(this.c) + iB;
    }
}
