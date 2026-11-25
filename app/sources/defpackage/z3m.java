package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class z3m implements h4m {
    public final cn0 b;
    public final Long c;
    public final cm0 d;

    public z3m(cn0 cn0Var, Long l) {
        cm0 cm0Var = cm0.NavigatorScreen;
        cn0Var.getClass();
        cm0Var.getClass();
        this.b = cn0Var;
        this.c = l;
        this.d = cm0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z3m)) {
            return false;
        }
        z3m z3mVar = (z3m) obj;
        return this.b == z3mVar.b && this.c.equals(z3mVar.c) && this.d == z3mVar.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + coi.e(this.c, this.b.hashCode() * 31, 31);
    }

    public final String toString() {
        return "NavigatorRouteChanged(selectionType=" + this.b + ", mapId=" + this.c + ", controlsLocation=" + this.d + ")";
    }
}
