package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qn1 {
    public final il6 a;
    public final gl6 b;

    public qn1(il6 il6Var, gl6 gl6Var) {
        gl6Var.getClass();
        this.a = il6Var;
        this.b = gl6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qn1)) {
            return false;
        }
        qn1 qn1Var = (qn1) obj;
        return this.a == qn1Var.a && this.b == qn1Var.b;
    }

    public final int hashCode() {
        il6 il6Var = this.a;
        return this.b.hashCode() + ((il6Var == null ? 0 : il6Var.hashCode()) * 31);
    }

    public final String toString() {
        return "SectionCustomEventFieldMapping(section=" + this.a + ", field=" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
