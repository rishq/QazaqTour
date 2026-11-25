package defpackage;

import java.time.ZonedDateTime;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j330 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final ZonedDateTime h;
    public final ZonedDateTime i;
    public final ZonedDateTime j;

    public j330(String str, String str2, String str3, String str4, String str5, String str6, String str7, ZonedDateTime zonedDateTime, ZonedDateTime zonedDateTime2, ZonedDateTime zonedDateTime3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = zonedDateTime;
        this.i = zonedDateTime2;
        this.j = zonedDateTime3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j330)) {
            return false;
        }
        j330 j330Var = (j330) obj;
        return this.a.equals(j330Var.a) && Intrinsics.f(this.b, j330Var.b) && Intrinsics.f(this.c, j330Var.c) && Intrinsics.f(this.d, j330Var.d) && Intrinsics.f(this.e, j330Var.e) && Intrinsics.f(this.f, j330Var.f) && Intrinsics.f(this.g, j330Var.g) && Intrinsics.f(this.h, j330Var.h) && Intrinsics.f(this.i, j330Var.i) && Intrinsics.f(this.j, j330Var.j);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.g;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        ZonedDateTime zonedDateTime = this.h;
        int iHashCode8 = (iHashCode7 + (zonedDateTime == null ? 0 : zonedDateTime.hashCode())) * 31;
        ZonedDateTime zonedDateTime2 = this.i;
        int iHashCode9 = (iHashCode8 + (zonedDateTime2 == null ? 0 : zonedDateTime2.hashCode())) * 31;
        ZonedDateTime zonedDateTime3 = this.j;
        return iHashCode9 + (zonedDateTime3 != null ? zonedDateTime3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("WildfireAlert(id=", d6e.B("Id(value=", this.a, ")"), ", title=", this.b, ", shortName=");
        rr4.B(sbW, this.c, ", content=", this.d, ", contentHtml=");
        rr4.B(sbW, this.e, ", alertType=", this.f, ", status=");
        sbW.append(this.g);
        sbW.append(", updatedAt=");
        sbW.append(this.h);
        sbW.append(", startDate=");
        sbW.append(this.i);
        sbW.append(", endDate=");
        sbW.append(this.j);
        sbW.append(")");
        return sbW.toString();
    }
}
