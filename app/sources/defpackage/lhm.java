package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lhm {
    public final khm a;
    public final jhm b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public lhm(khm khmVar, jhm jhmVar, String str, String str2, String str3, String str4, String str5) {
        d6e.z(str, str3, str4, str5);
        this.a = khmVar;
        this.b = jhmVar;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lhm)) {
            return false;
        }
        lhm lhmVar = (lhm) obj;
        return this.a == lhmVar.a && this.b == lhmVar.b && Intrinsics.f(this.c, lhmVar.c) && Intrinsics.f(this.d, lhmVar.d) && Intrinsics.f(this.e, lhmVar.e) && Intrinsics.f(this.f, lhmVar.f) && Intrinsics.f(this.g, lhmVar.g);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        jhm jhmVar = this.b;
        int iA = fbu.a((iHashCode + (jhmVar == null ? 0 : jhmVar.hashCode())) * 31, 31, this.c);
        String str = this.d;
        return this.g.hashCode() + fbu.a(fbu.a((iA + (str != null ? str.hashCode() : 0)) * 31, 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavigatorModal(type=");
        sb.append(this.a);
        sb.append(", subType=");
        sb.append(this.b);
        sb.append(", assetName=");
        rr4.B(sb, this.c, ", title=", this.d, ", description=");
        rr4.B(sb, this.e, ", buttonText=", this.f, ", dismissButtonText=");
        return u.p(sb, this.g, ")");
    }
}
