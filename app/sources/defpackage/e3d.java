package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class e3d implements lfy {
    public final xi50 a;

    public e3d(xi50 xi50Var) {
        xi50Var.getClass();
        this.a = xi50Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e3d) && Intrinsics.f(this.a, ((e3d) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DaggerReady(applyUserAttributesToFirebaseTrace=" + this.a + ")";
    }
}
