package defpackage;

import java.time.Month;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sl00 {
    public final Month a;
    public final double b;
    public final int c;

    public sl00(Month month, double d, int i) {
        this.a = month;
        this.b = d;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sl00)) {
            return false;
        }
        sl00 sl00Var = (sl00) obj;
        return this.a == sl00Var.a && Double.compare(this.b, sl00Var.b) == 0 && this.c == sl00Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + jg3.a(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "MonthVisitations(month=" + this.a + ", value=" + this.b + ", busyLabelIndex=" + this.c + ")";
    }
}
