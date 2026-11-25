package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nv20 {
    public static final nv20 g = new nv20(isg.H(new gu20[0]), false);
    public final tfg a;
    public final boolean b;
    public final boolean c;
    public final tfg d;
    public final int e;
    public final boolean f;

    public nv20(tfg tfgVar, boolean z) {
        this.a = tfgVar;
        this.b = z;
        List list = tfgVar.b;
        this.c = !list.isEmpty();
        this.d = tfgVar;
        int size = list.size() - list.size();
        this.e = size;
        this.f = size > 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nv20)) {
            return false;
        }
        nv20 nv20Var = (nv20) obj;
        return this.a.equals(nv20Var.a) && this.b == nv20Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + jg3.b(this.a.b.hashCode() * 31, 31, false);
    }

    public final String toString() {
        return "WaypointsListingSectionViewState(waypoints=" + this.a + ", limitVisibleWaypoints=false, withAddOption=" + this.b + ")";
    }
}
