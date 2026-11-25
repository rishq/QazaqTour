package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class etf implements dtf {
    public final long a;
    public final long b;
    public final dsj c;
    public final String d;
    public final wu9 e;

    public etf(long j, long j2, dsj dsjVar, String str, wu9 wu9Var) {
        str.getClass();
        this.a = j;
        this.b = j2;
        this.c = dsjVar;
        this.d = str;
        this.e = wu9Var;
    }

    @Override // defpackage.dtf
    public final wu9 a() {
        return this.e;
    }

    @Override // defpackage.dtf
    public final String b() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof etf)) {
            return false;
        }
        etf etfVar = (etf) obj;
        return this.a == etfVar.a && r30.b(this.b, etfVar.b) && this.c.equals(etfVar.c) && Intrinsics.f(this.d, etfVar.d) && Intrinsics.f(this.e, etfVar.e);
    }

    public final int hashCode() {
        int iA = fbu.a((this.c.hashCode() + u.b(Long.hashCode(this.a) * 31, 31, this.b)) * 31, 31, this.d);
        wu9 wu9Var = this.e;
        return iA + (wu9Var == null ? 0 : Long.hashCode(wu9Var.b));
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "CustomRoute(mapLocalId=", ", mapRemoteId=", r30.c(this.b));
        sbS.append(", detailCard=");
        sbS.append(this.c);
        sbS.append(", headerImageUrl=");
        sbS.append(this.d);
        sbS.append(", estimatedDuration=");
        sbS.append(this.e);
        sbS.append(")");
        return sbS.toString();
    }
}
