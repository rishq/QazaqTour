package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pl6 implements rl6 {
    public final b40 a;

    public pl6(b40 b40Var) {
        b40Var.getClass();
        this.a = b40Var;
    }

    @Override // defpackage.rl6
    public final vie a() {
        k8j location = this.a.getLocation();
        return location != null ? new vie(location.getLat(), location.getLng(), (n3l) null) : evg.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pl6) && Intrinsics.f(this.a, ((pl6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "CustomRoute(map=" + this.a + ")";
    }
}
