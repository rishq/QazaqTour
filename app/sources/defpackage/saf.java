package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class saf extends taf {
    public final zbf a;
    public final int b;
    public final int c;
    public final long d;

    public saf(int i, int i2, long j, zbf zbfVar) {
        zbfVar.getClass();
        this.a = zbfVar;
        this.b = i;
        this.c = i2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof saf)) {
            return false;
        }
        saf safVar = (saf) obj;
        return this.a == safVar.a && this.b == safVar.b && this.c == safVar.c && this.d == safVar.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + d6e.a(this.c, d6e.a(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "Trail(sectionType=" + this.a + ", sectionIndex=" + this.b + ", sectionItemIndex=" + this.c + ", remoteId=" + this.d + ")";
    }
}
