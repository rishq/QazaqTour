package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hr8 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;

    public hr8(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
        this.h = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hr8.class != obj.getClass()) {
            return false;
        }
        hr8 hr8Var = (hr8) obj;
        long j = hr8Var.a;
        int i = vz4.k;
        return l610.a(this.a, j) && l610.a(this.b, hr8Var.b) && l610.a(this.c, hr8Var.c) && l610.a(this.d, hr8Var.d) && l610.a(this.e, hr8Var.e) && l610.a(this.f, hr8Var.f) && l610.a(this.g, hr8Var.g) && l610.a(this.h, hr8Var.h);
    }

    public final int hashCode() {
        int i = vz4.k;
        k610 k610Var = l610.c;
        return Long.hashCode(this.h) + u.b(u.b(u.b(u.b(u.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g);
    }
}
