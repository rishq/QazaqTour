package defpackage;

import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class id00 {
    public static final hd00 Companion = new hd00();
    public static final xvh[] r;
    public final Long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final Double f;
    public final Double g;
    public final String h;
    public final String i;
    public final zzp j;
    public final nzp k;
    public final kyp l;
    public final fyp m;
    public final List n;
    public final txp o;
    public final List p;
    public final List q;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        r = new xvh[]{null, null, null, null, null, null, null, null, null, null, null, null, null, myh.a(f2iVar, new e3z((byte) 23)), null, myh.a(f2iVar, new e3z((byte) 24)), myh.a(f2iVar, new e3z((byte) 25))};
    }

    public id00(int i, Long l, String str, String str2, String str3, String str4, Double d, Double d2, String str5, String str6, zzp zzpVar, nzp nzpVar, kyp kypVar, fyp fypVar, List list, txp txpVar, List list2, List list3) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = d;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = d2;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str5;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str6;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = zzpVar;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = nzpVar;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = kypVar;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = fypVar;
        }
        this.n = (i & 8192) == 0 ? y9a.b : list;
        this.o = (i & 16384) == 0 ? new rxp(y9a.b) : txpVar;
        this.p = (32768 & i) == 0 ? y9a.b : list2;
        this.q = (i & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) == 0 ? y9a.b : list3;
    }

    public static id00 a(id00 id00Var, rxp rxpVar, ArrayList arrayList, int i) {
        Long l = id00Var.a;
        String str = id00Var.b;
        String str2 = id00Var.c;
        String str3 = id00Var.d;
        String str4 = id00Var.e;
        Double d = id00Var.f;
        Double d2 = id00Var.g;
        String str5 = id00Var.h;
        String str6 = id00Var.i;
        zzp zzpVar = id00Var.j;
        nzp nzpVar = id00Var.k;
        kyp kypVar = id00Var.l;
        fyp fypVar = id00Var.m;
        List list = id00Var.n;
        txp txpVar = (i & 16384) != 0 ? id00Var.o : rxpVar;
        List list2 = (i & 32768) != 0 ? id00Var.p : arrayList;
        List list3 = id00Var.q;
        list.getClass();
        txpVar.getClass();
        list2.getClass();
        list3.getClass();
        return new id00(l, str, str2, str3, str4, d, d2, str5, str6, zzpVar, nzpVar, kypVar, fypVar, list, txpVar, list2, list3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof id00)) {
            return false;
        }
        id00 id00Var = (id00) obj;
        return Intrinsics.f(this.a, id00Var.a) && Intrinsics.f(this.b, id00Var.b) && Intrinsics.f(this.c, id00Var.c) && Intrinsics.f(this.d, id00Var.d) && Intrinsics.f(this.e, id00Var.e) && Intrinsics.f(this.f, id00Var.f) && Intrinsics.f(this.g, id00Var.g) && Intrinsics.f(this.h, id00Var.h) && Intrinsics.f(this.i, id00Var.i) && Intrinsics.f(this.j, id00Var.j) && Intrinsics.f(this.k, id00Var.k) && Intrinsics.f(this.l, id00Var.l) && Intrinsics.f(this.m, id00Var.m) && Intrinsics.f(this.n, id00Var.n) && Intrinsics.f(this.o, id00Var.o) && Intrinsics.f(this.p, id00Var.p) && Intrinsics.f(this.q, id00Var.q);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Double d = this.f;
        int iHashCode6 = (iHashCode5 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.g;
        int iHashCode7 = (iHashCode6 + (d2 == null ? 0 : d2.hashCode())) * 31;
        String str5 = this.h;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.i;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        zzp zzpVar = this.j;
        int iHashCode10 = (iHashCode9 + (zzpVar == null ? 0 : zzpVar.hashCode())) * 31;
        nzp nzpVar = this.k;
        int iHashCode11 = (iHashCode10 + (nzpVar == null ? 0 : nzpVar.hashCode())) * 31;
        kyp kypVar = this.l;
        int iHashCode12 = (iHashCode11 + (kypVar == null ? 0 : kypVar.hashCode())) * 31;
        fyp fypVar = this.m;
        return this.q.hashCode() + fbu.b((this.o.hashCode() + fbu.b((iHashCode12 + (fypVar != null ? fypVar.hashCode() : 0)) * 31, 31, this.n)) * 31, 31, this.p);
    }

    public final String toString() {
        StringBuilder sbG = hza.g("TrailPermitApiModel(id=", this.a, ", name=", this.b, ", permitName=");
        rr4.B(sbG, this.c, ", parkName=", this.d, ", url=");
        phd.o(sbG, this.e, ", latitude=", this.f, ", longitude=");
        sbG.append(this.g);
        sbG.append(", timezone=");
        sbG.append(this.h);
        sbG.append(", availabilityType=");
        sbG.append(this.i);
        sbG.append(", overview=");
        sbG.append(this.j);
        sbG.append(", needToKnow=");
        sbG.append(this.k);
        sbG.append(", feesAndCancellations=");
        sbG.append(this.l);
        sbG.append(", contacts=");
        sbG.append(this.m);
        sbG.append(", importantDates=");
        sbG.append(this.n);
        sbG.append(", availabilityCalendar=");
        sbG.append(this.o);
        sbG.append(", notifications=");
        sbG.append(this.p);
        sbG.append(", permitPeriods=");
        return u.l(")", sbG, this.q);
    }

    public id00(Long l, String str, String str2, String str3, String str4, Double d, Double d2, String str5, String str6, zzp zzpVar, nzp nzpVar, kyp kypVar, fyp fypVar, List list, txp txpVar, List list2, List list3) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.a = l;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = d;
        this.g = d2;
        this.h = str5;
        this.i = str6;
        this.j = zzpVar;
        this.k = nzpVar;
        this.l = kypVar;
        this.m = fypVar;
        this.n = list;
        this.o = txpVar;
        this.p = list2;
        this.q = list3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public id00(Long l, String str, String str2, String str3, String str4, Double d, Double d2, String str5, String str6, zzp zzpVar, nzp nzpVar, kyp kypVar, fyp fypVar, rxp rxpVar, List list, ArrayList arrayList, int i) {
        nzp nzpVar2 = (i & 1024) != 0 ? null : nzpVar;
        kyp kypVar2 = (i & 2048) != 0 ? null : kypVar;
        y9a y9aVar = y9a.b;
        this(l, str, str2, str3, str4, d, d2, str5, str6, zzpVar, nzpVar2, kypVar2, fypVar, y9aVar, rxpVar, list, (i & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) != 0 ? y9aVar : arrayList);
    }
}
