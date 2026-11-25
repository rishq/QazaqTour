package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q9k {
    public final r30 a;
    public final boolean b;

    public q9k(r30 r30Var, boolean z) {
        this.a = r30Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q9k)) {
            return false;
        }
        q9k q9kVar = (q9k) obj;
        return Intrinsics.f(this.a, q9kVar.a) && this.b == q9kVar.b;
    }

    public final int hashCode() {
        r30 r30Var = this.a;
        return Boolean.hashCode(this.b) + ((r30Var == null ? 0 : Long.hashCode(r30Var.a)) * 31);
    }

    public final String toString() {
        return "MapProximity(mapRemoteId=" + this.a + ", isNearbyTrail=" + this.b + ")";
    }
}
