package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d4o extends dvl {
    public final c4o a;
    public final l8i b;

    public d4o(l8i l8iVar, c4o c4oVar) {
        c4oVar.getClass();
        this.a = c4oVar;
        this.b = l8iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d4o)) {
            return false;
        }
        d4o d4oVar = (d4o) obj;
        return Intrinsics.f(this.a, d4oVar.a) && Intrinsics.f(this.b, d4oVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        l8i l8iVar = this.b;
        return iHashCode + (l8iVar == null ? 0 : l8iVar.hashCode());
    }

    public final String toString() {
        return "OnBackPressedCallbackInfo(callback=" + this.a + ", owner=" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public /* synthetic */ d4o(c4o c4oVar) {
        this(null, c4oVar);
    }
}
