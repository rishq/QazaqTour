package defpackage;

import com.alltrails.model.filter.RangeFilter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class uq1 {
    public final kw2 a;
    public final vzc b;
    public final RangeFilter c;

    public uq1(kw2 kw2Var, vzc vzcVar) {
        vzcVar.getClass();
        this.a = kw2Var;
        this.b = vzcVar;
        xiw xiwVar = vzcVar instanceof xiw ? (xiw) vzcVar : null;
        this.c = xiwVar != null ? xiwVar.d(kw2Var.c) : null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof uq1)) {
            return false;
        }
        uq1 uq1Var = (uq1) obj;
        return this.a.equals(uq1Var.a) && Intrinsics.f(this.b, uq1Var.b) && Intrinsics.f(this.c, uq1Var.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        RangeFilter rangeFilter = this.c;
        return iHashCode + (rangeFilter != null ? rangeFilter.hashCode() : 0);
    }

    public final String toString() {
        return "AppliedFilterFieldRef(availableFilter=" + this.a + ", filterField=" + this.b + ")";
    }
}
