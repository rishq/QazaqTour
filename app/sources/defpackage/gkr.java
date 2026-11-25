package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gkr {
    public final String a;
    public final boolean b;
    public final e6x c;

    public gkr(String str, boolean z, e6x e6xVar) {
        str.getClass();
        this.a = str;
        this.b = z;
        this.c = e6xVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof gkr) {
            gkr gkrVar = (gkr) obj;
            return Intrinsics.f(this.a, gkrVar.a) && this.b == gkrVar.b && this.c == gkrVar.c;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        boolean z = this.b;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return this.c.hashCode() + ((iHashCode + r1) * 31);
    }

    public final String toString() {
        return "PropertyDetails(name=" + this.a + ", isBuilderProperty=" + this.b + ", valueFlow=" + this.c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
