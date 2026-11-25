package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mc9 extends nc9 {
    public final jc9 a;

    public mc9(jc9 jc9Var) {
        this.a = jc9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mc9) && this.a.equals(((mc9) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SaveSnapshot(snapshot=" + this.a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
