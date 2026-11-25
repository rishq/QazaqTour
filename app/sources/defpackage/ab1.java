package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ab1 implements g430 {
    public final short a;
    public final String b;
    public final uhl c;
    public final uhl d;

    /* JADX WARN: Multi-variable type inference failed */
    public ab1(int i, String str) {
        this.a = i;
        this.b = str;
        vlf vlfVar = vlf.t;
        this.c = b.d(zng.e, vlfVar);
        this.d = b.d(Boolean.TRUE, vlfVar);
    }

    @Override // defpackage.g430
    public final int a(j39 j39Var) {
        return e().b;
    }

    @Override // defpackage.g430
    public final int b(j39 j39Var, huh huhVar) {
        return e().c;
    }

    @Override // defpackage.g430
    public final int c(j39 j39Var) {
        return e().d;
    }

    @Override // defpackage.g430
    public final int d(j39 j39Var, huh huhVar) {
        return e().a;
    }

    public final zng e() {
        return (zng) ((nqw) this.c).getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ab1) {
            return this.a == ((ab1) obj).a;
        }
        return false;
    }

    public final void f(boolean z) {
        ((nqw) this.d).setValue(Boolean.valueOf(z));
    }

    public final void g(i530 i530Var, int i) {
        short s = this.a;
        if (i == 0 || (i & s) != 0) {
            ((nqw) this.c).setValue(i530Var.a.i(s));
            f(i530Var.a.u(s));
        }
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(this.b);
        sb.append(CoreConstants.LEFT_PARENTHESIS_CHAR);
        sb.append(e().a);
        sb.append(", ");
        sb.append(e().b);
        sb.append(", ");
        sb.append(e().c);
        sb.append(", ");
        return rr4.p(sb, e().d, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
