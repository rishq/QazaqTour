package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class pif implements rif {
    public final qif a;
    public final float b;
    public final long c;

    public pif(qif qifVar, float f, long j) {
        qifVar.getClass();
        this.a = qifVar;
        this.b = f;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pif)) {
            return false;
        }
        pif pifVar = (pif) obj;
        return this.a == pifVar.a && Float.compare(this.b, pifVar.b) == 0 && z1o.d(this.c, pifVar.c);
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + h18.b(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        String strK = z1o.k(this.c);
        StringBuilder sb = new StringBuilder("Zoom(direction=");
        sb.append(this.a);
        sb.append(", zoomFactor=");
        sb.append(this.b);
        sb.append(", centroid=");
        return u.p(sb, strK, ")");
    }

    public pif(qif qifVar) {
        this(qifVar, 1.2f, 9205357640488583168L);
    }
}
