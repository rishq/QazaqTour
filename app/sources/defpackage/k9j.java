package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k9j {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public /* synthetic */ k9j() {
        this(0L, 0L, 0L, 0L);
    }

    public static k9j a(k9j k9jVar, long j, long j2, long j3, long j4, int i) {
        if ((i & 1) != 0) {
            j = k9jVar.a;
        }
        return new k9j(j, (i & 2) != 0 ? k9jVar.b : j2, (i & 4) != 0 ? k9jVar.c : j3, j4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k9j)) {
            return false;
        }
        k9j k9jVar = (k9j) obj;
        return this.a == k9jVar.a && this.b == k9jVar.b && this.c == k9jVar.c && this.d == k9jVar.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + u.b(u.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, 0L);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "P: ", " D: ");
        sbP.append(this.d);
        u.B(this.b, " rHA: ", " rNE: ", sbP);
        return d6e.r(sbP, " rP: 0", this.c);
    }

    public k9j(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }
}
