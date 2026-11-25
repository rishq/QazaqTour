package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class p4d {
    public final oil a;
    public up6 b = null;

    public p4d(oil oilVar) {
        this.a = oilVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p4d) {
            p4d p4dVar = (p4d) obj;
            if (this.a == p4dVar.a && Intrinsics.f(this.b, p4dVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        up6 up6Var = this.b;
        return iHashCode + (up6Var == null ? 0 : up6Var.hashCode());
    }

    public final String toString() {
        return "Dependency(mutex=" + this.a + ", subscriber=" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
