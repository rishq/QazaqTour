package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class azw {
    public static final zyw Companion = new zyw();
    public final syw a;
    public final String b;
    public final String c;
    public final String d;

    public /* synthetic */ azw(int i, syw sywVar, String str, String str2, String str3) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = sywVar;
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
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof azw)) {
            return false;
        }
        azw azwVar = (azw) obj;
        return Intrinsics.f(this.a, azwVar.a) && Intrinsics.f(this.b, azwVar.b) && Intrinsics.f(this.c, azwVar.c) && Intrinsics.f(this.d, azwVar.d);
    }

    public final int hashCode() {
        syw sywVar = this.a;
        int iHashCode = (sywVar == null ? 0 : sywVar.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SponsoredCtaDto(sponsorLogoImage=");
        sb.append(this.a);
        sb.append(", sponsorName=");
        sb.append(this.b);
        sb.append(", text=");
        return rr4.r(sb, this.c, ", publishDateText=", this.d, ")");
    }
}
