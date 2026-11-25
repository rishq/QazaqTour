package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ez20 {
    public final apy a;
    public final uoy b;

    public ez20(apy apyVar, uoy uoyVar) {
        this.a = apyVar;
        this.b = uoyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ez20)) {
            return false;
        }
        ez20 ez20Var = (ez20) obj;
        return this.a.equals(ez20Var.a) && this.b.equals(ez20Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.a.hashCode() * 31);
    }

    public final String toString() {
        return "SourceAndTimeStamp(source=" + this.a + ", timeStamp=" + this.b + ")";
    }
}
