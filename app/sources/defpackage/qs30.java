package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qs30 {
    public final ss30 a;
    public final ss30 b;

    public qs30(ss30 ss30Var, ss30 ss30Var2) {
        this.a = ss30Var;
        this.b = ss30Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qs30.class != obj.getClass()) {
            return false;
        }
        qs30 qs30Var = (qs30) obj;
        return this.a.equals(qs30Var.a) && this.b.equals(qs30Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        ss30 ss30Var = this.a;
        String string = ss30Var.toString();
        ss30 ss30Var2 = this.b;
        return u.j("[", string, ss30Var.equals(ss30Var2) ? "" : ", ".concat(ss30Var2.toString()), "]");
    }
}
