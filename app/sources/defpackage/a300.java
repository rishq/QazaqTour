package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a300 implements b300 {
    public final lj00 a;
    public final boolean b;
    public final long c;
    public final utt d = utt.Reviews;

    public a300(lj00 lj00Var, boolean z, long j) {
        this.a = lj00Var;
        this.b = z;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a300)) {
            return false;
        }
        a300 a300Var = (a300) obj;
        return this.a.equals(a300Var.a) && this.b == a300Var.b && v30.b(this.c, a300Var.c);
    }

    @Override // defpackage.b300
    public final utt getTitle() {
        return this.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + jg3.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        String strN = rr4.n("HideSummary(shouldHideSummary=", ")", this.b);
        String strD = v30.d(this.c);
        StringBuilder sb = new StringBuilder("Reviews(header=");
        sb.append(this.a);
        sb.append(", hideReviewSummary=");
        sb.append(strN);
        sb.append(", trailRemoteId=");
        return u.p(sb, strD, ")");
    }
}
