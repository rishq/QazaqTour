package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mwb extends pwb {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final ppx g;

    public mwb(String str, String str2, String str3, String str4, String str5, String str6, ppx ppxVar) {
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = ppxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mwb)) {
            return false;
        }
        mwb mwbVar = (mwb) obj;
        return this.a.equals(mwbVar.a) && Intrinsics.f(this.b, mwbVar.b) && Intrinsics.f(this.c, mwbVar.c) && Intrinsics.f(this.d, mwbVar.d) && Intrinsics.f(this.e, mwbVar.e) && Intrinsics.f(this.f, mwbVar.f) && this.g.equals(mwbVar.g);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        return this.g.hashCode() + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Poi(objectId=", this.a, ", name=", this.b, ", highlightedName=");
        rr4.B(sbW, this.c, ", typeLabel=", this.d, ", locationLabel=");
        rr4.B(sbW, this.e, ", subtype=", this.f, ", locationInfo=");
        sbW.append(this.g);
        sbW.append(")");
        return sbW.toString();
    }
}
