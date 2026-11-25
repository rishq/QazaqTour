package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class avm {
    public final qbv a;
    public final kd20 b;
    public final double c;
    public final double d;
    public final int e;

    public avm(qbv qbvVar, kd20 kd20Var, double d, double d2, int i) {
        this.a = qbvVar;
        this.b = kd20Var;
        this.c = d;
        this.d = d2;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof avm)) {
            return false;
        }
        avm avmVar = (avm) obj;
        return this.a.equals(avmVar.a) && this.b.equals(avmVar.b) && Double.compare(this.c, avmVar.c) == 0 && Double.compare(this.d, avmVar.d) == 0 && this.e == avmVar.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + jg3.a(this.d, jg3.a(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NearestPointQueryResult(segment=");
        sb.append(this.a);
        sb.append(", closestPoint=");
        sb.append(this.b);
        sb.append(", distance=");
        sb.append(this.c);
        jg3.o(sb, ", segmentPercentage=", this.d, ", segmentIndex=");
        return d6e.q(sb, ")", this.e);
    }
}
