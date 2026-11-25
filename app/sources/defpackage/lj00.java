package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lj00 {
    public final apy a;
    public final int b;
    public final int c;

    public lj00(apy apyVar, int i, int i2) {
        this.a = apyVar;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lj00)) {
            return false;
        }
        lj00 lj00Var = (lj00) obj;
        return this.a.equals(lj00Var.a) && this.b == lj00Var.b && this.c == lj00Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + d6e.a(this.b, this.a.a.hashCode() * 31, 31);
    }

    public final String toString() {
        String strB = l60.b(this.b);
        String strB2 = l60.b(this.c);
        StringBuilder sb = new StringBuilder("TrailReviewsHeaderViewState(averageRating=");
        sb.append(this.a);
        sb.append(", reviewsCount=");
        sb.append(strB);
        sb.append(", activitiesCount=");
        return u.p(sb, strB2, ")");
    }
}
