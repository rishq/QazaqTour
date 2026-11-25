package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class p6h {
    public static final p6h d = new p6h(z5t.STRICT, 6);
    public final z5t a;
    public final dnh b;
    public final z5t c;

    public p6h(z5t z5tVar, int i) {
        this(z5tVar, (i & 2) != 0 ? new dnh(1, 0, 0) : null, z5tVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p6h)) {
            return false;
        }
        p6h p6hVar = (p6h) obj;
        return this.a == p6hVar.a && Intrinsics.f(this.b, p6hVar.b) && this.c == p6hVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        dnh dnhVar = this.b;
        return this.c.hashCode() + ((iHashCode + (dnhVar == null ? 0 : dnhVar.e)) * 31);
    }

    public final String toString() {
        return "JavaNullabilityAnnotationsStatus(reportLevelBefore=" + this.a + ", sinceVersion=" + this.b + ", reportLevelAfter=" + this.c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public p6h(z5t z5tVar, dnh dnhVar, z5t z5tVar2) {
        z5tVar.getClass();
        z5tVar2.getClass();
        this.a = z5tVar;
        this.b = dnhVar;
        this.c = z5tVar2;
    }
}
