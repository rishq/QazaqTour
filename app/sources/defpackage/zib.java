package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zib implements bjb {
    public final ao0 a;
    public final wn0 b;

    public zib(ao0 ao0Var, wn0 wn0Var) {
        this.a = ao0Var;
        this.b = wn0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zib)) {
            return false;
        }
        zib zibVar = (zib) obj;
        return this.a == zibVar.a && this.b == zibVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CtaClicked(nullState=" + this.a + ", action=" + this.b + ")";
    }
}
