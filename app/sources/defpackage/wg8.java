package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wg8 {
    public final ogc a;
    public final long b;

    public wg8(ogc ogcVar, long j) {
        ogcVar.getClass();
        this.a = ogcVar;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wg8)) {
            return false;
        }
        wg8 wg8Var = (wg8) obj;
        return this.a == wg8Var.a && wu9.d(this.b, wg8Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        vu9 vu9Var = wu9.c;
        return Long.hashCode(this.b) + iHashCode;
    }

    public final String toString() {
        return "Override(preferenceKey=" + this.a + ", duration=" + wu9.r(this.b) + ")";
    }
}
