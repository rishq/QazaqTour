package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b410 {
    public final t310 a;
    public final z6h b;

    public b410(t310 t310Var, z6h z6hVar) {
        t310Var.getClass();
        z6hVar.getClass();
        this.a = t310Var;
        this.b = z6hVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b410)) {
            return false;
        }
        b410 b410Var = (b410) obj;
        return Intrinsics.f(b410Var.a, this.a) && Intrinsics.f(b410Var.b, this.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        return this.b.hashCode() + (iHashCode * 31) + iHashCode;
    }

    public final String toString() {
        return "DataToEraseUpperBound(typeParameter=" + this.a + ", typeAttr=" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
