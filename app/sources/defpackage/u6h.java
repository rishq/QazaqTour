package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class u6h {
    public final jn4 a;
    public final jn4 b;
    public final jn4 c;

    public u6h(jn4 jn4Var, jn4 jn4Var2, jn4 jn4Var3) {
        this.a = jn4Var;
        this.b = jn4Var2;
        this.c = jn4Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u6h)) {
            return false;
        }
        u6h u6hVar = (u6h) obj;
        return this.a.equals(u6hVar.a) && this.b.equals(u6hVar.b) && this.c.equals(u6hVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PlatformMutabilityMapping(javaClass=" + this.a + ", kotlinReadOnly=" + this.b + ", kotlinMutable=" + this.c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
