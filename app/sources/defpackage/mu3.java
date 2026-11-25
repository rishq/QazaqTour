package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class mu3 {
    public final tfg a;
    public final jzk b;

    public mu3(tfg tfgVar, jzk jzkVar) {
        jzkVar.getClass();
        this.a = tfgVar;
        this.b = jzkVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mu3)) {
            return false;
        }
        mu3 mu3Var = (mu3) obj;
        return this.a.equals(mu3Var.a) && Intrinsics.f(this.b, mu3Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.b.hashCode() * 31);
    }

    public final String toString() {
        return "CachedActionMenuState(menuItems=" + this.a + ", horizontalPlacement=" + this.b + ")";
    }
}
