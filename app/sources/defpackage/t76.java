package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t76 {
    public final Object a;
    public final boolean b;
    public final g76 c;

    /* JADX WARN: Multi-variable type inference failed */
    public t76(Object obj, int i, g76 g76Var) {
        this.a = obj;
        this.b = i;
        this.c = g76Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t76)) {
            return false;
        }
        t76 t76Var = (t76) obj;
        return this.a.equals(t76Var.a) && this.b == t76Var.b && this.c.equals(t76Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + d6e.a(this.b ? 1 : 0, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "HorizontalAnchor(id=" + this.a + ", index=" + (this.b ? 1 : 0) + ", reference=" + this.c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
