package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wzb implements rzb {
    public final long a;
    public final String b;
    public final lqq c;
    public final double d;

    public wzb(double d, long j, lqq lqqVar, String str) {
        str.getClass();
        lqqVar.getClass();
        this.a = j;
        this.b = str;
        this.c = lqqVar;
        this.d = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wzb)) {
            return false;
        }
        wzb wzbVar = (wzb) obj;
        return this.a == wzbVar.a && Intrinsics.f(this.b, wzbVar.b) && this.c == wzbVar.c && Double.compare(this.d, wzbVar.d) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.d) + ((this.c.hashCode() + fbu.a(Long.hashCode(this.a) * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "PoiSelectedFromSearchSuggestions(poiId=", ", name=", this.b);
        sbS.append(", type=");
        sbS.append(this.c);
        sbS.append(", popularity=");
        return d6e.f(this.d, ")", sbS);
    }
}
