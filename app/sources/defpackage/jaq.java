package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jaq {
    public final long a;
    public final String b;
    public final String c;
    public final y5q d;
    public final sxo e;
    public final boolean f;
    public final boolean g;

    public jaq(long j, String str, String str2, y5q y5qVar, sxo sxoVar, boolean z, boolean z2) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = y5qVar;
        this.e = sxoVar;
        this.f = z;
        this.g = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jaq)) {
            return false;
        }
        jaq jaqVar = (jaq) obj;
        return this.a == jaqVar.a && Intrinsics.f(this.b, jaqVar.b) && this.c.equals(jaqVar.c) && Intrinsics.f(this.d, jaqVar.d) && this.e.equals(jaqVar.e) && this.f == jaqVar.f && this.g == jaqVar.g;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        int iA = fbu.a((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c);
        y5q y5qVar = this.d;
        return Boolean.hashCode(this.g) + jg3.b((this.e.hashCode() + ((iA + (y5qVar != null ? y5qVar.hashCode() : 0)) * 31)) * 31, 31, this.f);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "PhotoStoryFrameViewState(photoId=", ", thumbHash=", this.b);
        sbS.append(", attribution=");
        sbS.append(this.c);
        sbS.append(", author=");
        sbS.append(this.d);
        sbS.append(", trail=");
        sbS.append(this.e);
        sbS.append(", isSaved=");
        sbS.append(this.f);
        return coi.m(sbS, ", isReportable=", this.g, ")");
    }
}
