package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sqa {
    public final long a;
    public final Long b;
    public final long c;
    public final double d;
    public final String e;
    public final String f;
    public final pqa g;
    public final rqa h;
    public final qqa i;

    public sqa(long j, Long l, long j2, double d, String str, String str2, pqa pqaVar, rqa rqaVar, qqa qqaVar) {
        str.getClass();
        this.a = j;
        this.b = l;
        this.c = j2;
        this.d = d;
        this.e = str;
        this.f = str2;
        this.g = pqaVar;
        this.h = rqaVar;
        this.i = qqaVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sqa)) {
            return false;
        }
        sqa sqaVar = (sqa) obj;
        return this.a == sqaVar.a && Intrinsics.f(this.b, sqaVar.b) && this.c == sqaVar.c && Double.compare(this.d, sqaVar.d) == 0 && Intrinsics.f(this.e, sqaVar.e) && Intrinsics.f(this.f, sqaVar.f) && Intrinsics.f(this.g, sqaVar.g) && Intrinsics.f(this.h, sqaVar.h) && Intrinsics.f(this.i, sqaVar.i);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        Long l = this.b;
        int iA = fbu.a(jg3.a(this.d, u.b((iHashCode + (l == null ? 0 : l.hashCode())) * 31, 31, this.c), 31), 31, this.e);
        String str = this.f;
        int iHashCode2 = (iA + (str == null ? 0 : str.hashCode())) * 31;
        pqa pqaVar = this.g;
        int iHashCode3 = (iHashCode2 + (pqaVar == null ? 0 : pqaVar.hashCode())) * 31;
        rqa rqaVar = this.h;
        int iHashCode4 = (iHashCode3 + (rqaVar == null ? 0 : rqaVar.hashCode())) * 31;
        qqa qqaVar = this.i;
        return iHashCode4 + (qqaVar != null ? qqaVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbU = d6e.u("EntityObservationSuggestion(localId=", this.a, ", canonicalId=", this.b);
        u.B(this.c, ", observationLocalId=", ", probability=", sbU);
        sbU.append(this.d);
        sbU.append(", displayName=");
        sbU.append(this.e);
        sbU.append(", subTitle=");
        sbU.append(this.f);
        sbU.append(", description=");
        sbU.append(this.g);
        sbU.append(", taxonomy=");
        sbU.append(this.h);
        sbU.append(", safety=");
        sbU.append(this.i);
        sbU.append(")");
        return sbU.toString();
    }
}
