package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class htt {
    public final long a;
    public final String b;
    public final String c;
    public final int d;
    public final List e;
    public final List f;
    public final List g;
    public final String h;

    public htt(long j, String str, String str2, int i, List list, List list2, List list3, String str3) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = list;
        this.f = list2;
        this.g = list3;
        this.h = str3;
    }

    public final List a() {
        return this.e;
    }

    public final String b() {
        return this.c;
    }

    public final int c() {
        return this.d;
    }

    public final List d() {
        return this.f;
    }

    public final String e() {
        return this.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof htt)) {
            return false;
        }
        htt httVar = (htt) obj;
        return this.a == httVar.a && Intrinsics.f(this.b, httVar.b) && Intrinsics.f(this.c, httVar.c) && this.d == httVar.d && Intrinsics.f(this.e, httVar.e) && Intrinsics.f(this.f, httVar.f) && Intrinsics.f(this.g, httVar.g) && Intrinsics.f(this.h, httVar.h);
    }

    public final List f() {
        return this.g;
    }

    public final String g() {
        return this.b;
    }

    public final long h() {
        return this.a;
    }

    public final int hashCode() {
        int iA = fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        int iA2 = d6e.a(this.d, (iA + (str == null ? 0 : str.hashCode())) * 31, 31);
        List list = this.e;
        int iHashCode = (iA2 + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.f;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List list3 = this.g;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str2 = this.h;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "ReviewsRequest(trailRemoteId=", ", sortKey=", this.b);
        sbS.append(", after=");
        sbS.append(this.c);
        sbS.append(", limit=");
        sbS.append(this.d);
        sbS.append(", activities=");
        sbS.append(this.e);
        sbS.append(", months=");
        sbS.append(this.f);
        sbS.append(", ratings=");
        sbS.append(this.g);
        sbS.append(", query=");
        sbS.append(this.h);
        sbS.append(")");
        return sbS.toString();
    }
}
