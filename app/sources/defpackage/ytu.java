package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ytu {
    public final float a;
    public final long b;
    public final u2d c;

    public ytu(float f, long j, u2d u2dVar) {
        this.a = f;
        this.b = j;
        this.c = u2dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ytu)) {
            return false;
        }
        ytu ytuVar = (ytu) obj;
        return Float.compare(this.a, ytuVar.a) == 0 && fo00.a(this.b, ytuVar.b) && Intrinsics.f(this.c, ytuVar.c);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.a) * 31;
        int i = fo00.c;
        return this.c.hashCode() + u.b(iHashCode, 31, this.b);
    }

    public final String toString() {
        return "Scale(scale=" + this.a + ", transformOrigin=" + ((Object) fo00.b(this.b)) + ", animationSpec=" + this.c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
