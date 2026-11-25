package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ci7 implements di7 {
    public final jt7 a;
    public final q57 b;
    public final v57 c;

    public ci7(jt7 jt7Var, q57 q57Var, v57 v57Var) {
        jt7Var.getClass();
        this.a = jt7Var;
        this.b = q57Var;
        this.c = v57Var;
    }

    @Override // defpackage.di7
    public final jt7 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ci7)) {
            return false;
        }
        ci7 ci7Var = (ci7) obj;
        return this.a == ci7Var.a && this.b.equals(ci7Var.b) && this.c.equals(ci7Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "RouteCardUnavailable(staticImageType=" + this.a + ", unavailableData=" + this.b + ", unavailableType=" + this.c + ")";
    }
}
