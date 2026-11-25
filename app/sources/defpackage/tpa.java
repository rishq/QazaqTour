package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tpa {
    public final long a;
    public final String b;
    public final double c;
    public final double d;
    public final Long e;
    public final Long f;
    public final spa g;
    public final Long h;
    public final Long i;
    public final Long j;
    public final Long k;
    public final Long l;
    public final rpa m;

    public /* synthetic */ tpa(String str, double d, double d2, Long l, Long l2, spa spaVar, Long l3, Long l4, Long l5, Long l6, Long l7, rpa rpaVar, int i) {
        this(0L, str, d, d2, l, (i & 32) != 0 ? null : l2, (i & 64) != 0 ? null : spaVar, (i & 128) != 0 ? null : l3, (i & 256) != 0 ? null : l4, (i & 512) != 0 ? null : l5, (i & 1024) != 0 ? null : l6, (i & 2048) != 0 ? null : l7, (i & 4096) != 0 ? null : rpaVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tpa)) {
            return false;
        }
        tpa tpaVar = (tpa) obj;
        return this.a == tpaVar.a && Intrinsics.f(this.b, tpaVar.b) && Double.compare(this.c, tpaVar.c) == 0 && Double.compare(this.d, tpaVar.d) == 0 && Intrinsics.f(this.e, tpaVar.e) && Intrinsics.f(this.f, tpaVar.f) && this.g == tpaVar.g && Intrinsics.f(this.h, tpaVar.h) && Intrinsics.f(this.i, tpaVar.i) && Intrinsics.f(this.j, tpaVar.j) && Intrinsics.f(this.k, tpaVar.k) && Intrinsics.f(this.l, tpaVar.l) && this.m == tpaVar.m;
    }

    public final int hashCode() {
        int iA = jg3.a(this.d, jg3.a(this.c, fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31), 31);
        Long l = this.e;
        int iHashCode = (iA + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.f;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        spa spaVar = this.g;
        int iHashCode3 = (iHashCode2 + (spaVar == null ? 0 : spaVar.hashCode())) * 31;
        Long l3 = this.h;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.i;
        int iHashCode5 = (iHashCode4 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.j;
        int iHashCode6 = (iHashCode5 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.k;
        int iHashCode7 = (iHashCode6 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.l;
        int iHashCode8 = (iHashCode7 + (l7 == null ? 0 : l7.hashCode())) * 31;
        rpa rpaVar = this.m;
        return iHashCode8 + (rpaVar != null ? rpaVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "EntityConditionReport(_rowId=", ", uid=", this.b);
        jg3.o(sbS, ", latitude=", this.c, ", longitude=");
        sbS.append(this.d);
        sbS.append(", timestampMillis=");
        sbS.append(this.e);
        sbS.append(", geoServiceId=");
        sbS.append(this.f);
        sbS.append(", source=");
        sbS.append(this.g);
        sbS.append(", sourceId=");
        sbS.append(this.h);
        sbS.append(", userId=");
        sbS.append(this.i);
        sbS.append(", mapRemoteId=");
        sbS.append(this.j);
        sbS.append(", trailId=");
        sbS.append(this.k);
        sbS.append(", expiresAtMillis=");
        sbS.append(this.l);
        sbS.append(", reportedByType=");
        sbS.append(this.m);
        sbS.append(")");
        return sbS.toString();
    }

    public tpa(long j, String str, double d, double d2, Long l, Long l2, spa spaVar, Long l3, Long l4, Long l5, Long l6, Long l7, rpa rpaVar) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = d;
        this.d = d2;
        this.e = l;
        this.f = l2;
        this.g = spaVar;
        this.h = l3;
        this.i = l4;
        this.j = l5;
        this.k = l6;
        this.l = l7;
        this.m = rpaVar;
    }
}
