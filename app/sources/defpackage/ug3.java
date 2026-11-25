package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ug3 {
    public final float a;
    public final wrw b;

    public ug3(float f, wrw wrwVar) {
        this.a = f;
        this.b = wrwVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ug3)) {
            return false;
        }
        ug3 ug3Var = (ug3) obj;
        return fp9.b(this.a, ug3Var.a) && this.b.equals(ug3Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "BorderStroke(width=" + ((Object) fp9.c(this.a)) + ", brush=" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
