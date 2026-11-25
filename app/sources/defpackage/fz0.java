package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fz0 {
    public final long a;
    public final avy b;
    public final int c;
    public final ark d;
    public final long e;
    public final avy f;
    public final int g;
    public final ark h;
    public final long i;
    public final long j;

    public fz0(long j, avy avyVar, int i, ark arkVar, long j2, avy avyVar2, int i2, ark arkVar2, long j3, long j4) {
        this.a = j;
        this.b = avyVar;
        this.c = i;
        this.d = arkVar;
        this.e = j2;
        this.f = avyVar2;
        this.g = i2;
        this.h = arkVar2;
        this.i = j3;
        this.j = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fz0.class != obj.getClass()) {
            return false;
        }
        fz0 fz0Var = (fz0) obj;
        return this.a == fz0Var.a && this.c == fz0Var.c && this.e == fz0Var.e && this.g == fz0Var.g && this.i == fz0Var.i && this.j == fz0Var.j && this.b.equals(fz0Var.b) && Objects.equals(this.d, fz0Var.d) && Objects.equals(this.f, fz0Var.f) && Objects.equals(this.h, fz0Var.h);
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), this.b, Integer.valueOf(this.c), this.d, Long.valueOf(this.e), this.f, Integer.valueOf(this.g), this.h, Long.valueOf(this.i), Long.valueOf(this.j));
    }
}
