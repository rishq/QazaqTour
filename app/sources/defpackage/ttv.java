package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ttv implements ky9 {
    public final int a;
    public final int b;

    public ttv(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // defpackage.ky9
    public final void a(qz9 qz9Var) {
        boolean z = qz9Var.d != -1;
        ps4 ps4Var = qz9Var.a;
        if (z) {
            qz9Var.d = -1;
            qz9Var.e = -1;
        }
        int iD = ixr.d(this.a, 0, ps4Var.j());
        int iD2 = ixr.d(this.b, 0, ps4Var.j());
        if (iD != iD2) {
            if (iD < iD2) {
                qz9Var.e(iD, iD2);
            } else {
                qz9Var.e(iD2, iD);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ttv)) {
            return false;
        }
        ttv ttvVar = (ttv) obj;
        return this.a == ttvVar.a && this.b == ttvVar.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetComposingRegionCommand(start=");
        sb.append(this.a);
        sb.append(", end=");
        return rr4.p(sb, this.b, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
