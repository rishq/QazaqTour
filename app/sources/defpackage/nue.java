package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nue implements oue {
    public final ir7 b;

    public nue(ir7 ir7Var) {
        ir7Var.getClass();
        this.b = ir7Var;
    }

    @Override // defpackage.oue
    public final ir7 a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nue) && this.b == ((nue) obj).b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "TooFarFromHandleError(errorType=" + this.b + ")";
    }
}
