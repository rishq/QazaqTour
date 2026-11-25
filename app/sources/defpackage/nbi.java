package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nbi implements obi {
    public final tfg a;
    public final long b;
    public final rai c;

    public nbi(tfg tfgVar, long j, rai raiVar) {
        this.a = tfgVar;
        this.b = j;
        this.c = raiVar;
    }

    @Override // defpackage.obi
    public final tfg a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nbi)) {
            return false;
        }
        nbi nbiVar = (nbi) obj;
        if (!this.a.equals(nbiVar.a)) {
            return false;
        }
        long j = nbiVar.b;
        int i = vz4.k;
        return l610.a(this.b, j) && this.c.equals(nbiVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.b.hashCode() * 31;
        int i = vz4.k;
        k610 k610Var = l610.c;
        return this.c.hashCode() + u.b(iHashCode, 31, this.b);
    }

    public final String toString() {
        return "Color(sections=" + this.a + ", lineColor=" + vz4.i(this.b) + ", markerColors=" + this.c + ")";
    }
}
