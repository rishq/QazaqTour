package defpackage;

import java.time.LocalDate;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lyp {
    public final String a;
    public final LocalDate b;
    public final LocalDate c;

    public lyp(String str, LocalDate localDate, LocalDate localDate2) {
        this.a = str;
        this.b = localDate;
        this.c = localDate2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lyp)) {
            return false;
        }
        lyp lypVar = (lyp) obj;
        return Intrinsics.f(this.a, lypVar.a) && Intrinsics.f(this.b, lypVar.b) && Intrinsics.f(this.c, lypVar.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        LocalDate localDate = this.b;
        int iHashCode2 = (iHashCode + (localDate == null ? 0 : localDate.hashCode())) * 31;
        LocalDate localDate2 = this.c;
        return iHashCode2 + (localDate2 != null ? localDate2.hashCode() : 0);
    }

    public final String toString() {
        return "PermitImportantDate(description=" + this.a + ", startDate=" + this.b + ", endDate=" + this.c + ")";
    }
}
