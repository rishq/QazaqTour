package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class duv implements ky9 {
    public final int a;
    public final int b;

    public duv(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // defpackage.ky9
    public final void a(qz9 qz9Var) {
        int iD = ixr.d(this.a, 0, qz9Var.a.j());
        int iD2 = ixr.d(this.b, 0, qz9Var.a.j());
        if (iD < iD2) {
            qz9Var.f(iD, iD2);
        } else {
            qz9Var.f(iD2, iD);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof duv)) {
            return false;
        }
        duv duvVar = (duv) obj;
        return this.a == duvVar.a && this.b == duvVar.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetSelectionCommand(start=");
        sb.append(this.a);
        sb.append(", end=");
        return rr4.p(sb, this.b, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
