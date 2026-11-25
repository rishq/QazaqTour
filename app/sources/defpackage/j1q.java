package defpackage;

import java.time.YearMonth;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j1q {
    public final YearMonth a;
    public final tfg b;

    public j1q(YearMonth yearMonth, tfg tfgVar) {
        this.a = yearMonth;
        this.b = tfgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1q)) {
            return false;
        }
        j1q j1qVar = (j1q) obj;
        return this.a.equals(j1qVar.a) && this.b.equals(j1qVar.b);
    }

    public final int hashCode() {
        return this.b.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PermitTripDateMonth(month=" + this.a + ", cells=" + this.b + ")";
    }
}
