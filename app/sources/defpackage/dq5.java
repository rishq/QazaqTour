package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dq5 {
    public final apy a;
    public final apy b;
    public final x8g c;

    public dq5(apy apyVar, apy apyVar2, x8g x8gVar) {
        this.a = apyVar;
        this.b = apyVar2;
        this.c = x8gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dq5)) {
            return false;
        }
        dq5 dq5Var = (dq5) obj;
        return this.a.equals(dq5Var.a) && this.b.equals(dq5Var.b) && this.c.equals(dq5Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + cy3.b(this.a.a.hashCode() * 31, 31, this.b.a);
    }

    public final String toString() {
        return "ConditionParameter(title=" + this.a + ", description=" + this.b + ", iconSource=" + this.c + ")";
    }
}
