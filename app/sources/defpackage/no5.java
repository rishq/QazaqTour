package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class no5 {
    public final to5 a;
    public final vie b;
    public final long c;
    public final Long d;
    public final Long e;
    public final k7f f;

    public no5(to5 to5Var, vie vieVar, long j, Long l, Long l2, k7f k7fVar, int i) {
        l = (i & 16) != 0 ? null : l;
        l2 = (i & 32) != 0 ? null : l2;
        k7fVar = (i & 64) != 0 ? null : k7fVar;
        to5Var.getClass();
        this.a = to5Var;
        this.b = vieVar;
        this.c = j;
        this.d = l;
        this.e = l2;
        this.f = k7fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof no5)) {
            return false;
        }
        no5 no5Var = (no5) obj;
        return this.a == no5Var.a && this.b.equals(no5Var.b) && this.c == no5Var.c && Intrinsics.f(this.d, no5Var.d) && Intrinsics.f(this.e, no5Var.e) && Intrinsics.f(this.f, no5Var.f);
    }

    public final int hashCode() {
        int iB = jg3.b(u.b(jwo.a(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31, true);
        Long l = this.d;
        int iHashCode = (iB + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.e;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        k7f k7fVar = this.f;
        return iHashCode2 + (k7fVar != null ? Long.hashCode(k7fVar.a) : 0);
    }

    public final String toString() {
        return "ConditionReport(type=" + this.a + ", coordinates=" + this.b + ", timestampMillis=" + this.c + ", isCommunityReport=true, localId=" + this.d + ", userRemoteId=" + this.e + ", sourceRemoteId=" + this.f + ")";
    }
}
