package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fwb extends pwb {
    public final String a;
    public final String b;
    public final Long c;
    public final String d;
    public final String e;
    public final Integer f;
    public final String g;
    public final String h;

    public fwb(Integer num, Long l, String str, String str2, String str3, String str4, String str5, String str6) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = l;
        this.d = str3;
        this.e = str4;
        this.f = num;
        this.g = str5;
        this.h = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fwb)) {
            return false;
        }
        fwb fwbVar = (fwb) obj;
        return this.a.equals(fwbVar.a) && Intrinsics.f(this.b, fwbVar.b) && Intrinsics.f(this.c, fwbVar.c) && Intrinsics.f(this.d, fwbVar.d) && Intrinsics.f(this.e, fwbVar.e) && Intrinsics.f(this.f, fwbVar.f) && Intrinsics.f(this.g, fwbVar.g) && Intrinsics.f(this.h, fwbVar.h);
    }

    public final int hashCode() {
        int iA = fbu.a(this.a.hashCode() * 31, 31, this.b);
        Long l = this.c;
        int iHashCode = (iA + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ExploreCollection(objectId=", this.a, ", name=", this.b, ", id=");
        h18.s(sbW, this.c, ", slug=", this.d, ", photoUrl=");
        h18.u(sbW, this.e, ", trailCount=", this.f, ", typeLabel=");
        return rr4.r(sbW, this.g, ", locationLabel=", this.h, ")");
    }
}
