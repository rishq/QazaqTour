package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a67 implements i67 {
    public final uk7 a;
    public final vv b;

    public a67(uk7 uk7Var, vv vvVar) {
        vvVar.getClass();
        this.a = uk7Var;
        this.b = vvVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a67)) {
            return false;
        }
        a67 a67Var = (a67) obj;
        return this.a.equals(a67Var.a) && this.b == a67Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a.f.a) * 31);
    }

    public final String toString() {
        return "NoRouteChange(toastContent=" + this.a + ", advancedRoutingOption=" + this.b + ")";
    }
}
