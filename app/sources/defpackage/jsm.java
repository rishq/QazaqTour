package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jsm extends ul2 {
    public final long a;
    public final Long b;
    public final boolean c;

    public jsm(long j, Long l, boolean z) {
        this.a = j;
        this.b = l;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jsm)) {
            return false;
        }
        jsm jsmVar = (jsm) obj;
        return this.a == jsmVar.a && this.b.equals(jsmVar.b) && this.c == jsmVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + coi.e(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return coi.m(d6e.u("EditRouteCtaClicked(mapLocalId=", this.a, ", mapRemoteId=", this.b), ", isActivity=", this.c, ")");
    }
}
