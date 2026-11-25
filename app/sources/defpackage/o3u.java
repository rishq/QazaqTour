package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o3u implements fhm {
    public final long b;
    public final double c;
    public final double d;
    public final sgm e;

    public o3u(long j, double d, double d2, sgm sgmVar) {
        sgmVar.getClass();
        this.b = j;
        this.c = d;
        this.d = d2;
        this.e = sgmVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o3u)) {
            return false;
        }
        o3u o3uVar = (o3u) obj;
        return f40.a(this.b, o3uVar.b) && n3l.g(this.c, o3uVar.c) && n3l.g(this.d, o3uVar.d) && this.e == o3uVar.e;
    }

    public final int hashCode() {
        return this.e.hashCode() + jg3.a(this.d, jg3.a(this.c, Long.hashCode(this.b) * 31, 31), 31);
    }

    public final String toString() {
        String strB = f40.b(this.b);
        String strK = n3l.k(this.c);
        String strK2 = n3l.k(this.d);
        StringBuilder sbW = rr4.w("PreviewCalculatedRoute(rowId=", strB, ", distance=", strK, ", elevationGain=");
        sbW.append(strK2);
        sbW.append(", mapLoadSource=");
        sbW.append(this.e);
        sbW.append(")");
        return sbW.toString();
    }
}
