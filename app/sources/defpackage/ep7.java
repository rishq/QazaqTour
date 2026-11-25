package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ep7 {
    public final List a;
    public final List b;
    public final List c;
    public final int d;

    public ep7(List list, List list2, int i, List list3) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ep7)) {
            return false;
        }
        ep7 ep7Var = (ep7) obj;
        return Intrinsics.f(this.a, ep7Var.a) && Intrinsics.f(this.b, ep7Var.b) && Intrinsics.f(this.c, ep7Var.c) && this.d == ep7Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + fbu.b(fbu.b(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbX = rr4.x("Snapshot(segments=", ", handles=", ", waypoints=", this.a, this.b);
        sbX.append(this.c);
        sbX.append(", ringIndex=");
        sbX.append(this.d);
        sbX.append(")");
        return sbX.toString();
    }
}
