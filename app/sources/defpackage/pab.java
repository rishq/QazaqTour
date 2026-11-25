package defpackage;

import com.alltrails.model.filter.Filter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pab implements rab {
    public final Filter a;
    public final int b;
    public final eab c;
    public final boolean d;
    public final ibb e;
    public final aab f;

    public pab(Filter filter, int i, eab eabVar, boolean z, ibb ibbVar, aab aabVar) {
        filter.getClass();
        eabVar.getClass();
        ibbVar.getClass();
        aabVar.getClass();
        this.a = filter;
        this.b = i;
        this.c = eabVar;
        this.d = z;
        this.e = ibbVar;
        this.f = aabVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pab)) {
            return false;
        }
        pab pabVar = (pab) obj;
        return Intrinsics.f(this.a, pabVar.a) && this.b == pabVar.b && this.c == pabVar.c && this.d == pabVar.d && this.e == pabVar.e && this.f == pabVar.f;
    }

    public final int hashCode() {
        return this.f.hashCode() + ((this.e.hashCode() + jg3.b((this.c.hashCode() + d6e.a(this.b, this.a.hashCode() * 31, 31)) * 31, 31, this.d)) * 31);
    }

    public final String toString() {
        return "FiltersApplied(filter=" + this.a + ", trailCount=" + this.b + ", searchOrigin=" + this.c + ", isMetricUser=" + this.d + ", sheetType=" + this.e + ", applicationMethod=" + this.f + ")";
    }
}
