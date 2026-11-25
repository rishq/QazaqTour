package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class oc8 implements uc8 {
    public final String a;
    public final long b;

    public oc8(String str, long j) {
        this.a = str;
        this.b = j;
    }

    @Override // defpackage.uc8
    public final void a(ed8 ed8Var) {
        xd xdVar = (xd) ed8Var.m.remove(this.a);
        if (xdVar == null) {
            return;
        }
        ed8Var.q(xdVar, ed8Var.g(this.b).a, this.b, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oc8)) {
            return false;
        }
        oc8 oc8Var = (oc8) obj;
        return this.a.equals(oc8Var.a) && this.b == oc8Var.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbT = u.t(this.b, "MarkSpanEnd(key=", this.a, ", timestamp=");
        sbT.append(")");
        return sbT.toString();
    }
}
