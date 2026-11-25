package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kfr {
    public final h13 a;
    public final e13 b;

    public kfr(h13 h13Var, e13 e13Var) {
        this.a = h13Var;
        this.b = e13Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kfr)) {
            return false;
        }
        kfr kfrVar = (kfr) obj;
        return this.a.equals(kfrVar.a) && this.b.equals(kfrVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Bar(value=" + this.a + ", date=" + this.b + ")";
    }
}
