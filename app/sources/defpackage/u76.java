package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u76 {
    public final Object a;
    public final byte b;
    public final g76 c;

    /* JADX WARN: Multi-variable type inference failed */
    public u76(Object obj, int i, g76 g76Var) {
        this.a = obj;
        this.b = i;
        this.c = g76Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u76)) {
            return false;
        }
        u76 u76Var = (u76) obj;
        return this.a.equals(u76Var.a) && this.b == u76Var.b && this.c.equals(u76Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + d6e.a(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "VerticalAnchor(id=" + this.a + ", index=" + ((int) this.b) + ", reference=" + this.c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
