package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class io20 extends pny {
    public final lo20 b;
    public final lng c;

    public io20(lo20 lo20Var, lng lngVar) {
        this.b = lo20Var;
        this.c = lngVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof io20)) {
            return false;
        }
        io20 io20Var = (io20) obj;
        return io20Var.b == this.b && io20Var.c == this.c;
    }

    public final lng g() {
        return this.c;
    }

    public final int hashCode() {
        return Objects.hash(this.b, this.c);
    }

    public final String toString() {
        return "ViewportStatus#Transition(transition=" + this.b + ", toState=" + this.c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
