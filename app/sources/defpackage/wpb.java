package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wpb {
    public final long a;
    public final String b;
    public final String c;
    public final String d;

    public wpb(long j, String str, String str2, String str3) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wpb)) {
            return false;
        }
        wpb wpbVar = (wpb) obj;
        return this.a == wpbVar.a && this.b.equals(wpbVar.b) && Intrinsics.f(this.c, wpbVar.c) && Intrinsics.f(this.d, wpbVar.d);
    }

    public final int hashCode() {
        int iA = fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "ExploreSearchPlace(remoteId=", ", name=", this.b);
        rr4.B(sbS, ", stateName=", this.c, ", countryName=", this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
