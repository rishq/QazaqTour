package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mjl implements ojl {
    public final ajl a;
    public final boolean b;

    public mjl(ajl ajlVar, boolean z) {
        ajlVar.getClass();
        this.a = ajlVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mjl)) {
            return false;
        }
        mjl mjlVar = (mjl) obj;
        return Intrinsics.f(this.a, mjlVar.a) && this.b == mjlVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "RequestingPermissions(permission=" + this.a + ", isRequestDialogShowing=" + this.b + ")";
    }
}
