package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class qke {
    public final long a;
    public final float b;
    public final long c;

    public qke(float f, long j, long j2) {
        this.a = j;
        this.b = f;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qke) {
            qke qkeVar = (qke) obj;
            if (z1o.d(this.a, qkeVar.a) && Float.compare(this.b, qkeVar.b) == 0 && z1o.d(this.c, qkeVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + h18.b(Long.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        String strB = d6e.B("UserOffset(value=", z1o.k(this.a), ")");
        String strI = u.i("UserZoomFactor(value=", this.b, ")");
        return u.p(rr4.w("GestureState(userOffset=", strB, ", userZoom=", strI, ", lastCentroid="), z1o.k(this.c), ")");
    }
}
