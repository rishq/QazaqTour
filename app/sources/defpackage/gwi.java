package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gwi implements v13, fc0 {
    public final int b;
    public final int c;
    public final int d;

    public gwi(int i, int i2, int i3) {
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gwi)) {
            return false;
        }
        gwi gwiVar = (gwi) obj;
        return this.b == gwiVar.b && this.c == gwiVar.c && this.d == gwiVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + d6e.a(this.c, Integer.hashCode(this.b) * 31, 31);
    }

    public final String toString() {
        return d6e.q(d6e.s(this.b, this.c, "UserUpdatedEndDate(newDayOfMonth=", ", newMonthOfYear=", ", newYear="), ")", this.d);
    }
}
