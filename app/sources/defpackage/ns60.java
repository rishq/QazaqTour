package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ns60 {
    public final z270 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public ns60(z270 z270Var, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3) {
        i150.d(!z3 || z);
        i150.d(!z2 || z);
        this.a = z270Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = z;
        this.g = z2;
        this.h = z3;
    }

    public final ns60 a(long j) {
        return j == this.c ? this : new ns60(this.a, this.b, j, this.d, this.e, this.f, this.g, this.h);
    }

    public final ns60 b(long j) {
        return j == this.b ? this : new ns60(this.a, j, this.c, this.d, this.e, this.f, this.g, this.h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ns60.class != obj.getClass()) {
            return false;
        }
        ns60 ns60Var = (ns60) obj;
        if (this.b != ns60Var.b || this.c != ns60Var.c || this.d != ns60Var.d || this.e != ns60Var.e || this.f != ns60Var.f || this.g != ns60Var.g || this.h != ns60Var.h) {
            return false;
        }
        z270 z270Var = ns60Var.a;
        int i = vi50.a;
        return this.a.equals(z270Var);
    }

    public final int hashCode() {
        return ((((((((((((((this.a.hashCode() + 527) * 31) + ((int) this.b)) * 31) + ((int) this.c)) * 31) + ((int) this.d)) * 31) + ((int) this.e)) * 29791) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0);
    }
}
