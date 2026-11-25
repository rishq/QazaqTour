package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cyk {
    public final String a;
    public final String b;
    public final double c;
    public final long d;
    public final long e;
    public final String f;
    public final boolean g;
    public final long h;
    public final String i;
    public final long j;
    public final boolean k;
    public final boolean l;
    public final String m;
    public final pyk n;
    public final ed0 o;
    public final ys0 p;

    public cyk(String str, String str2, double d, long j, long j2, String str3, boolean z, long j3, String str4, long j4, boolean z2, boolean z3, String str5, pyk pykVar) {
        ys0 analyticsValue$memories_ui;
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = d;
        this.d = j;
        this.e = j2;
        this.f = str3;
        this.g = z;
        this.h = j3;
        this.i = str4;
        this.j = j4;
        this.k = z2;
        this.l = z3;
        this.m = str5;
        this.n = pykVar;
        this.o = zi3.B(str3);
        if (pykVar == null || (analyticsValue$memories_ui = pykVar.getAnalyticsValue$memories_ui()) == null) {
            analyticsValue$memories_ui = z3 ? ys0.Recap : null;
            if (analyticsValue$memories_ui == null) {
                analyticsValue$memories_ui = ys0.Activity;
            }
        }
        this.p = analyticsValue$memories_ui;
        xc0 xc0Var = yc0.Companion;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cyk)) {
            return false;
        }
        cyk cykVar = (cyk) obj;
        return Intrinsics.f(this.a, cykVar.a) && Intrinsics.f(this.b, cykVar.b) && Double.compare(this.c, cykVar.c) == 0 && this.d == cykVar.d && this.e == cykVar.e && Intrinsics.f(this.f, cykVar.f) && this.g == cykVar.g && this.h == cykVar.h && this.i.equals(cykVar.i) && this.j == cykVar.j && this.k == cykVar.k && this.l == cykVar.l && Intrinsics.f(this.m, cykVar.m) && this.n == cykVar.n;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iB = u.b(u.b(jg3.a(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.d), 31, this.e);
        String str2 = this.f;
        int iB2 = jg3.b(jg3.b(u.b(fbu.a(u.b(jg3.b((iB + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31, this.k), 31, this.l);
        String str3 = this.m;
        int iHashCode2 = (iB2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        pyk pykVar = this.n;
        return iHashCode2 + (pykVar != null ? pykVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("MemoryAnalyticsEventData(recordingId=", this.a, ", trailId=", this.b, ", distanceMiles=");
        sbW.append(this.c);
        u.B(this.d, ", movingTimeSeconds=", ", elevationGainFeet=", sbW);
        jg3.j(this.e, ", activityUid=", this.f, sbW);
        sbW.append(", hasPhotos=");
        sbW.append(this.g);
        sbW.append(", recapTimeSeconds=");
        jg3.j(this.h, ", activityStartDateTime=", this.i, sbW);
        u.B(this.j, ", activityEndTimestamp=", ", ownedByUser=", sbW);
        cy3.r(", isPlayRecap=", ", ownerId=", sbW, this.k, this.l);
        sbW.append(this.m);
        sbW.append(", shareSource=");
        sbW.append(this.n);
        sbW.append(")");
        return sbW.toString();
    }
}
