package defpackage;

import java.time.LocalDate;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vw00 implements xw00 {
    public final LocalDate a;
    public final int b;

    public vw00(LocalDate localDate, int i) {
        this.a = localDate;
        this.b = i;
    }

    @Override // defpackage.xw00
    public final int b() {
        return this.b;
    }

    @Override // defpackage.xw00
    public final LocalDate c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vw00)) {
            return false;
        }
        vw00 vw00Var = (vw00) obj;
        return Intrinsics.f(this.a, vw00Var.a) && this.b == vw00Var.b;
    }

    public final int hashCode() {
        LocalDate localDate = this.a;
        return Integer.hashCode(this.b) + ((localDate == null ? 0 : localDate.hashCode()) * 31);
    }

    public final String toString() {
        return "Active(selectedDate=" + this.a + ", displayedMonthIndex=" + this.b + ")";
    }
}
