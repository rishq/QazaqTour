package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hwb extends pwb {
    public final String a;
    public final String b;
    public final Long c;
    public final String d;
    public final String e;
    public final Integer f;
    public final String g;

    public hwb(String str, String str2, Long l, String str3, String str4, Integer num, String str5) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = l;
        this.d = str3;
        this.e = str4;
        this.f = num;
        this.g = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hwb)) {
            return false;
        }
        hwb hwbVar = (hwb) obj;
        return this.a.equals(hwbVar.a) && Intrinsics.f(this.b, hwbVar.b) && Intrinsics.f(this.c, hwbVar.c) && Intrinsics.f(this.d, hwbVar.d) && Intrinsics.f(this.e, hwbVar.e) && Intrinsics.f(this.f, hwbVar.f) && Intrinsics.f(this.g, hwbVar.g);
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
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Guide(objectId=", this.a, ", name=", this.b, ", id=");
        h18.s(sbW, this.c, ", slug=", this.d, ", backgroundColor=");
        h18.u(sbW, this.e, ", trailCount=", this.f, ", photoUrl=");
        return u.p(sbW, this.g, ")");
    }
}
