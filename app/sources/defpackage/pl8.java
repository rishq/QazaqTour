package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pl8 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public pl8(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || pl8.class != obj.getClass()) {
            return false;
        }
        pl8 pl8Var = (pl8) obj;
        long j = pl8Var.a;
        int i = vz4.k;
        return l610.a(this.a, j) && l610.a(this.b, pl8Var.b) && l610.a(this.c, pl8Var.c) && l610.a(this.d, pl8Var.d);
    }

    public final int hashCode() {
        int i = vz4.k;
        k610 k610Var = l610.c;
        return Long.hashCode(this.d) + u.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }
}
