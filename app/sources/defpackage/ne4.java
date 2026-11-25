package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class ne4 {
    public static final me4 Companion = new me4();
    public final String a;
    public final String b;
    public final String c;
    public final qe4 d;

    public /* synthetic */ ne4(int i, String str, String str2, String str3, qe4 qe4Var) {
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
            this.d = qe4Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ne4)) {
            return false;
        }
        ne4 ne4Var = (ne4) obj;
        return Intrinsics.f(this.a, ne4Var.a) && Intrinsics.f(this.b, ne4Var.b) && Intrinsics.f(this.c, ne4Var.c) && Intrinsics.f(this.d, ne4Var.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        qe4 qe4Var = this.d;
        return iHashCode3 + (qe4Var != null ? qe4Var.hashCode() : 0);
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
