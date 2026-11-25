package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kvo implements svo {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final np4 e;
    public final u8v f;

    public kvo(np4 np4Var, u8v u8vVar, String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = np4Var;
        this.f = u8vVar;
    }

    @Override // defpackage.svo
    public final u8v b() {
        return this.f;
    }

    @Override // defpackage.svo
    public final String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kvo)) {
            return false;
        }
        kvo kvoVar = (kvo) obj;
        return this.a.equals(kvoVar.a) && Intrinsics.f(this.b, kvoVar.b) && Intrinsics.f(this.c, kvoVar.c) && Intrinsics.f(this.d, kvoVar.d) && this.e.equals(kvoVar.e) && Intrinsics.f(this.f, kvoVar.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (this.e.hashCode() + ((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31;
        u8v u8vVar = this.f;
        return iHashCode4 + (u8vVar != null ? u8vVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("FeaturedCard(sectionId=", a9v.a(this.a), ", title=", this.b, ", subtitle=");
        rr4.B(sbW, this.c, ", imageUrl=", this.d, ", clickAction=");
        sbW.append(this.e);
        sbW.append(", eventProperties=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }
}
