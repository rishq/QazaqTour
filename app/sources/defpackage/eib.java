package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class eib {
    public static final dib Companion = new dib();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final syw f;

    public /* synthetic */ eib(int i, String str, String str2, String str3, String str4, String str5, syw sywVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str5;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = sywVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eib)) {
            return false;
        }
        eib eibVar = (eib) obj;
        return Intrinsics.f(this.a, eibVar.a) && Intrinsics.f(this.b, eibVar.b) && Intrinsics.f(this.c, eibVar.c) && Intrinsics.f(this.d, eibVar.d) && Intrinsics.f(this.e, eibVar.e) && Intrinsics.f(this.f, eibVar.f);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        syw sywVar = this.f;
        return iHashCode5 + (sywVar != null ? sywVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ExploreMoreCardDto(slug=", this.a, ", title=", this.b, ", subtitle=");
        rr4.B(sbW, this.c, ", imageUrl=", this.d, ", sponsorName=");
        sbW.append(this.e);
        sbW.append(", sponsorLogoImage=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }
}
