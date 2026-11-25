package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q7b {
    public final Long a;
    public final wk0 b;

    public q7b(Long l, wk0 wk0Var) {
        this.a = l;
        this.b = wk0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q7b)) {
            return false;
        }
        q7b q7bVar = (q7b) obj;
        return Intrinsics.f(this.a, q7bVar.a) && this.b == q7bVar.b;
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        wk0 wk0Var = this.b;
        return iHashCode + (wk0Var != null ? wk0Var.hashCode() : 0);
    }

    public final String toString() {
        return "ExploreLocation(locationId=" + this.a + ", areaType=" + this.b + ")";
    }

    public /* synthetic */ q7b(wk0 wk0Var) {
        this(null, wk0Var);
    }
}
