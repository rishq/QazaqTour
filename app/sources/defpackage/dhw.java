package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dhw {
    public static final dhw c;
    public final ut3 a;
    public final ut3 b;

    static {
        dg9 dg9Var = dg9.c;
        c = new dhw(dg9Var, dg9Var);
    }

    public dhw(ut3 ut3Var, ut3 ut3Var2) {
        this.a = ut3Var;
        this.b = ut3Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dhw)) {
            return false;
        }
        dhw dhwVar = (dhw) obj;
        return this.a.equals(dhwVar.a) && this.b.equals(dhwVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Size(width=" + this.a + ", height=" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
