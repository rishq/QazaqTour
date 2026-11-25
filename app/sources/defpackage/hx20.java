package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class hx20 {
    public static final gx20 Companion = new gx20();
    public final long a;
    public final String b;
    public final double c;

    public /* synthetic */ hx20(int i, long j, String str, double d) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, fx20.a.getDescriptor());
            throw null;
        }
        this.a = j;
        this.b = str;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hx20)) {
            return false;
        }
        hx20 hx20Var = (hx20) obj;
        return this.a == hx20Var.a && Intrinsics.f(this.b, hx20Var.b) && Double.compare(this.c, hx20Var.c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return coi.l(rr4.s(this.a, "WearSchemaTrackRecorderTrail(trailCanonicalId=", ", trailName=", this.b), ", trailLengthMeters=", this.c, ")");
    }

    public hx20(double d, long j, String str) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = d;
    }
}
