package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uqa {
    public final long a;
    public final long b;
    public final String c;
    public final Long d;
    public final int e;
    public final String f;

    public uqa(int i, long j, long j2, Long l, String str, String str2) {
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = l;
        this.e = i;
        this.f = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uqa)) {
            return false;
        }
        uqa uqaVar = (uqa) obj;
        return this.a == uqaVar.a && this.b == uqaVar.b && Intrinsics.f(this.c, uqaVar.c) && Intrinsics.f(this.d, uqaVar.d) && this.e == uqaVar.e && Intrinsics.f(this.f, uqaVar.f);
    }

    public final int hashCode() {
        int iB = u.b(Long.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.d;
        int iA = d6e.a(this.e, (iHashCode + (l == null ? 0 : l.hashCode())) * 31, 31);
        String str2 = this.f;
        return iA + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "EntityPark(_rowId=", ", _canonicalParkId=");
        jg3.j(this.b, ", slug=", this.c, sbP);
        sbP.append(", expirationId=");
        sbP.append(this.d);
        sbP.append(", schemaVersion=");
        sbP.append(this.e);
        return u.q(sbP, ", parkPageContentJsonString=", this.f, ")");
    }
}
