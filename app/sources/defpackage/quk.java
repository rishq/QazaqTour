package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class quk {
    public final double a;
    public final String b;
    public final String c;

    public quk(String str, double d, String str2) {
        this.a = d;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof quk)) {
            return false;
        }
        quk qukVar = (quk) obj;
        return Double.compare(this.a, qukVar.a) == 0 && this.b.equals(qukVar.b) && this.c.equals(qukVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(Double.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JustificationReason(score=");
        sb.append(this.a);
        sb.append(", type=");
        sb.append(this.b);
        return u.q(sb, ", label=", this.c, ")");
    }
}
