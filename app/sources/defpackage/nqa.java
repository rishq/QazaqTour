package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nqa {
    public final long a;
    public final Long b;
    public final String c;
    public final String d;
    public final String e;
    public final jqa f;
    public final kqa g;

    public /* synthetic */ nqa(long j, Long l, String str, String str2, String str3, jqa jqaVar, kqa kqaVar, int i) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? null : l, str, str2, (i & 16) != 0 ? null : str3, jqaVar, kqaVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nqa)) {
            return false;
        }
        nqa nqaVar = (nqa) obj;
        return this.a == nqaVar.a && Intrinsics.f(this.b, nqaVar.b) && Intrinsics.f(this.c, nqaVar.c) && Intrinsics.f(this.d, nqaVar.d) && Intrinsics.f(this.e, nqaVar.e) && Intrinsics.f(this.f, nqaVar.f) && Intrinsics.f(this.g, nqaVar.g);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.c;
        int iA = fbu.a((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.d);
        String str2 = this.e;
        int iHashCode3 = (iA + (str2 == null ? 0 : str2.hashCode())) * 31;
        jqa jqaVar = this.f;
        int iHashCode4 = (iHashCode3 + (jqaVar == null ? 0 : jqaVar.hashCode())) * 31;
        kqa kqaVar = this.g;
        return iHashCode4 + (kqaVar != null ? kqaVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbU = d6e.u("EntityObservation(localId=", this.a, ", canonicalObservationId=", this.b);
        rr4.B(sbU, ", defaultName=", this.c, ", imageFileName=", this.d);
        sbU.append(", imageFileNameCompressed=");
        sbU.append(this.e);
        sbU.append(", details=");
        sbU.append(this.f);
        sbU.append(", metadata=");
        sbU.append(this.g);
        sbU.append(")");
        return sbU.toString();
    }

    public nqa(long j, Long l, String str, String str2, String str3, jqa jqaVar, kqa kqaVar) {
        str2.getClass();
        this.a = j;
        this.b = l;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = jqaVar;
        this.g = kqaVar;
    }
}
