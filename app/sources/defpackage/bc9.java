package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bc9 extends cc9 {
    public final Boolean a;
    public final Double b;

    public bc9(Boolean bool, Double d) {
        this.a = bool;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bc9)) {
            return false;
        }
        bc9 bc9Var = (bc9) obj;
        return Intrinsics.f(this.a, bc9Var.a) && Intrinsics.f(this.b, bc9Var.b);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Double d = this.b;
        return iHashCode + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        return "UpdateConfig(enabled=" + this.a + ", sampleRate=" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
