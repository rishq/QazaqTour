package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ggt implements p73 {
    public static final ggt c = new ggt(new nyi());
    public final qyi b;

    public ggt(qyi qyiVar) {
        this.b = qyiVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ggt) && this.b.equals(((ggt) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "ReviewBreakdownViewState(ratingsBreakdownLoad=" + this.b + ")";
    }
}
