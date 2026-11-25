package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qfz {
    public final apy a;
    public final cpy b;
    public final tfg c;

    public qfz(apy apyVar, cpy cpyVar, tfg tfgVar) {
        this.a = apyVar;
        this.b = cpyVar;
        this.c = tfgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qfz)) {
            return false;
        }
        qfz qfzVar = (qfz) obj;
        return this.a.equals(qfzVar.a) && this.b.equals(qfzVar.b) && this.c.equals(qfzVar.c);
    }

    public final int hashCode() {
        return this.c.b.hashCode() + rr4.b(this.b, this.a.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "TrailActivityCardViewState(title=" + this.a + ", subtitle=" + this.b + ", stats=" + this.c + ")";
    }
}
