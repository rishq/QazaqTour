package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class v1x {
    public final int a;
    public final cpy b;
    public final int c;
    public final cpy d;
    public final int e;

    public v1x(int i, cpy cpyVar, int i2, cpy cpyVar2, int i3) {
        this.a = i;
        this.b = cpyVar;
        this.c = i2;
        this.d = cpyVar2;
        this.e = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v1x)) {
            return false;
        }
        v1x v1xVar = (v1x) obj;
        return this.a == v1xVar.a && this.b.equals(v1xVar.b) && this.c == v1xVar.c && this.d.equals(v1xVar.d) && this.e == v1xVar.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + rr4.b(this.d, d6e.a(this.c, rr4.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StampStats(distanceValue=");
        sb.append(this.a);
        sb.append(", distanceUnit=");
        sb.append(this.b);
        sb.append(", timeValue=");
        sb.append(this.c);
        sb.append(", timeUnit=");
        sb.append(this.d);
        sb.append(", activityCountValue=");
        return d6e.q(sb, ")", this.e);
    }
}
