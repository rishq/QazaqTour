package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sqo {
    public final long a;
    public final cso b;

    public sqo() {
        long jC = uq50.c(4284900966L);
        cso csoVarM = ut3.M(3, 0.0f, 0.0f);
        this.a = jC;
        this.b = csoVarM;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!sqo.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        sqo sqoVar = (sqo) obj;
        long j = sqoVar.a;
        int i = vz4.k;
        return l610.a(this.a, j) && this.b.equals(sqoVar.b);
    }

    public final int hashCode() {
        int i = vz4.k;
        k610 k610Var = l610.c;
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverscrollConfiguration(glowColor=");
        coi.u(sb, ", drawPadding=", this.a);
        sb.append(this.b);
        sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
        return sb.toString();
    }
}
