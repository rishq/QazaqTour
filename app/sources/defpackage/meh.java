package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class meh extends neh {
    public final mn4 a;

    public meh(mn4 mn4Var) {
        this.a = mn4Var;
    }

    public final int a() {
        return this.a.b;
    }

    public final jn4 b() {
        return this.a.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof meh) && this.a.equals(((meh) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "NormalClass(value=" + this.a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
