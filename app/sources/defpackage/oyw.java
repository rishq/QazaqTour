package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class oyw {
    public static final nyw Companion = new nyw();
    public final String a;
    public final String b;
    public final String c;
    public final syw d;

    public /* synthetic */ oyw(int i, syw sywVar, String str, String str2, String str3) {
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
            this.d = sywVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oyw)) {
            return false;
        }
        oyw oywVar = (oyw) obj;
        return Intrinsics.f(this.a, oywVar.a) && Intrinsics.f(this.b, oywVar.b) && Intrinsics.f(this.c, oywVar.c) && Intrinsics.f(this.d, oywVar.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        syw sywVar = this.d;
        return iHashCode3 + (sywVar != null ? sywVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("SponsorDto(text=", this.a, ", sponsorName=", this.b, ", publishDateText=");
        sbW.append(this.c);
        sbW.append(", sponsorLogoImage=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
