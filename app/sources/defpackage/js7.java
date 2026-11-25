package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class js7 {
    public final List a;
    public final List b;
    public final tfg c;

    public js7(List list, List list2, tfg tfgVar) {
        list.getClass();
        list2.getClass();
        tfgVar.getClass();
        this.a = list;
        this.b = list2;
        this.c = tfgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof js7)) {
            return false;
        }
        js7 js7Var = (js7) obj;
        return Intrinsics.f(this.a, js7Var.a) && Intrinsics.f(this.b, js7Var.b) && Intrinsics.f(this.c, js7Var.c);
    }

    public final int hashCode() {
        return this.c.b.hashCode() + fbu.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbX = rr4.x("CachedRouteState(paths=", ", lineSegments=", ", routes=", this.a, this.b);
        sbX.append(this.c);
        sbX.append(")");
        return sbX.toString();
    }
}
