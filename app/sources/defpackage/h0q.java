package defpackage;

import java.time.LocalDate;
import java.time.ZonedDateTime;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h0q {
    public final LocalDate a;
    public final ZonedDateTime b;
    public final ZonedDateTime c;
    public final f0q d;
    public final boolean e;
    public final boolean f;

    public h0q(LocalDate localDate, ZonedDateTime zonedDateTime, ZonedDateTime zonedDateTime2, f0q f0qVar, boolean z, boolean z2) {
        localDate.getClass();
        this.a = localDate;
        this.b = zonedDateTime;
        this.c = zonedDateTime2;
        this.d = f0qVar;
        this.e = z;
        this.f = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0q)) {
            return false;
        }
        h0q h0qVar = (h0q) obj;
        return Intrinsics.f(this.a, h0qVar.a) && Intrinsics.f(this.b, h0qVar.b) && Intrinsics.f(this.c, h0qVar.c) && Intrinsics.f(this.d, h0qVar.d) && this.e == h0qVar.e && this.f == h0qVar.f;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        ZonedDateTime zonedDateTime = this.b;
        int iHashCode2 = (iHashCode + (zonedDateTime == null ? 0 : zonedDateTime.hashCode())) * 31;
        ZonedDateTime zonedDateTime2 = this.c;
        int iHashCode3 = (iHashCode2 + (zonedDateTime2 == null ? 0 : zonedDateTime2.hashCode())) * 31;
        f0q f0qVar = this.d;
        return Boolean.hashCode(this.f) + jg3.b((iHashCode3 + (f0qVar != null ? Long.hashCode(f0qVar.a) : 0)) * 31, 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PermitReminderCardState(tripDate=");
        sb.append(this.a);
        sb.append(", lotteryOpensAt=");
        sb.append(this.b);
        sb.append(", lotteryClosesAt=");
        sb.append(this.c);
        sb.append(", reminderId=");
        sb.append(this.d);
        sb.append(", isUpdating=");
        return rr4.m(", hasFailed=", ")", sb, this.e, this.f);
    }
}
