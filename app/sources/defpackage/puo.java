package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class puo extends xuo {
    public final String a;
    public final u8v b;
    public final String c;
    public final String d;
    public final nnx e;
    public final np4 f;

    public puo(String str, u8v u8vVar, String str2, String str3, nnx nnxVar, np4 np4Var) {
        this.a = str;
        this.b = u8vVar;
        this.c = str2;
        this.d = str3;
        this.e = nnxVar;
        this.f = np4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof puo)) {
            return false;
        }
        puo puoVar = (puo) obj;
        return this.a.equals(puoVar.a) && Intrinsics.f(this.b, puoVar.b) && this.c.equals(puoVar.c) && Intrinsics.f(this.d, puoVar.d) && this.e.equals(puoVar.e) && this.f.equals(puoVar.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        u8v u8vVar = this.b;
        int iA = fbu.a((iHashCode + (u8vVar == null ? 0 : u8vVar.hashCode())) * 31, 31, this.c);
        String str = this.d;
        return this.f.hashCode() + ((this.e.hashCode() + ((iA + (str != null ? str.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        String strA = a9v.a(this.a);
        StringBuilder sb = new StringBuilder("MembershipBanner(sectionId=");
        sb.append(strA);
        sb.append(", eventProperties=");
        sb.append(this.b);
        sb.append(", title=");
        rr4.B(sb, this.c, ", subtitle=", this.d, ", subscriptionTier=");
        sb.append(this.e);
        sb.append(", clickAction=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
