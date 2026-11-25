package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qq8 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;

    public qq8(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
        this.h = j8;
        this.i = j9;
        this.j = j10;
    }

    public final uhl a(boolean z, rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        wceVar.F0(-1491563694);
        uhl uhlVarN0 = al6.N0(new vz4(z ? this.g : this.h), wceVar);
        wceVar.w(false);
        return uhlVarN0;
    }

    public final uhl b(boolean z, rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        wceVar.F0(1575395620);
        uhl uhlVarN0 = al6.N0(new vz4(z ? this.c : this.d), wceVar);
        wceVar.w(false);
        return uhlVarN0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qq8.class != obj.getClass()) {
            return false;
        }
        qq8 qq8Var = (qq8) obj;
        long j = qq8Var.a;
        int i = vz4.k;
        return l610.a(this.a, j) && l610.a(this.b, qq8Var.b) && l610.a(this.c, qq8Var.c) && l610.a(this.d, qq8Var.d) && l610.a(this.e, qq8Var.e) && l610.a(this.f, qq8Var.f) && l610.a(this.g, qq8Var.g) && l610.a(this.h, qq8Var.h) && l610.a(this.i, qq8Var.i) && l610.a(this.j, qq8Var.j);
    }

    public final int hashCode() {
        int i = vz4.k;
        k610 k610Var = l610.c;
        return Long.hashCode(this.j) + u.b(u.b(u.b(u.b(u.b(u.b(u.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i);
    }
}
