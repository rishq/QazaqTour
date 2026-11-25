package defpackage;

import java.time.LocalDate;
import java.time.ZonedDateTime;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class x0q {
    public final LocalDate a;
    public final LocalDate b;
    public final String c;
    public final ZonedDateTime d;
    public final ZonedDateTime e;
    public final ZonedDateTime f;
    public final String g;

    public x0q(LocalDate localDate, LocalDate localDate2, String str, ZonedDateTime zonedDateTime, ZonedDateTime zonedDateTime2, ZonedDateTime zonedDateTime3, String str2) {
        this.a = localDate;
        this.b = localDate2;
        this.c = str;
        this.d = zonedDateTime;
        this.e = zonedDateTime2;
        this.f = zonedDateTime3;
        this.g = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0q)) {
            return false;
        }
        x0q x0qVar = (x0q) obj;
        return this.a.equals(x0qVar.a) && Intrinsics.f(this.b, x0qVar.b) && Intrinsics.f(this.c, x0qVar.c) && Intrinsics.f(this.d, x0qVar.d) && Intrinsics.f(this.e, x0qVar.e) && Intrinsics.f(this.f, x0qVar.f) && Intrinsics.f(this.g, x0qVar.g);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        LocalDate localDate = this.b;
        int iHashCode2 = (iHashCode + (localDate == null ? 0 : localDate.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        ZonedDateTime zonedDateTime = this.d;
        int iHashCode4 = (iHashCode3 + (zonedDateTime == null ? 0 : zonedDateTime.hashCode())) * 31;
        ZonedDateTime zonedDateTime2 = this.e;
        int iHashCode5 = (iHashCode4 + (zonedDateTime2 == null ? 0 : zonedDateTime2.hashCode())) * 31;
        ZonedDateTime zonedDateTime3 = this.f;
        int iHashCode6 = (iHashCode5 + (zonedDateTime3 == null ? 0 : zonedDateTime3.hashCode())) * 31;
        String str2 = this.g;
        return iHashCode6 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PermitSeason(startDate=");
        sb.append(this.a);
        sb.append(", endDate=");
        sb.append(this.b);
        sb.append(", name=");
        sb.append(this.c);
        sb.append(", applicationOpensAt=");
        sb.append(this.d);
        sb.append(", applicationClosesAt=");
        sb.append(this.e);
        sb.append(", resultsAvailableAt=");
        sb.append(this.f);
        sb.append(", applicationUrl=");
        return u.p(sb, this.g, ")");
    }
}
