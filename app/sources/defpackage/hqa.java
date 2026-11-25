package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hqa {
    public final long a;
    public final String b;
    public final long c;
    public final gqa d;
    public final fqa e;
    public final double f;
    public final double g;
    public final double h;
    public final double i;

    public hqa(long j, String str, long j2, gqa gqaVar, fqa fqaVar, double d, double d2, double d3, double d4) {
        str.getClass();
        gqaVar.getClass();
        fqaVar.getClass();
        this.a = j;
        this.b = str;
        this.c = j2;
        this.d = gqaVar;
        this.e = fqaVar;
        this.f = d;
        this.g = d2;
        this.h = d3;
        this.i = d4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hqa)) {
            return false;
        }
        hqa hqaVar = (hqa) obj;
        return this.a == hqaVar.a && Intrinsics.f(this.b, hqaVar.b) && this.c == hqaVar.c && this.d == hqaVar.d && this.e == hqaVar.e && Double.compare(this.f, hqaVar.f) == 0 && Double.compare(this.g, hqaVar.g) == 0 && Double.compare(this.h, hqaVar.h) == 0 && Double.compare(this.i, hqaVar.i) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.i) + jg3.a(this.h, jg3.a(this.g, jg3.a(this.f, (this.e.hashCode() + ((this.d.hashCode() + u.b(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c)) * 31)) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "EntityNavigatorClimb(_rowId=", ", index=", this.b);
        u.B(this.c, ", canonicalMapId=", ", type=", sbS);
        sbS.append(this.d);
        sbS.append(", difficulty=");
        sbS.append(this.e);
        sbS.append(", totalDistanceMeters=");
        sbS.append(this.f);
        jg3.o(sbS, ", totalGainMeters=", this.g, ", startPercent=");
        sbS.append(this.h);
        return coi.l(sbS, ", endPercent=", this.i, ")");
    }

    public /* synthetic */ hqa(String str, long j, gqa gqaVar, fqa fqaVar, double d, double d2, double d3, double d4) {
        this(0L, str, j, gqaVar, fqaVar, d, d2, d3, d4);
    }
}
