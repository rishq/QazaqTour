package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fc20 implements g430 {
    public final String a;
    public final uhl b;

    public fc20(hog hogVar, String str) {
        this.a = str;
        this.b = b.d(hogVar, vlf.t);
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

    public final hog e() {
        return (hog) ((nqw) this.b).getValue();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof fc20) {
            return Intrinsics.f(e(), ((fc20) obj).e());
        }
        return false;
    }

    public final void f(hog hogVar) {
        ((nqw) this.b).setValue(hogVar);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(this.a);
        sb.append("(left=");
        sb.append(e().a);
        sb.append(", top=");
        sb.append(e().b);
        sb.append(", right=");
        sb.append(e().c);
        sb.append(", bottom=");
        return rr4.p(sb, e().d, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
