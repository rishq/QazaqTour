package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rn1 {
    public final il6 a;
    public final jl6 b;

    public rn1(il6 il6Var, jl6 jl6Var) {
        il6Var.getClass();
        this.a = il6Var;
        this.b = jl6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rn1)) {
            return false;
        }
        rn1 rn1Var = (rn1) obj;
        return this.a == rn1Var.a && this.b == rn1Var.b;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        jl6 jl6Var = this.b;
        return iHashCode + (jl6Var == null ? 0 : jl6Var.hashCode());
    }

    public final String toString() {
        return "SectionFieldMapping(section=" + this.a + ", field=" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
