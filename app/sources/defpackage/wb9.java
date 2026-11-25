package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wb9 extends cc9 {
    public final hc9 a;

    public wb9(hc9 hc9Var) {
        this.a = hc9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wb9) && this.a.equals(((wb9) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "AppendEvent(event=" + this.a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
