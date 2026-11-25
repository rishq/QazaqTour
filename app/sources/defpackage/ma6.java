package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ma6 {
    public final int a;
    public final long b;
    public final na6 c;
    public final fe20 d;

    public ma6(int i, long j, na6 na6Var, fe20 fe20Var) {
        this.a = i;
        this.b = j;
        this.c = na6Var;
        this.d = fe20Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ma6)) {
            return false;
        }
        ma6 ma6Var = (ma6) obj;
        return this.a == ma6Var.a && this.b == ma6Var.b && this.c == ma6Var.c && Intrinsics.f(this.d, ma6Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + u.b(Integer.hashCode(this.a) * 31, 31, this.b)) * 31;
        fe20 fe20Var = this.d;
        return iHashCode + (fe20Var == null ? 0 : fe20Var.hashCode());
    }

    public final String toString() {
        return "ContentCaptureEvent(id=" + this.a + ", timestamp=" + this.b + ", type=" + this.c + ", structureCompat=" + this.d + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
