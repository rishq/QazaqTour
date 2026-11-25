package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b58 {
    public final a58 a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public b58(a58 a58Var, int i, int i2, int i3, int i4) {
        a58Var.getClass();
        this.a = a58Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b58)) {
            return false;
        }
        b58 b58Var = (b58) obj;
        return this.a == b58Var.a && this.b == b58Var.b && this.c == b58Var.c && this.d == b58Var.d && this.e == b58Var.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + d6e.a(this.d, d6e.a(this.c, d6e.a(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        String strA = jy20.a(this.b);
        StringBuilder sb = new StringBuilder("DailySummary(dayOfTheWeek=");
        sb.append(this.a);
        sb.append(", iconCode=");
        sb.append(strA);
        sb.append(", dayOffset=");
        h18.o(this.c, this.d, ", lowTemperature=", ", highTemperature=", sb);
        return d6e.q(sb, ")", this.e);
    }
}
