package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wt7 {
    public final List a;
    public final List b;
    public final int c;
    public final boolean d;
    public final uz e;
    public final boolean f;
    public final aei g;

    public wt7(List list, List list2, int i, boolean z, uz uzVar, aei aeiVar, int i2) {
        z = (i2 & 8) != 0 ? false : z;
        uzVar = (i2 & 16) != 0 ? null : uzVar;
        aeiVar = (i2 & 64) != 0 ? null : aeiVar;
        list.getClass();
        list2.getClass();
        this.a = list;
        this.b = list2;
        this.c = i;
        this.d = z;
        this.e = uzVar;
        this.f = false;
        this.g = aeiVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wt7)) {
            return false;
        }
        wt7 wt7Var = (wt7) obj;
        return Intrinsics.f(this.a, wt7Var.a) && Intrinsics.f(this.b, wt7Var.b) && this.c == wt7Var.c && this.d == wt7Var.d && this.e == wt7Var.e && this.f == wt7Var.f && Intrinsics.f(this.g, wt7Var.g);
    }

    public final int hashCode() {
        int iB = jg3.b(d6e.a(this.c, fbu.b(this.a.hashCode() * 31, 31, this.b), 31), 31, this.d);
        uz uzVar = this.e;
        int iB2 = jg3.b((iB + (uzVar == null ? 0 : uzVar.hashCode())) * 31, 31, this.f);
        aei aeiVar = this.g;
        return iB2 + (aeiVar != null ? aeiVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbX = rr4.x("CustomRouteUpdate(routeUpdates=", ", routeAlerts=", ", ringAnimationAtHandleIndex=", this.a, this.b);
        sbX.append(this.c);
        sbX.append(", shouldAnimateLastPolyline=");
        sbX.append(this.d);
        sbX.append(", activityType=");
        sbX.append(this.e);
        sbX.append(", shouldClearSecondaryPolyline=");
        sbX.append(this.f);
        sbX.append(", linkedNeighborUpdate=");
        sbX.append(this.g);
        sbX.append(")");
        return sbX.toString();
    }
}
