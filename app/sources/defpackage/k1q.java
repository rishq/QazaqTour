package defpackage;

import java.time.DayOfWeek;
import java.time.LocalDate;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class k1q {
    public final tfg a;
    public final int b;
    public final LocalDate c;
    public final DayOfWeek d;

    public k1q(tfg tfgVar, int i, LocalDate localDate, DayOfWeek dayOfWeek) {
        this.a = tfgVar;
        this.b = i;
        this.c = localDate;
        this.d = dayOfWeek;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k1q)) {
            return false;
        }
        k1q k1qVar = (k1q) obj;
        return this.a.equals(k1qVar.a) && this.b == k1qVar.b && Intrinsics.f(this.c, k1qVar.c) && this.d == k1qVar.d;
    }

    public final int hashCode() {
        int iA = d6e.a(this.b, this.a.b.hashCode() * 31, 31);
        LocalDate localDate = this.c;
        return this.d.hashCode() + ((iA + (localDate == null ? 0 : localDate.hashCode())) * 31);
    }

    public final String toString() {
        return "PermitTripDates(months=" + this.a + ", displayedMonthIndex=" + this.b + ", selectedDate=" + this.c + ", firstDayOfWeek=" + this.d + ")";
    }
}
