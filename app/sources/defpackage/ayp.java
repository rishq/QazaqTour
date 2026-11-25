package defpackage;

import java.time.LocalDate;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ayp {
    public final LocalDate a;
    public final String b;

    public ayp(LocalDate localDate, String str) {
        localDate.getClass();
        this.a = localDate;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ayp)) {
            return false;
        }
        ayp aypVar = (ayp) obj;
        return Intrinsics.f(this.a, aypVar.a) && Intrinsics.f(this.b, aypVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "PermitBookingViewState(tripDate=" + this.a + ", applicationUrl=" + this.b + ")";
    }
}
