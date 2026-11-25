package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class eqg implements nqg {
    public final String a;
    public final String b;
    public final kiy c;
    public final String d;
    public final xa6 e;

    public eqg(String str, String str2, kiy kiyVar, String str3, xa6 xa6Var) {
        this.a = str;
        this.b = str2;
        this.c = kiyVar;
        this.d = str3;
        this.e = xa6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eqg)) {
            return false;
        }
        eqg eqgVar = (eqg) obj;
        return Intrinsics.f(this.a, eqgVar.a) && Intrinsics.f(this.b, eqgVar.b) && this.c == eqgVar.c && Intrinsics.f(this.d, eqgVar.d) && Intrinsics.f(this.e, eqgVar.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        kiy kiyVar = this.c;
        int iHashCode3 = (iHashCode2 + (kiyVar == null ? 0 : kiyVar.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        xa6 xa6Var = this.e;
        return iHashCode4 + (xa6Var != null ? xa6Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("BodySection(titleText=", this.a, ", paragraphText=", this.b, ", paragraphTextColor=");
        sbW.append(this.c);
        sbW.append(", imageUrl=");
        sbW.append(this.d);
        sbW.append(", ctaViewState=");
        sbW.append(this.e);
        sbW.append(")");
        return sbW.toString();
    }
}
