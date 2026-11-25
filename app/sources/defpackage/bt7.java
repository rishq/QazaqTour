package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bt7 {
    public final r0u a;
    public final List b;

    public bt7(r0u r0uVar, tfg tfgVar) {
        tfgVar.getClass();
        this.a = r0uVar;
        this.b = tfgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bt7)) {
            return false;
        }
        bt7 bt7Var = (bt7) obj;
        return this.a.equals(bt7Var.a) && Intrinsics.f(this.b, bt7Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "RouteWithHandles(route=" + this.a + ", handles=" + this.b + ")";
    }
}
