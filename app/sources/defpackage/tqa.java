package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tqa {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;

    public tqa(long j, long j2, String str, String str2, String str3) {
        str.getClass();
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tqa)) {
            return false;
        }
        tqa tqaVar = (tqa) obj;
        return this.a == tqaVar.a && this.b == tqaVar.b && Intrinsics.f(this.c, tqaVar.c) && Intrinsics.f(this.d, tqaVar.d) && Intrinsics.f(this.e, tqaVar.e);
    }

    public final int hashCode() {
        int iA = fbu.a(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "EntityObservationSuggestionImage(localId=", ", observationSuggestionLocalId=");
        jg3.j(this.b, ", url=", this.c, sbP);
        rr4.B(sbP, ", citation=", this.d, ", citationSource=", this.e);
        sbP.append(")");
        return sbP.toString();
    }
}
