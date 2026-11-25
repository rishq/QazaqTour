package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cra {
    public final long a;
    public final long b;
    public final Long c;
    public final bra d;
    public final int e;
    public final String f;

    public cra(long j, long j2, Long l, bra braVar, int i, String str) {
        this.a = j;
        this.b = j2;
        this.c = l;
        this.d = braVar;
        this.e = i;
        this.f = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cra)) {
            return false;
        }
        cra craVar = (cra) obj;
        return this.a == craVar.a && this.b == craVar.b && Intrinsics.f(this.c, craVar.c) && this.d == craVar.d && this.e == craVar.e && Intrinsics.f(this.f, craVar.f);
    }

    public final int hashCode() {
        int iB = u.b(Long.hashCode(this.a) * 31, 31, this.b);
        Long l = this.c;
        int iHashCode = (iB + (l == null ? 0 : l.hashCode())) * 31;
        bra braVar = this.d;
        int iA = d6e.a(this.e, (iHashCode + (braVar == null ? 0 : braVar.hashCode())) * 31, 31);
        String str = this.f;
        return iA + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "EntityParkVisitorInfoPage(_rowId=", ", canonicalParkId=");
        sbP.append(this.b);
        sbP.append(", expirationId=");
        sbP.append(this.c);
        sbP.append(", resourceType=");
        sbP.append(this.d);
        sbP.append(", schemaVersion=");
        sbP.append(this.e);
        return u.q(sbP, ", parkVisitorInfoContentJsonString=", this.f, ")");
    }
}
