package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k8h {
    public final sa8 a;
    public final ma8 b;
    public final la8 c;

    public k8h(sa8 sa8Var, ma8 ma8Var, la8 la8Var) {
        this.a = sa8Var;
        this.b = ma8Var;
        this.c = la8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k8h)) {
            return false;
        }
        k8h k8hVar = (k8h) obj;
        return this.a.equals(k8hVar.a) && this.b.equals(k8hVar.b) && this.c.equals(k8hVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "JoinModelTrailWithTrailArea(area=" + this.a + ", coordinates=" + this.b + ", address=" + this.c + ")";
    }
}
