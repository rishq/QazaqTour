package defpackage;

import com.alltrails.model.filter.Filter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class afo {
    public final int a;
    public final Filter b;
    public final List c;
    public final List d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    public afo(int i, Filter filter, List list, List list2, boolean z, boolean z2, boolean z3) {
        filter.getClass();
        list.getClass();
        list2.getClass();
        this.a = i;
        this.b = filter;
        this.c = list;
        this.d = list2;
        this.e = z;
        this.f = z2;
        this.g = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof afo)) {
            return false;
        }
        afo afoVar = (afo) obj;
        return this.a == afoVar.a && Intrinsics.f(this.b, afoVar.b) && Intrinsics.f(this.c, afoVar.c) && Intrinsics.f(this.d, afoVar.d) && this.e == afoVar.e && this.f == afoVar.f && this.g == afoVar.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + jg3.b(jg3.b(fbu.b(fbu.b((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31, 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverFilteredStateParams(resultsBottomSheetState=");
        sb.append(this.a);
        sb.append(", filter=");
        sb.append(this.b);
        sb.append(", availableFilters=");
        rr4.C(sb, this.c, ", filterFieldUidsInLoadingState=", this.d, ", isExpandable=");
        cy3.r(", isPlaceInBounds=", ", isPlaceSelected=", sb, this.e, this.f);
        return u.m(")", sb, this.g);
    }
}
