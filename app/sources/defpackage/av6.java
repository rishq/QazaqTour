package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class av6 implements cv6 {
    public final vpb a;
    public final boolean b;
    public final osc c;
    public final ruc d;

    public av6(vpb vpbVar, boolean z, osc oscVar, ruc rucVar) {
        vpbVar.getClass();
        this.a = vpbVar;
        this.b = z;
        this.c = oscVar;
        this.d = rucVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof av6)) {
            return false;
        }
        av6 av6Var = (av6) obj;
        return Intrinsics.f(this.a, av6Var.a) && this.b == av6Var.b && Intrinsics.f(this.c, av6Var.c) && Intrinsics.f(this.d, av6Var.d);
    }

    public final int hashCode() {
        int iB = jg3.b(this.a.hashCode() * 31, 31, this.b);
        osc oscVar = this.c;
        int iHashCode = (iB + (oscVar == null ? 0 : oscVar.hashCode())) * 31;
        ruc rucVar = this.d;
        return iHashCode + (rucVar != null ? rucVar.hashCode() : 0);
    }

    public final String toString() {
        return "Loaded(searchResults=" + this.a + ", triggeredByUser=" + this.b + ", recentTrailsResult=" + this.c + ", recommendedTrailResult=" + this.d + ")";
    }
}
