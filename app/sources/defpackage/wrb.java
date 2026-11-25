package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wrb extends jsb {
    public final long a;
    public final vie b;
    public final String c;
    public final String d;
    public final boolean e;
    public final lqq f;
    public final String g;
    public final double h;

    public wrb(long j, vie vieVar, String str, String str2, boolean z, lqq lqqVar, String str3, double d) {
        this.a = j;
        this.b = vieVar;
        this.c = str;
        this.d = str2;
        this.e = z;
        this.f = lqqVar;
        this.g = str3;
        this.h = d;
    }

    public final vie a() {
        return this.b;
    }

    public final boolean b() {
        return this.e;
    }

    public final String c() {
        return this.c;
    }

    public final double d() {
        return this.h;
    }

    public final long e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wrb)) {
            return false;
        }
        wrb wrbVar = (wrb) obj;
        return ulq.b(this.a, wrbVar.a) && this.b.equals(wrbVar.b) && this.c.equals(wrbVar.c) && this.d.equals(wrbVar.d) && this.e == wrbVar.e && this.f == wrbVar.f && Intrinsics.f(this.g, wrbVar.g) && Double.compare(this.h, wrbVar.h) == 0;
    }

    public final lqq f() {
        return this.f;
    }

    public final int hashCode() {
        int iHashCode = (this.f.hashCode() + jg3.b(fbu.a(fbu.a(jwo.a(this.b, Long.hashCode(this.a) * 31, 31), 31, this.c), 31, this.d), 31, this.e)) * 31;
        String str = this.g;
        return Double.hashCode(this.h) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        String strC = ulq.c(this.a);
        String strB = d6e.B("ObjectId(value=", this.d, ")");
        String strH = u.h("Popularity(value=", this.h, ")");
        StringBuilder sb = new StringBuilder("ExploreSearchPoi(remoteId=");
        sb.append(strC);
        sb.append(", geoLocation=");
        sb.append(this.b);
        sb.append(", name=");
        rr4.B(sb, this.c, ", objectId=", strB, ", hasProfilePhoto=");
        sb.append(this.e);
        sb.append(", type=");
        sb.append(this.f);
        sb.append(", typeLabel=");
        return rr4.r(sb, this.g, ", popularity=", strH, ")");
    }
}
