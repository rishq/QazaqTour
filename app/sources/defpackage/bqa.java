package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bqa {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final pe8 g;
    public final String h;
    public final Long i;
    public final String j;
    public final String k;

    public bqa(long j, long j2, String str, String str2, String str3, String str4, pe8 pe8Var, String str5, Long l, String str6, String str7) {
        d6e.z(str, str3, str4, str5);
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = pe8Var;
        this.h = str5;
        this.i = l;
        this.j = str6;
        this.k = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bqa)) {
            return false;
        }
        bqa bqaVar = (bqa) obj;
        return this.a == bqaVar.a && this.b == bqaVar.b && Intrinsics.f(this.c, bqaVar.c) && Intrinsics.f(this.d, bqaVar.d) && Intrinsics.f(this.e, bqaVar.e) && Intrinsics.f(this.f, bqaVar.f) && this.g.equals(bqaVar.g) && Intrinsics.f(this.h, bqaVar.h) && Intrinsics.f(this.i, bqaVar.i) && Intrinsics.f(this.j, bqaVar.j) && Intrinsics.f(this.k, bqaVar.k);
    }

    public final int hashCode() {
        int iA = fbu.a(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iA2 = fbu.a((this.g.hashCode() + fbu.a(fbu.a((iA + (str == null ? 0 : str.hashCode())) * 31, 31, this.e), 31, this.f)) * 31, 31, this.h);
        Long l = this.i;
        int iHashCode = (iA2 + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.j;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.k;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "EntityLogProperty(_rowId=", ", timestamp=");
        jg3.j(this.b, ", key=", this.c, sbP);
        rr4.B(sbP, ", value=", this.d, ", subsystem=", this.e);
        sbP.append(", category=");
        sbP.append(this.f);
        sbP.append(", sourceInfo=");
        sbP.append(this.g);
        sbP.append(", scope=");
        sbP.append(this.h);
        sbP.append(", sessionId=");
        sbP.append(this.i);
        rr4.B(sbP, ", processId=", this.j, ", threadId=", this.k);
        sbP.append(")");
        return sbP.toString();
    }
}
