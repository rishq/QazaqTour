package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ab30 {
    public final bb30 a;
    public final d33 b;

    public ab30(bb30 bb30Var, d33 d33Var) {
        bb30Var.getClass();
        this.a = bb30Var;
        this.b = d33Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ab30)) {
            return false;
        }
        ab30 ab30Var = (ab30) obj;
        return this.a == ab30Var.a && Intrinsics.f(this.b, ab30Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        d33 d33Var = this.b;
        return iHashCode + (d33Var == null ? 0 : d33Var.hashCode());
    }

    public final String toString() {
        return "WriteQueueMessage(type=" + this.a + ", event=" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
