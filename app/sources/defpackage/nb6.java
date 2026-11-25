package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nb6 {
    public final nl3 a;
    public final d74 b;

    public nb6(nl3 nl3Var, d74 d74Var) {
        this.a = nl3Var;
        this.b = d74Var;
    }

    public final String toString() {
        d74 d74Var = this.b;
        oo6 oo6Var = (oo6) d74Var.f.get(oo6.c);
        String str = oo6Var != null ? oo6Var.b : null;
        StringBuilder sb = new StringBuilder("Request@");
        String string = Integer.toString(hashCode(), CharsKt.checkRadix(16));
        string.getClass();
        sb.append(string);
        sb.append(str != null ? d6e.B("[", str, "](") : "(");
        sb.append("currentBounds()=");
        sb.append(this.a.invoke());
        sb.append(", continuation=");
        sb.append(d74Var);
        sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
        return sb.toString();
    }
}
