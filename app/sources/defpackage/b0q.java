package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b0q {
    public final long a;
    public final String b;
    public final zxp c;
    public final String d;

    public b0q(long j, String str, zxp zxpVar, String str2) {
        zxpVar.getClass();
        this.a = j;
        this.b = str;
        this.c = zxpVar;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0q)) {
            return false;
        }
        b0q b0qVar = (b0q) obj;
        return this.a == b0qVar.a && Intrinsics.f(this.b, b0qVar.b) && this.c == b0qVar.c && Intrinsics.f(this.d, b0qVar.d);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        String str2 = this.d;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("PermitPeriod(id=", d6e.j(this.a, "Id(value=", ")"), ", name=", this.b, ", availabilityType=");
        sbW.append(this.c);
        sbW.append(", applicationUrl=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
