package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ho20 extends pny {
    public final lng b;

    public ho20(lng lngVar) {
        this.b = lngVar;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ho20) && ((ho20) obj).b == this.b;
    }

    public final lng g() {
        return this.b;
    }

    public final int hashCode() {
        return Objects.hash(this.b);
    }

    public final String toString() {
        return "ViewportStatus#State(state=" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
