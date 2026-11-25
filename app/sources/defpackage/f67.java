package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f67 implements i67 {
    public final tyt a;
    public final tfg b;
    public final t1u c;
    public final List d;
    public final vv e;

    public f67(tyt tytVar, tfg tfgVar, t1u t1uVar, vei veiVar, vv vvVar) {
        t1uVar.getClass();
        veiVar.getClass();
        this.a = tytVar;
        this.b = tfgVar;
        this.c = t1uVar;
        this.d = veiVar;
        this.e = vvVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f67)) {
            return false;
        }
        f67 f67Var = (f67) obj;
        return this.a.equals(f67Var.a) && this.b.equals(f67Var.b) && Intrinsics.f(this.c, f67Var.c) && Intrinsics.f(this.d, f67Var.d) && this.e == f67Var.e;
    }

    public final int hashCode() {
        return this.e.hashCode() + fbu.b((this.c.hashCode() + fbu.b(this.a.hashCode() * 31, 31, this.b.b)) * 31, 31, this.d);
    }

    public final String toString() {
        return "RouteChangeSuccess(updatedRouteData=" + this.a + ", updatedRouteHandles=" + this.b + ", updatedRouteMetadata=" + this.c + ", toastContent=" + this.d + ", advancedRoutingOption=" + this.e + ")";
    }
}
