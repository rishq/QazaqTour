package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class z2a {
    public final int a;
    public final int b;
    public final m0a c;

    public z2a(int i, int i2, m0a m0aVar) {
        m0aVar.getClass();
        this.a = i;
        this.b = i2;
        this.c = m0aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z2a)) {
            return false;
        }
        z2a z2aVar = (z2a) obj;
        return this.a == z2aVar.a && this.b == z2aVar.b && this.c == z2aVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + d6e.a(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbS = d6e.s(this.a, this.b, "ElevationGradeSection(fromIndex=", ", toIndex=", ", elevationGrade=");
        sbS.append(this.c);
        sbS.append(")");
        return sbS.toString();
    }
}
