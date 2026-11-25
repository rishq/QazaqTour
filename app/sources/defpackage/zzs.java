package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zzs {
    public final long a;
    public final String b;
    public final int c;
    public final int d;
    public final boolean e;
    public final List f;
    public final List g;
    public final List h;
    public final String i;
    public final String j;
    public final Integer k;

    public zzs(long j, String str, int i, int i2, List list, List list2, List list3, String str2, String str3, Integer num, int i3) {
        i = (i3 & 4) != 0 ? 1 : i;
        i2 = (i3 & 8) != 0 ? 30 : i2;
        list = (i3 & 32) != 0 ? null : list;
        list2 = (i3 & 64) != 0 ? null : list2;
        list3 = (i3 & 128) != 0 ? null : list3;
        str2 = (i3 & 256) != 0 ? null : str2;
        str3 = (i3 & 512) != 0 ? null : str3;
        num = (i3 & 1024) != 0 ? null : num;
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = i;
        this.d = i2;
        this.e = true;
        this.f = list;
        this.g = list2;
        this.h = list3;
        this.i = str2;
        this.j = str3;
        this.k = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzs)) {
            return false;
        }
        zzs zzsVar = (zzs) obj;
        return this.a == zzsVar.a && this.b.equals(zzsVar.b) && this.c == zzsVar.c && this.d == zzsVar.d && this.e == zzsVar.e && Intrinsics.f(this.f, zzsVar.f) && Intrinsics.f(this.g, zzsVar.g) && Intrinsics.f(this.h, zzsVar.h) && Intrinsics.f(this.i, zzsVar.i) && Intrinsics.f(this.j, zzsVar.j) && Intrinsics.f(this.k, zzsVar.k);
    }

    public final int hashCode() {
        int iB = jg3.b(d6e.a(this.d, d6e.a(this.c, fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31), 31), 31, this.e);
        List list = this.f;
        int iHashCode = (iB + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.g;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List list3 = this.h;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str = this.i;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.j;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.k;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "RemoteReviewsRequest(trailRemoteId=", ", sortKey=", this.b);
        fbu.r(this.c, this.d, ", page=", ", perPage=", sbS);
        sbS.append(", includeActivityFacets=");
        sbS.append(this.e);
        sbS.append(", activities=");
        sbS.append(this.f);
        sbS.append(", months=");
        sbS.append(this.g);
        sbS.append(", ratings=");
        sbS.append(this.h);
        rr4.B(sbS, ", query=", this.i, ", after=", this.j);
        sbS.append(", limit=");
        sbS.append(this.k);
        sbS.append(")");
        return sbS.toString();
    }
}
