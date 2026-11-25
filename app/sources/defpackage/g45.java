package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class g45 implements ky9 {
    public final vf1 a;
    public final int b;

    public g45(String str, int i) {
        this(new vf1(str), i);
    }

    @Override // defpackage.ky9
    public final void a(qz9 qz9Var) {
        int i = qz9Var.d;
        vf1 vf1Var = this.a;
        if (i != -1) {
            qz9Var.d(i, qz9Var.e, vf1Var.c);
        } else {
            qz9Var.d(qz9Var.b, qz9Var.c, vf1Var.c);
        }
        int i2 = qz9Var.b;
        int i3 = qz9Var.c;
        int i4 = i2 == i3 ? i3 : -1;
        int i5 = this.b;
        int iD = ixr.d(i5 > 0 ? (i4 + i5) - 1 : (i4 + i5) - vf1Var.c.length(), 0, qz9Var.a.j());
        qz9Var.f(iD, iD);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g45)) {
            return false;
        }
        g45 g45Var = (g45) obj;
        return Intrinsics.f(this.a.c, g45Var.a.c) && this.b == g45Var.b;
    }

    public final int hashCode() {
        return (this.a.c.hashCode() * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommitTextCommand(text='");
        sb.append(this.a.c);
        sb.append("', newCursorPosition=");
        return rr4.p(sb, this.b, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public g45(vf1 vf1Var, int i) {
        this.a = vf1Var;
        this.b = i;
    }
}
