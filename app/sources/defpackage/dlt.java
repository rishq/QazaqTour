package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dlt implements elt {
    public final long a;
    public final long b;
    public final cr0 c;

    public dlt(long j, long j2, cr0 cr0Var) {
        cr0Var.getClass();
        this.a = j;
        this.b = j2;
        this.c = cr0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dlt)) {
            return false;
        }
        dlt dltVar = (dlt) obj;
        return this.a == dltVar.a && this.b == dltVar.b && this.c == dltVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + u.b(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "ReportAndBlock(reviewRemoteId=", ", userRemoteId=");
        sbP.append(this.b);
        sbP.append(", reportLocation=");
        sbP.append(this.c);
        sbP.append(")");
        return sbP.toString();
    }
}
