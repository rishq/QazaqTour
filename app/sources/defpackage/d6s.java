package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d6s {
    public final Integer a;
    public final Double b;
    public final Double c;

    public d6s(Integer num, Double d, Double d2) {
        this.a = num;
        this.b = d;
        this.c = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d6s)) {
            return false;
        }
        d6s d6sVar = (d6s) obj;
        return Intrinsics.f(this.a, d6sVar.a) && Intrinsics.f(this.b, d6sVar.b) && Intrinsics.f(this.c, d6sVar.c);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Double d = this.b;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.c;
        return iHashCode2 + (d2 != null ? d2.hashCode() : 0);
    }

    public final String toString() {
        return "RecommendedSuggestionsRequest(limit=" + this.a + ", latitude=" + this.b + ", longitude=" + this.c + ")";
    }
}
