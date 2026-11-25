package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p43 {
    public final y50 a;
    public final i1r b;

    public p43(y50 y50Var, i1r i1rVar) {
        this.a = y50Var;
        this.b = i1rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p43)) {
            return false;
        }
        p43 p43Var = (p43) obj;
        return this.a == p43Var.a && this.b == p43Var.b;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        i1r i1rVar = this.b;
        return iHashCode + (i1rVar == null ? 0 : i1rVar.hashCode());
    }

    public final String toString() {
        return "BaseMapMenuOption(layer=" + this.a + ", premiumBadge=" + this.b + ")";
    }
}
