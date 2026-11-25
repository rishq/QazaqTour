package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class bn00 {
    public static final sm00 Companion = new sm00();
    public final long a;
    public final long b;
    public final an00 c;
    public final vm00 d;
    public final vm00 e;

    public /* synthetic */ bn00(int i, long j, long j2, an00 an00Var, vm00 vm00Var, vm00 vm00Var2) {
        if (31 != (i & 31)) {
            waj.j0(i, 31, rm00.a.getDescriptor());
            throw null;
        }
        this.a = j;
        this.b = j2;
        this.c = an00Var;
        this.d = vm00Var;
        this.e = vm00Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bn00)) {
            return false;
        }
        bn00 bn00Var = (bn00) obj;
        return this.a == bn00Var.a && this.b == bn00Var.b && Intrinsics.f(this.c, bn00Var.c) && Intrinsics.f(this.d, bn00Var.d) && Intrinsics.f(this.e, bn00Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + u.b(Long.hashCode(this.a) * 31, 31, this.b)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "TrailsWeatherConditionsApiModel(trailId=", ", secondsFromUtc=");
        sbP.append(this.b);
        sbP.append(", terrain=");
        sbP.append(this.c);
        sbP.append(", wind=");
        sbP.append(this.d);
        sbP.append(", uv=");
        sbP.append(this.e);
        sbP.append(")");
        return sbP.toString();
    }
}
