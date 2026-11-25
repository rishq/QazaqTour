package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class utv implements ky9 {
    public final vf1 a;
    public final int b;

    public utv(String str, int i) {
        this.a = new vf1(str);
        this.b = i;
    }

    @Override // defpackage.ky9
    public final void a(qz9 qz9Var) {
        String str = this.a.c;
        int i = qz9Var.d;
        if (i != -1) {
            qz9Var.d(i, qz9Var.e, str);
            if (str.length() > 0) {
                qz9Var.e(i, str.length() + i);
            }
        } else {
            int i2 = qz9Var.b;
            qz9Var.d(i2, qz9Var.c, str);
            if (str.length() > 0) {
                qz9Var.e(i2, str.length() + i2);
            }
        }
        int i3 = qz9Var.b;
        int i4 = qz9Var.c;
        int i5 = i3 == i4 ? i4 : -1;
        int i6 = this.b;
        int iD = ixr.d(i6 > 0 ? (i5 + i6) - 1 : (i5 + i6) - str.length(), 0, qz9Var.a.j());
        qz9Var.f(iD, iD);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof utv)) {
            return false;
        }
        utv utvVar = (utv) obj;
        return Intrinsics.f(this.a.c, utvVar.a.c) && this.b == utvVar.b;
    }

    public final int hashCode() {
        return (this.a.c.hashCode() * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetComposingTextCommand(text='");
        sb.append(this.a.c);
        sb.append("', newCursorPosition=");
        return rr4.p(sb, this.b, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
