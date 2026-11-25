package defpackage;

import java.time.Instant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gg20 {
    public final long a;
    public final String b;
    public final long c;
    public final si20 d;
    public final int e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final vie k;
    public final ji20 l;
    public final Instant m;

    public gg20(long j, String str, long j2, si20 si20Var, int i, String str2, String str3, String str4, String str5, String str6, vie vieVar, ji20 ji20Var, Instant instant) {
        str.getClass();
        si20Var.getClass();
        this.a = j;
        this.b = str;
        this.c = j2;
        this.d = si20Var;
        this.e = i;
        this.f = str2;
        this.g = str3;
        this.h = str4;
        this.i = str5;
        this.j = str6;
        this.k = vieVar;
        this.l = ji20Var;
        this.m = instant;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof gg20) {
            gg20 gg20Var = (gg20) obj;
            if (this.a == gg20Var.a && Intrinsics.f(this.b, gg20Var.b) && this.c == gg20Var.c && this.d == gg20Var.d && this.e == gg20Var.e && Intrinsics.f(this.f, gg20Var.f) && Intrinsics.f(this.g, gg20Var.g) && Intrinsics.f(this.h, gg20Var.h) && Intrinsics.f(this.i, gg20Var.i) && Intrinsics.f(this.j, gg20Var.j) && Intrinsics.f(this.k, gg20Var.k) && this.l == gg20Var.l && Intrinsics.f(this.m, gg20Var.m)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iA = d6e.a(this.e, (this.d.hashCode() + u.b(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c)) * 31, 31);
        String str = this.f;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.h;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.i;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.j;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        vie vieVar = this.k;
        int iHashCode6 = (iHashCode5 + (vieVar == null ? 0 : vieVar.hashCode())) * 31;
        ji20 ji20Var = this.l;
        int iHashCode7 = (iHashCode6 + (ji20Var == null ? 0 : ji20Var.hashCode())) * 31;
        Instant instant = this.m;
        return iHashCode7 + (instant != null ? instant.hashCode() : 0);
    }

    public final String toString() {
        String strJ = d6e.j(this.a, "VideoId(value=", ")");
        String strA = vi20.a(this.b);
        String strJ2 = d6e.j(this.c, "VideoOwnerId(value=", ")");
        StringBuilder sbW = rr4.w("Video(id=", strJ, ", key=", strA, ", owner=");
        sbW.append(strJ2);
        sbW.append(", status=");
        sbW.append(this.d);
        sbW.append(", processingStatus=");
        jwo.n(this.e, ", playbackPath=", this.f, ", playbackUrl=", sbW);
        rr4.B(sbW, this.g, ", thumbnailUrl=", this.h, ", title=");
        rr4.B(sbW, this.i, ", description=", this.j, ", location=");
        sbW.append(this.k);
        sbW.append(", resourceType=");
        sbW.append(this.l);
        sbW.append(", createdAt=");
        sbW.append(this.m);
        sbW.append(")");
        return sbW.toString();
    }
}
