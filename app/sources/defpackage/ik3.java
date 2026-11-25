package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ik3 implements ek3 {
    public final j39 a;
    public final long b;

    public ik3(fhx fhxVar, long j) {
        this.a = fhxVar;
        this.b = j;
    }

    @Override // defpackage.ek3
    public final o7l a(o7l o7lVar, zy zyVar) {
        return o7lVar.d(new nj3(zyVar, false));
    }

    public final float b() {
        long j = this.b;
        if (!b96.c(j)) {
            return Float.POSITIVE_INFINITY;
        }
        return this.a.p0(b96.g(j));
    }

    public final float c() {
        long j = this.b;
        if (!b96.d(j)) {
            return Float.POSITIVE_INFINITY;
        }
        return this.a.p0(b96.h(j));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ik3)) {
            return false;
        }
        ik3 ik3Var = (ik3) obj;
        return Intrinsics.f(this.a, ik3Var.a) && b96.b(this.b, ik3Var.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.a + ", constraints=" + ((Object) b96.k(this.b)) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
