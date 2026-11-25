package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class ln00 {
    public static final jn00 Companion = new jn00();
    public static final xvh[] e = {myh.a(f2i.PUBLICATION, new wi00(8)), null, null, null};
    public final kn00 a;
    public final int b;
    public final int c;
    public final int d;

    public /* synthetic */ ln00(int i, kn00 kn00Var, int i2, int i3, int i4) {
        if (15 != (i & 15)) {
            waj.j0(i, 15, in00.a.getDescriptor());
            throw null;
        }
        this.a = kn00Var;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ln00)) {
            return false;
        }
        ln00 ln00Var = (ln00) obj;
        return this.a == ln00Var.a && this.b == ln00Var.b && this.c == ln00Var.c && this.d == ln00Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + d6e.a(this.c, d6e.a(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DailySummary(dayOfTheWeek=");
        sb.append(this.a);
        sb.append(", iconCode=");
        sb.append(this.b);
        sb.append(", lowTemperature=");
        return rr4.g(this.c, this.d, ", highTemperature=", ")", sb);
    }
}
