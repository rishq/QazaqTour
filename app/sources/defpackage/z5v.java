package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z5v implements sy0, xa0 {
    public final List a;
    public final es0 b;

    public z5v(List list, es0 es0Var) {
        this.a = list;
        this.b = es0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        List list = this.a;
        if (list != null) {
            linkedHashMapW.put("applied filter labels", new ez0(list));
        }
        linkedHashMapW.put("location", new sz0(this.b.getAnalyticsValue()));
        gb0Var.b("search suggestion null state viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("SearchSuggestionNullStateViewed : ", sjk.e(new Pair("applied_filter_labels", this.a), new Pair("location", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z5v)) {
            return false;
        }
        z5v z5vVar = (z5v) obj;
        return Intrinsics.f(this.a, z5vVar.a) && this.b == z5vVar.b;
    }

    public final int hashCode() {
        List list = this.a;
        return this.b.hashCode() + ((list == null ? 0 : list.hashCode()) * 31);
    }

    public final String toString() {
        return "SearchSuggestionNullStateViewedEvent(applied_filter_labels=" + this.a + ", location=" + this.b + ")";
    }
}
