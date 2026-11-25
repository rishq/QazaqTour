package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class hfa {
    public static final gfa Companion = new gfa();
    public final long a;
    public final String b;
    public final String c;
    public final int d;
    public final long e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final Double m;
    public final Double n;
    public final String o;
    public final String p;

    public /* synthetic */ hfa(int i, long j, String str, String str2, int i2, long j2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Double d, Double d2, String str10, String str11) {
        if (31 != (i & 31)) {
            waj.j0(i, 31, ffa.a.getDescriptor());
            throw null;
        }
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = j2;
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str3;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str4;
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
            this.j = str7;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str8;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = str9;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = d;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = d2;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = str10;
        }
        if ((i & 32768) == 0) {
            this.p = null;
        } else {
            this.p = str11;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hfa)) {
            return false;
        }
        hfa hfaVar = (hfa) obj;
        return this.a == hfaVar.a && Intrinsics.f(this.b, hfaVar.b) && Intrinsics.f(this.c, hfaVar.c) && this.d == hfaVar.d && this.e == hfaVar.e && Intrinsics.f(this.f, hfaVar.f) && Intrinsics.f(this.g, hfaVar.g) && Intrinsics.f(this.h, hfaVar.h) && Intrinsics.f(this.i, hfaVar.i) && Intrinsics.f(this.j, hfaVar.j) && Intrinsics.f(this.k, hfaVar.k) && Intrinsics.f(this.l, hfaVar.l) && Intrinsics.f(this.m, hfaVar.m) && Intrinsics.f(this.n, hfaVar.n) && Intrinsics.f(this.o, hfaVar.o) && Intrinsics.f(this.p, hfaVar.p);
    }

    public final int hashCode() {
        int iB = u.b(d6e.a(this.d, fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31), 31, this.e);
        String str = this.f;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.h;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.i;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.j;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.k;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.l;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Double d = this.m;
        int iHashCode8 = (iHashCode7 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.n;
        int iHashCode9 = (iHashCode8 + (d2 == null ? 0 : d2.hashCode())) * 31;
        String str8 = this.o;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.p;
        return iHashCode10 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "Video(id=", ", uploadId=", this.b);
        sbS.append(", status=");
        sbS.append(this.c);
        sbS.append(", processingStatus=");
        sbS.append(this.d);
        u.B(this.e, ", userId=", ", assetId=", sbS);
        rr4.B(sbS, this.f, ", playbackId=", this.g, ", playbackPath=");
        rr4.B(sbS, this.h, ", playbackUrl=", this.i, ", thumbnailUrl=");
        rr4.B(sbS, this.j, ", title=", this.k, ", description=");
        phd.o(sbS, this.l, ", latitude=", this.m, ", longitude=");
        sbS.append(this.n);
        sbS.append(", resourceType=");
        sbS.append(this.o);
        sbS.append(", createdAt=");
        return u.p(sbS, this.p, ")");
    }
}
