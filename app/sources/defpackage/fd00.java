package defpackage;

import java.time.ZoneId;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fd00 {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final vie f;
    public final ZoneId g;
    public final zxp h;
    public final wzp i;
    public final String j;
    public final hyp k;
    public final cyp l;
    public final List m;
    public final List n;
    public final List o;
    public final List p;
    public final boolean q;
    public final List r;

    public fd00(long j, String str, String str2, String str3, String str4, vie vieVar, ZoneId zoneId, zxp zxpVar, wzp wzpVar, String str5, hyp hypVar, cyp cypVar, List list, List list2, List list3, List list4, boolean z, List list5) {
        zxpVar.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = vieVar;
        this.g = zoneId;
        this.h = zxpVar;
        this.i = wzpVar;
        this.j = str5;
        this.k = hypVar;
        this.l = cypVar;
        this.m = list;
        this.n = list2;
        this.o = list3;
        this.p = list4;
        this.q = z;
        this.r = list5;
    }

    public static fd00 a(fd00 fd00Var, List list) {
        long j = fd00Var.a;
        String str = fd00Var.b;
        String str2 = fd00Var.c;
        String str3 = fd00Var.d;
        String str4 = fd00Var.e;
        vie vieVar = fd00Var.f;
        ZoneId zoneId = fd00Var.g;
        zxp zxpVar = fd00Var.h;
        wzp wzpVar = fd00Var.i;
        String str5 = fd00Var.j;
        hyp hypVar = fd00Var.k;
        cyp cypVar = fd00Var.l;
        List list2 = fd00Var.m;
        List list3 = fd00Var.o;
        List list4 = fd00Var.p;
        boolean z = fd00Var.q;
        List list5 = fd00Var.r;
        zxpVar.getClass();
        list.getClass();
        return new fd00(j, str, str2, str3, str4, vieVar, zoneId, zxpVar, wzpVar, str5, hypVar, cypVar, list2, list, list3, list4, z, list5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof fd00) {
            fd00 fd00Var = (fd00) obj;
            if (this.a == fd00Var.a && Intrinsics.f(this.b, fd00Var.b) && Intrinsics.f(this.c, fd00Var.c) && Intrinsics.f(this.d, fd00Var.d) && Intrinsics.f(this.e, fd00Var.e) && Intrinsics.f(this.f, fd00Var.f) && Intrinsics.f(this.g, fd00Var.g) && this.h == fd00Var.h && Intrinsics.f(this.i, fd00Var.i) && Intrinsics.f(this.j, fd00Var.j) && Intrinsics.f(this.k, fd00Var.k) && Intrinsics.f(this.l, fd00Var.l) && this.m.equals(fd00Var.m) && this.n.equals(fd00Var.n) && this.o.equals(fd00Var.o) && this.p.equals(fd00Var.p) && this.q == fd00Var.q && this.r.equals(fd00Var.r)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        vie vieVar = this.f;
        int iHashCode6 = (iHashCode5 + (vieVar == null ? 0 : vieVar.hashCode())) * 31;
        ZoneId zoneId = this.g;
        int iHashCode7 = (this.h.hashCode() + ((iHashCode6 + (zoneId == null ? 0 : zoneId.hashCode())) * 31)) * 31;
        wzp wzpVar = this.i;
        int iHashCode8 = (iHashCode7 + (wzpVar == null ? 0 : wzpVar.hashCode())) * 31;
        String str5 = this.j;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        hyp hypVar = this.k;
        int iHashCode10 = (iHashCode9 + (hypVar == null ? 0 : hypVar.hashCode())) * 31;
        cyp cypVar = this.l;
        return this.r.hashCode() + jg3.b(fbu.b(fbu.b(fbu.b(fbu.b((iHashCode10 + (cypVar != null ? cypVar.hashCode() : 0)) * 31, 31, this.m), 31, this.n), 31, this.o), 31, this.p), 31, this.q);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("TrailPermit(id=", d6e.j(this.a, "Id(value=", ")"), ", name=", this.b, ", permitName=");
        rr4.B(sbW, this.c, ", parkName=", this.d, ", url=");
        sbW.append(this.e);
        sbW.append(", location=");
        sbW.append(this.f);
        sbW.append(", timezone=");
        sbW.append(this.g);
        sbW.append(", availabilityType=");
        sbW.append(this.h);
        sbW.append(", overview=");
        sbW.append(this.i);
        sbW.append(", needToKnow=");
        sbW.append(this.j);
        sbW.append(", feesAndCancellations=");
        sbW.append(this.k);
        sbW.append(", contacts=");
        sbW.append(this.l);
        sbW.append(", availabilityCalendar=");
        rr4.C(sbW, this.m, ", reminders=", this.n, ", seasons=");
        rr4.C(sbW, this.o, ", importantDates=", this.p, ", hasAvailabilityCalendarError=");
        sbW.append(this.q);
        sbW.append(", periods=");
        sbW.append(this.r);
        sbW.append(")");
        return sbW.toString();
    }
}
