package defpackage;

import java.time.LocalDate;
import java.time.ZonedDateTime;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vxp {
    public final LocalDate a;
    public final ZonedDateTime b;
    public final ZonedDateTime c;
    public final ZonedDateTime d;
    public final Integer e;
    public final Integer f;
    public final boolean g;
    public final String h;
    public final a0q i;
    public final String j;

    public vxp(LocalDate localDate, ZonedDateTime zonedDateTime, ZonedDateTime zonedDateTime2, ZonedDateTime zonedDateTime3, Integer num, Integer num2, boolean z, String str, a0q a0qVar, String str2) {
        this.a = localDate;
        this.b = zonedDateTime;
        this.c = zonedDateTime2;
        this.d = zonedDateTime3;
        this.e = num;
        this.f = num2;
        this.g = z;
        this.h = str;
        this.i = a0qVar;
        this.j = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vxp)) {
            return false;
        }
        vxp vxpVar = (vxp) obj;
        return this.a.equals(vxpVar.a) && Intrinsics.f(this.b, vxpVar.b) && Intrinsics.f(this.c, vxpVar.c) && Intrinsics.f(this.d, vxpVar.d) && Intrinsics.f(this.e, vxpVar.e) && Intrinsics.f(this.f, vxpVar.f) && this.g == vxpVar.g && Intrinsics.f(this.h, vxpVar.h) && Intrinsics.f(this.i, vxpVar.i) && Intrinsics.f(this.j, vxpVar.j);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        ZonedDateTime zonedDateTime = this.b;
        int iHashCode2 = (iHashCode + (zonedDateTime == null ? 0 : zonedDateTime.hashCode())) * 31;
        ZonedDateTime zonedDateTime2 = this.c;
        int iHashCode3 = (iHashCode2 + (zonedDateTime2 == null ? 0 : zonedDateTime2.hashCode())) * 31;
        ZonedDateTime zonedDateTime3 = this.d;
        int iHashCode4 = (iHashCode3 + (zonedDateTime3 == null ? 0 : zonedDateTime3.hashCode())) * 31;
        Integer num = this.e;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f;
        int iB = jg3.b((iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31, 31, this.g);
        String str = this.h;
        int iHashCode6 = (iB + (str == null ? 0 : str.hashCode())) * 31;
        a0q a0qVar = this.i;
        int iHashCode7 = (iHashCode6 + (a0qVar == null ? 0 : Long.hashCode(a0qVar.a))) * 31;
        String str2 = this.j;
        return iHashCode7 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PermitAvailabilityDate(tripDate=");
        sb.append(this.a);
        sb.append(", applicationOpensAt=");
        sb.append(this.b);
        sb.append(", applicationClosesAt=");
        sb.append(this.c);
        sb.append(", resultsAvailableAt=");
        sb.append(this.d);
        sb.append(", availableQuota=");
        sh5.x(sb, this.e, ", remaining=", this.f, ", isWalkup=");
        jg3.n(", applicationUrl=", this.h, ", periodId=", sb, this.g);
        sb.append(this.i);
        sb.append(", periodName=");
        sb.append(this.j);
        sb.append(")");
        return sb.toString();
    }
}
