package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i70 {
    public final h70 a;
    public final vie b;

    public i70(h70 h70Var, vie vieVar) {
        this.a = h70Var;
        this.b = vieVar;
    }

    public final h70 a() {
        return this.a;
    }

    public final vie b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i70)) {
            return false;
        }
        i70 i70Var = (i70) obj;
        return this.a.equals(i70Var.a) && this.b.equals(i70Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Location(address=" + this.a + ", coordinates=" + this.b + ")";
    }
}
