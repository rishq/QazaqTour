package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gp5 implements x3f, f3l {
    public final double a;
    public final float b;
    public final long c;
    public final int d;
    public final lcw e;
    public final float f;
    public final float g;

    public gp5(double d, float f, long j, int i, lcw lcwVar) {
        this.a = d;
        this.b = f;
        this.c = j;
        this.d = i;
        this.e = lcwVar;
        this.f = (float) d;
        this.g = f;
    }

    @Override // defpackage.f3l
    public final double a() {
        return this.a;
    }

    @Override // defpackage.x3f
    public final float b() {
        return this.f;
    }

    @Override // defpackage.x3f
    public final float c() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gp5)) {
            return false;
        }
        gp5 gp5Var = (gp5) obj;
        if (!n3l.g(this.a, gp5Var.a) || Float.compare(this.b, gp5Var.b) != 0) {
            return false;
        }
        long j = gp5Var.c;
        int i = vz4.k;
        return l610.a(this.c, j) && this.d == gp5Var.d && this.e.equals(gp5Var.e);
    }

    public final int hashCode() {
        int iB = h18.b(Double.hashCode(this.a) * 31, this.b, 31);
        int i = vz4.k;
        k610 k610Var = l610.c;
        return this.e.hashCode() + d6e.a(this.d, u.b(iB, 31, this.c), 31);
    }

    public final String toString() {
        String strK = n3l.k(this.a);
        String strI = vz4.i(this.c);
        StringBuilder sb = new StringBuilder("ConditionPoint(distance=");
        sb.append(strK);
        sb.append(", value=");
        sb.append(this.b);
        sb.append(", color=");
        fbu.s(this.d, strI, ", pointIndex=", ", location=", sb);
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }
}
