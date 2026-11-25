package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rl00 {
    public final int a;
    public final double b;
    public final int c;

    public rl00(double d, int i, int i2) {
        this.a = i;
        this.b = d;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rl00)) {
            return false;
        }
        rl00 rl00Var = (rl00) obj;
        return this.a == rl00Var.a && Double.compare(this.b, rl00Var.b) == 0 && this.c == rl00Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + jg3.a(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "HourVisitations(hour=" + this.a + ", value=" + this.b + ", busyLabelIndex=" + this.c + ")";
    }
}
