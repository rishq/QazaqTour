package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class uc20 {
    public final tc20 a;
    public final bd20 b;
    public final boolean c;

    public uc20(tc20 tc20Var, bd20 bd20Var, boolean z) {
        tc20Var.getClass();
        bd20Var.getClass();
        this.a = tc20Var;
        this.b = bd20Var;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uc20)) {
            return false;
        }
        uc20 uc20Var = (uc20) obj;
        return Intrinsics.f(this.a, uc20Var.a) && this.b == uc20Var.b && this.c == uc20Var.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        boolean z = this.c;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return iHashCode + r2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VariantAndSource(variant=");
        sb.append(this.a);
        sb.append(", source=");
        sb.append(this.b);
        sb.append(", hasDefaultVariant=");
        return fbu.n(sb, this.c, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public /* synthetic */ uc20() {
        this(new tc20(), bd20.FALLBACK_CONFIG, false);
    }
}
