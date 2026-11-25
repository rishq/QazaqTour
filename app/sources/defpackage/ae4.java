package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class ae4 {
    public static final zd4 Companion = new zd4();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final k9h f;
    public final k9h g;
    public final oyw h;
    public final q3h i;

    public /* synthetic */ ae4(int i, String str, String str2, String str3, String str4, String str5, k9h k9hVar, k9h k9hVar2, oyw oywVar, q3h q3hVar) {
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
            this.f = k9hVar;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = k9hVar2;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = oywVar;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = q3hVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ae4)) {
            return false;
        }
        ae4 ae4Var = (ae4) obj;
        return Intrinsics.f(this.a, ae4Var.a) && Intrinsics.f(this.b, ae4Var.b) && Intrinsics.f(this.c, ae4Var.c) && Intrinsics.f(this.d, ae4Var.d) && Intrinsics.f(this.e, ae4Var.e) && Intrinsics.f(this.f, ae4Var.f) && Intrinsics.f(this.g, ae4Var.g) && Intrinsics.f(this.h, ae4Var.h) && Intrinsics.f(this.i, ae4Var.i);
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
        k9h k9hVar = this.f;
        int iHashCode6 = (iHashCode5 + (k9hVar == null ? 0 : k9hVar.hashCode())) * 31;
        k9h k9hVar2 = this.g;
        int iHashCode7 = (iHashCode6 + (k9hVar2 == null ? 0 : k9hVar2.hashCode())) * 31;
        oyw oywVar = this.h;
        int iHashCode8 = (iHashCode7 + (oywVar == null ? 0 : oywVar.hashCode())) * 31;
        q3h q3hVar = this.i;
        return iHashCode8 + (q3hVar != null ? q3hVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ChallengeCarouselItemDto(ctaTitle=", this.a, ", badgeLabel=", this.b, ", backgroundColor=");
        rr4.B(sbW, this.c, ", darkModeBackgroundColor=", this.d, ", backgroundImageUrl=");
        sbW.append(this.e);
        sbW.append(", clickAction=");
        sbW.append(this.f);
        sbW.append(", backgroundClickAction=");
        sbW.append(this.g);
        sbW.append(", sponsor=");
        sbW.append(this.h);
        sbW.append(", eventProperties=");
        sbW.append(this.i);
        sbW.append(")");
        return sbW.toString();
    }
}
