package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class wtc {
    public static final vtc Companion = new vtc();
    public final long a;
    public final String b;
    public final String c;
    public final cuc d;
    public final ttc e;

    public /* synthetic */ wtc(int i, long j, String str, String str2, cuc cucVar, ttc ttcVar) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, utc.a.getDescriptor());
            throw null;
        }
        this.a = j;
        this.b = str;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = cucVar;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = ttcVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wtc)) {
            return false;
        }
        wtc wtcVar = (wtc) obj;
        return this.a == wtcVar.a && Intrinsics.f(this.b, wtcVar.b) && Intrinsics.f(this.c, wtcVar.c) && Intrinsics.f(this.d, wtcVar.d) && Intrinsics.f(this.e, wtcVar.e);
    }

    public final int hashCode() {
        int iA = fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        cuc cucVar = this.d;
        int iHashCode2 = (iHashCode + (cucVar == null ? 0 : cucVar.hashCode())) * 31;
        ttc ttcVar = this.e;
        return iHashCode2 + (ttcVar != null ? ttcVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "PetResponse(id=", ", name=", this.b);
        sbS.append(", petType=");
        sbS.append(this.c);
        sbS.append(", profilePhoto=");
        sbS.append(this.d);
        sbS.append(", metadata=");
        sbS.append(this.e);
        sbS.append(")");
        return sbS.toString();
    }
}
