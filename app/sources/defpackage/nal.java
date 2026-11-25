package defpackage;

import java.time.YearMonth;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nal {
    public final YearMonth a;
    public final int b;
    public final Set c;

    public nal(YearMonth yearMonth, int i, Set set) {
        this.a = yearMonth;
        this.b = i;
        this.c = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nal)) {
            return false;
        }
        nal nalVar = (nal) obj;
        return this.a.equals(nalVar.a) && this.b == nalVar.b && this.c.equals(nalVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + d6e.a(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "MonthlyStreak(currentMonth=" + this.a + ", consecutiveMonths=" + this.b + ", activeMonths=" + this.c + ")";
    }
}
