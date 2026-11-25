package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class t5v extends u5v {
    public final long a;
    public final vie b;
    public final rie c;

    public t5v(long j, vie vieVar, rie rieVar) {
        this.a = j;
        this.b = vieVar;
        this.c = rieVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t5v)) {
            return false;
        }
        t5v t5vVar = (t5v) obj;
        return this.a == t5vVar.a && this.b.equals(t5vVar.b) && this.c.equals(t5vVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + jwo.a(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "Poi(poiId=" + this.a + ", location=" + this.b + ", bounds=" + this.c + ")";
    }
}
