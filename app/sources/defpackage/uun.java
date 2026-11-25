package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class uun {
    public final long a;
    public final Long b;
    public final double c;
    public final String d;
    public final String e;
    public final knn f;
    public final List g;
    public final wun h;
    public final fun i;
    public final long j;

    public uun(long j, Long l, double d, String str, String str2, knn knnVar, List list, wun wunVar, fun funVar) {
        str.getClass();
        list.getClass();
        this.a = j;
        this.b = l;
        this.c = d;
        this.d = str;
        this.e = str2;
        this.f = knnVar;
        this.g = list;
        this.h = wunVar;
        this.i = funVar;
        this.j = (long) (d * 100.0d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uun)) {
            return false;
        }
        uun uunVar = (uun) obj;
        return this.a == uunVar.a && Intrinsics.f(this.b, uunVar.b) && Double.compare(this.c, uunVar.c) == 0 && Intrinsics.f(this.d, uunVar.d) && Intrinsics.f(this.e, uunVar.e) && Intrinsics.f(this.f, uunVar.f) && Intrinsics.f(this.g, uunVar.g) && Intrinsics.f(this.h, uunVar.h) && Intrinsics.f(this.i, uunVar.i);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        Long l = this.b;
        int iA = fbu.a(jg3.a(this.c, (iHashCode + (l == null ? 0 : l.hashCode())) * 31, 31), 31, this.d);
        String str = this.e;
        int iHashCode2 = (iA + (str == null ? 0 : str.hashCode())) * 31;
        knn knnVar = this.f;
        int iB = fbu.b((iHashCode2 + (knnVar == null ? 0 : knnVar.hashCode())) * 31, 31, this.g);
        wun wunVar = this.h;
        int iHashCode3 = (iB + (wunVar == null ? 0 : wunVar.hashCode())) * 31;
        fun funVar = this.i;
        return iHashCode3 + (funVar != null ? funVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbU = d6e.u("ObservationSuggestion(localId=", this.a, ", canonicalId=", this.b);
        jg3.o(sbU, ", probability=", this.c, ", displayName=");
        rr4.B(sbU, this.d, ", subTitle=", this.e, ", description=");
        sbU.append(this.f);
        sbU.append(", images=");
        sbU.append(this.g);
        sbU.append(", taxonomy=");
        sbU.append(this.h);
        sbU.append(", safety=");
        sbU.append(this.i);
        sbU.append(")");
        return sbU.toString();
    }
}
