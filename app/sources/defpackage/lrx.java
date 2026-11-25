package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lrx implements mrx {
    public final kc30 a;

    public lrx(kc30 kc30Var) {
        this.a = kc30Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lrx) && this.a.equals(((lrx) obj).a);
    }

    @Override // defpackage.mrx
    public final String getKey() {
        return "year_in_review";
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "YearInReview(viewState=" + this.a + ")";
    }
}
