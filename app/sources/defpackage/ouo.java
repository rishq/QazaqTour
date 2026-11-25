package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ouo extends xuo {
    public final String a;
    public final String b;
    public final String c;
    public final np4 d;
    public final String e;
    public final u8v f;

    public ouo(np4 np4Var, u8v u8vVar, String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = np4Var;
        this.e = str4;
        this.f = u8vVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ouo)) {
            return false;
        }
        ouo ouoVar = (ouo) obj;
        return Intrinsics.f(this.a, ouoVar.a) && Intrinsics.f(this.b, ouoVar.b) && Intrinsics.f(this.c, ouoVar.c) && this.d.equals(ouoVar.d) && this.e.equals(ouoVar.e) && Intrinsics.f(this.f, ouoVar.f);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iA = fbu.a((this.d.hashCode() + ((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31, 31, this.e);
        u8v u8vVar = this.f;
        return iA + (u8vVar != null ? u8vVar.hashCode() : 0);
    }

    public final String toString() {
        String strA = a9v.a(this.e);
        StringBuilder sbW = rr4.w("FeaturedCard(title=", this.a, ", subtitle=", this.b, ", imageUrl=");
        sbW.append(this.c);
        sbW.append(", clickAction=");
        sbW.append(this.d);
        sbW.append(", sectionId=");
        sbW.append(strA);
        sbW.append(", eventProperties=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }
}
