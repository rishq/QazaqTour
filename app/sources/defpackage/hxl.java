package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hxl extends f0m {
    public final h50 b;
    public final or20 c;

    public hxl(h50 h50Var, or20 or20Var) {
        h50Var.getClass();
        or20Var.getClass();
        this.b = h50Var;
        this.c = or20Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hxl)) {
            return false;
        }
        hxl hxlVar = (hxl) obj;
        return Intrinsics.f(this.b, hxlVar.b) && this.c == hxlVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "OnAddWaypoint(waypoint=" + this.b + ", editMode=" + this.c + ")";
    }
}
