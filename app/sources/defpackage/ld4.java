package defpackage;

import java.time.Instant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ld4 {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final id4 f;
    public final Instant g;
    public final Instant h;
    public final kd4 i;
    public final fd4 j;
    public final hd4 k;

    public ld4(long j, String str, String str2, String str3, String str4, id4 id4Var, Instant instant, Instant instant2, kd4 kd4Var, fd4 fd4Var, hd4 hd4Var) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        id4Var.getClass();
        instant.getClass();
        instant2.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = id4Var;
        this.g = instant;
        this.h = instant2;
        this.i = kd4Var;
        this.j = fd4Var;
        this.k = hd4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ld4)) {
            return false;
        }
        ld4 ld4Var = (ld4) obj;
        return q30.a(this.a, ld4Var.a) && Intrinsics.f(this.b, ld4Var.b) && Intrinsics.f(this.c, ld4Var.c) && Intrinsics.f(this.d, ld4Var.d) && Intrinsics.f(this.e, ld4Var.e) && this.f == ld4Var.f && Intrinsics.f(this.g, ld4Var.g) && Intrinsics.f(this.h, ld4Var.h) && this.i.equals(ld4Var.i) && Intrinsics.f(this.j, ld4Var.j) && Intrinsics.f(this.k, ld4Var.k);
    }

    public final int hashCode() {
        int iHashCode = (this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + fbu.a(fbu.a(fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e)) * 31)) * 31)) * 31)) * 31;
        fd4 fd4Var = this.j;
        int iHashCode2 = (iHashCode + (fd4Var == null ? 0 : fd4Var.hashCode())) * 31;
        hd4 hd4Var = this.k;
        return iHashCode2 + (hd4Var != null ? hd4Var.hashCode() : 0);
    }

    public final String toString() {
        String strB = q30.b(this.a);
        String strI = uf30.I(this.b);
        String strR = e250.R(this.e);
        StringBuilder sbW = rr4.w("Challenge(id=", strB, ", uId=", strI, ", title=");
        rr4.B(sbW, this.c, ", subTitle=", this.d, ", logoUrl=");
        sbW.append(strR);
        sbW.append(", status=");
        sbW.append(this.f);
        sbW.append(", startsOn=");
        sbW.append(this.g);
        sbW.append(", endsOn=");
        sbW.append(this.h);
        sbW.append(", userProgress=");
        sbW.append(this.i);
        sbW.append(", socialProof=");
        sbW.append(this.j);
        sbW.append(", sponsor=");
        sbW.append(this.k);
        sbW.append(")");
        return sbW.toString();
    }
}
