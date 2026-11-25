package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q3x implements wd20 {
    public final wd20 b;
    public final long c;

    public q3x(wd20 wd20Var, long j) {
        this.b = wd20Var;
        this.c = j;
    }

    @Override // defpackage.wd20
    public final boolean b() {
        return this.b.b();
    }

    @Override // defpackage.wd20
    public final long c(af1 af1Var, af1 af1Var2, af1 af1Var3) {
        return this.b.c(af1Var, af1Var2, af1Var3) + this.c;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q3x)) {
            return false;
        }
        q3x q3xVar = (q3x) obj;
        return q3xVar.c == this.c && Intrinsics.f(q3xVar.b, this.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + (this.b.hashCode() * 31);
    }

    @Override // defpackage.wd20
    public final af1 o(long j, af1 af1Var, af1 af1Var2, af1 af1Var3) {
        long j2 = this.c;
        return j < j2 ? af1Var3 : this.b.o(j - j2, af1Var, af1Var2, af1Var3);
    }

    @Override // defpackage.wd20
    public final af1 u(long j, af1 af1Var, af1 af1Var2, af1 af1Var3) {
        long j2 = this.c;
        return j < j2 ? af1Var : this.b.u(j - j2, af1Var, af1Var2, af1Var3);
    }
}
