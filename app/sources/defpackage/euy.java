package defpackage;

import java.time.Month;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class euy implements guy {
    public final Month a;
    public final int b;

    public euy(Month month, int i) {
        this.a = month;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof euy)) {
            return false;
        }
        euy euyVar = (euy) obj;
        return this.a == euyVar.a && this.b == euyVar.b;
    }

    public final int hashCode() {
        Month month = this.a;
        return Integer.hashCode(this.b) + ((month == null ? 0 : month.hashCode()) * 31);
    }

    public final String toString() {
        return "MonthAndLength(month=" + this.a + ", daysCount=" + this.b + ")";
    }
}
