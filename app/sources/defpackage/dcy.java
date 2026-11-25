package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dcy implements fhm {
    public final yev b;
    public final long c;
    public final Function1 d;

    public dcy(yev yevVar, long j, Function1 function1) {
        this.b = yevVar;
        this.c = j;
        this.d = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dcy)) {
            return false;
        }
        dcy dcyVar = (dcy) obj;
        return this.b.equals(dcyVar.b) && z1o.d(this.c, dcyVar.c) && this.d.equals(dcyVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + u.b(this.b.hashCode() * 31, 31, this.c);
    }

    public final String toString() {
        return "PointSelected(pointRequest=" + this.b + ", tapOffset=" + z1o.k(this.c) + ", resolveCanAddWaypoint=" + this.d + ")";
    }
}
