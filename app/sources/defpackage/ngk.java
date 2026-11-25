package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ngk {
    public final String a;
    public final String b;
    public final byte c;
    public final byte d;
    public final String e;

    /* JADX WARN: Type inference failed for: r1v1, types: [byte, int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [byte, int] */
    public ngk(long j, long j2, String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = (int) j;
        this.d = (int) j2;
        this.e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ngk)) {
            return false;
        }
        ngk ngkVar = (ngk) obj;
        return this.a.equals(ngkVar.a) && this.b.equals(ngkVar.b) && ((long) this.c) == ((long) ngkVar.c) && ((long) this.d) == ((long) ngkVar.d) && this.e.equals(ngkVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + u.b(u.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        long j = this.c;
        long j2 = this.d;
        StringBuilder sbW = rr4.w("TilesetDecomposition(name=", this.a, ", id=", this.b, ", minZoom=");
        sbW.append(j);
        u.B(j2, ", maxZoom=", ", filename=", sbW);
        return u.p(sbW, this.e, ")");
    }
}
