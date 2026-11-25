package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ef20 {
    public List a;
    public int b;
    public double c;
    public List d;
    public int e;
    public hf20 f;
    public double g;
    public double h;
    public boolean i;
    public double j;
    public double k;

    public final boolean a() {
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ef20)) {
            return false;
        }
        ef20 ef20Var = (ef20) obj;
        return this.a.equals(ef20Var.a) && this.b == ef20Var.b && Double.compare(this.c, ef20Var.c) == 0 && this.d.equals(ef20Var.d) && this.e == ef20Var.e && this.f.equals(ef20Var.f) && Double.compare(this.g, ef20Var.g) == 0 && Double.compare(this.h, ef20Var.h) == 0 && this.i == ef20Var.i && Double.compare(this.j, ef20Var.j) == 0 && Double.compare(this.k, ef20Var.k) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.k) + jg3.a(this.j, jg3.b(jg3.a(this.h, jg3.a(this.g, (this.f.hashCode() + d6e.a(this.e, fbu.b(jg3.a(this.c, d6e.a(this.b, this.a.hashCode() * 31, 31), 31), 31, this.d), 31)) * 31, 31), 31), 31, this.i), 31);
    }

    public final String toString() {
        List list = this.a;
        int i = this.b;
        double d = this.c;
        List list2 = this.d;
        int i2 = this.e;
        hf20 hf20Var = this.f;
        double d2 = this.g;
        double d3 = this.h;
        boolean z = this.i;
        double d4 = this.j;
        double d5 = this.k;
        StringBuilder sb = new StringBuilder("VerifiedSessionState(vPts=");
        sb.append(list);
        sb.append(", numVPts=");
        sb.append(i);
        sb.append(", totalDistanceVPts=");
        sb.append(d);
        sb.append(", ptToPtDistances=");
        sb.append(list2);
        sb.append(", lastPointSegId=");
        sb.append(i2);
        sb.append(", lastPoint=");
        sb.append(hf20Var);
        jg3.o(sb, ", distanceVerified=", d2, ", distanceToVerify=");
        sb.append(d3);
        sb.append(", isVerified=");
        sb.append(z);
        jg3.o(sb, ", vCThresh=", d4, ", otCThresh=");
        return d6e.f(d5, ")", sb);
    }
}
