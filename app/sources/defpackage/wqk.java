package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wqk {
    public final ark a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public wqk(ark arkVar, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = true;
        ln1.w(!z4 || z2);
        ln1.w(!z3 || z2);
        if (z && (z2 || z3 || z4)) {
            z5 = false;
        }
        ln1.w(z5);
        this.a = arkVar;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
    }

    public final wqk a(long j) {
        if (j == this.d) {
            return this;
        }
        return new wqk(this.a, this.b, this.c, j, this.e, this.f, this.g, this.h, this.i);
    }

    public final wqk b(long j, long j2) {
        if (j == this.b && j2 == this.c) {
            return this;
        }
        return new wqk(this.a, j, j2, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wqk.class != obj.getClass()) {
            return false;
        }
        wqk wqkVar = (wqk) obj;
        return this.b == wqkVar.b && this.d == wqkVar.d && this.e == wqkVar.e && this.f == wqkVar.f && this.g == wqkVar.g && this.h == wqkVar.h && this.i == wqkVar.i && this.a.equals(wqkVar.a);
    }

    public final int hashCode() {
        return ((((((((((((((this.a.hashCode() + 527) * 31) + ((int) this.b)) * 31) + ((int) this.d)) * 31) + ((int) this.e)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0);
    }
}
