package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e3a {
    public final long a;
    public final int b;
    public final int c;
    public final ufx d;
    public final boolean e;
    public final ufx f;
    public final float g;

    public e3a(long j, int i, int i2, ufx ufxVar, boolean z) {
        this.a = j;
        this.b = i;
        this.c = i2;
        this.d = ufxVar;
        this.e = z;
        this.f = ufxVar;
        this.g = z ? 1.0f : 0.2f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e3a)) {
            return false;
        }
        e3a e3aVar = (e3a) obj;
        return q0u.b(this.a, e3aVar.a) && this.b == e3aVar.b && this.c == e3aVar.c && this.d.equals(e3aVar.d) && this.e == e3aVar.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + h18.c(this.d, d6e.a(this.c, d6e.a(this.b, Long.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = u.s(this.b, "Segment(routeId=", q0u.c(this.a), ", fromIndex=", ", toIndex=");
        sbS.append(this.c);
        sbS.append(", segmentColor=");
        sbS.append(this.d);
        sbS.append(", isSelected=");
        return u.m(")", sbS, this.e);
    }
}
