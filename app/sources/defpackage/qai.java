package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qai {
    public final long a;
    public final long b;
    public final float c;

    public qai(float f, long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qai)) {
            return false;
        }
        qai qaiVar = (qai) obj;
        long j = qaiVar.a;
        int i = vz4.k;
        return l610.a(this.a, j) && l610.a(this.b, qaiVar.b) && Float.compare(this.c, qaiVar.c) == 0;
    }

    public final int hashCode() {
        int i = vz4.k;
        k610 k610Var = l610.c;
        return Float.hashCode(this.c) + u.b(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return cy3.g(this.c, ")", rr4.w("Resolved(color=", vz4.i(this.a), ", borderColor=", vz4.i(this.b), ", alpha="));
    }
}
