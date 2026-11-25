package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fc8 {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final int h;
    public final long i;

    public fc8(long j, String str, String str2, String str3, String str4, String str5, String str6, int i, long j2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = i;
        this.i = j2;
    }

    public static fc8 a(fc8 fc8Var, String str, String str2, String str3, int i, int i2) {
        long j = fc8Var.a;
        String str4 = fc8Var.b;
        if ((i2 & 4) != 0) {
            str = fc8Var.c;
        }
        String str5 = str;
        String str6 = fc8Var.d;
        String str7 = (i2 & 16) != 0 ? fc8Var.e : str2;
        String str8 = fc8Var.f;
        String str9 = (i2 & 64) != 0 ? fc8Var.g : str3;
        int i3 = (i2 & 128) != 0 ? fc8Var.h : i;
        long j2 = fc8Var.i;
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        return new fc8(j, str4, str5, str6, str7, str8, str9, i3, j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fc8)) {
            return false;
        }
        fc8 fc8Var = (fc8) obj;
        return this.a == fc8Var.a && Intrinsics.f(this.b, fc8Var.b) && Intrinsics.f(this.c, fc8Var.c) && Intrinsics.f(this.d, fc8Var.d) && Intrinsics.f(this.e, fc8Var.e) && Intrinsics.f(this.f, fc8Var.f) && Intrinsics.f(this.g, fc8Var.g) && this.h == fc8Var.h && this.i == fc8Var.i;
    }

    public final int hashCode() {
        return Long.hashCode(this.i) + d6e.a(this.h, fbu.a(fbu.a(fbu.a(fbu.a(fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "EntityAreaDownloadRequest(_rowId=", ", areaName=", this.b);
        rr4.B(sbS, ", areaBoundaryGeometry=", this.c, ", mapResolutionCategory=", this.d);
        rr4.B(sbS, ", workerId=", this.e, ", layer=", this.f);
        sbS.append(", downloadStatus=");
        sbS.append(this.g);
        sbS.append(", attempts=");
        sbS.append(this.h);
        return hza.c(this.i, ", expirationTimestamp=", ")", sbS);
    }
}
