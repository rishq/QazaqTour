package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qlz {
    public final d000 a;
    public final e000 b;
    public final f000 c;

    public qlz(d000 d000Var, e000 e000Var, f000 f000Var) {
        this.a = d000Var;
        this.b = e000Var;
        this.c = f000Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qlz)) {
            return false;
        }
        qlz qlzVar = (qlz) obj;
        return this.a == qlzVar.a && this.b == qlzVar.b && this.c == qlzVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TrailDetailsActionHandler(trailDetailsPageActionHandler=" + this.a + ", trailReviewsListActionHandler=" + this.b + ", recentReviewsActionHandler=" + this.c + ")";
    }
}
