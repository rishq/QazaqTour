package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zu6 {
    public final osc a;
    public final ruc b;

    public zu6(osc oscVar, ruc rucVar, int i) {
        oscVar = (i & 1) != 0 ? null : oscVar;
        rucVar = (i & 2) != 0 ? null : rucVar;
        this.a = oscVar;
        this.b = rucVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zu6)) {
            return false;
        }
        zu6 zu6Var = (zu6) obj;
        return Intrinsics.f(this.a, zu6Var.a) && Intrinsics.f(this.b, zu6Var.b);
    }

    public final int hashCode() {
        osc oscVar = this.a;
        int iHashCode = (oscVar == null ? 0 : oscVar.hashCode()) * 31;
        ruc rucVar = this.b;
        return iHashCode + (rucVar != null ? rucVar.hashCode() : 0);
    }

    public final String toString() {
        return "TrailHighlightResult(recentTrails=" + this.a + ", recommendation=" + this.b + ")";
    }
}
