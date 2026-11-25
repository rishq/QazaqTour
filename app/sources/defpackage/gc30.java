package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gc30 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final sc30 e;
    public final sc30 f;
    public final fc30 g;
    public final sc30 h;

    public gc30(String str, String str2, String str3, String str4, sc30 sc30Var, sc30 sc30Var2, fc30 fc30Var, sc30 sc30Var3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        fc30Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = sc30Var;
        this.f = sc30Var2;
        this.g = fc30Var;
        this.h = sc30Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gc30)) {
            return false;
        }
        gc30 gc30Var = (gc30) obj;
        return Intrinsics.f(this.a, gc30Var.a) && Intrinsics.f(this.b, gc30Var.b) && Intrinsics.f(this.c, gc30Var.c) && Intrinsics.f(this.d, gc30Var.d) && this.e.equals(gc30Var.e) && this.f.equals(gc30Var.f) && this.g == gc30Var.g && Intrinsics.f(this.h, gc30Var.h);
    }

    public final int hashCode() {
        int iHashCode = (this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + fbu.a(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d)) * 31)) * 31)) * 31;
        sc30 sc30Var = this.h;
        return iHashCode + (sc30Var == null ? 0 : sc30Var.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("YearInReviewEntryCard(id=", d6e.B("YearInReviewId(value=", this.a, ")"), ", title=", this.b, ", subtitle=");
        rr4.B(sbW, this.c, ", cta=", this.d, ", badgeImageLight=");
        sbW.append(this.e);
        sbW.append(", badgeImageDark=");
        sbW.append(this.f);
        sbW.append(", backgroundColorToken=");
        sbW.append(this.g);
        sbW.append(", backgroundImage=");
        sbW.append(this.h);
        sbW.append(")");
        return sbW.toString();
    }
}
