package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q5v implements sy0, xa0 {
    public final Long a;
    public final String b;
    public final ArrayList c;
    public final es0 d;
    public final Long e;
    public final String f;

    public q5v(Long l, String str, ArrayList arrayList, es0 es0Var, Long l2, String str2) {
        this.a = l;
        this.b = str;
        this.c = arrayList;
        this.d = es0Var;
        this.e = l2;
        this.f = str2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("filter index", new jz0(this.a.longValue()));
        String str = this.b;
        if (str != null) {
            u.C(str, "filter label", linkedHashMapW);
        }
        rr4.D(this.c, linkedHashMapW, "filter record types");
        linkedHashMapW.put("location", new sz0(this.d.getAnalyticsValue()));
        linkedHashMapW.put("query length", new jz0(this.e.longValue()));
        String str2 = this.f;
        if (str2 != null) {
            u.C(str2, "query text", linkedHashMapW);
        }
        gb0Var.b("search suggestion filter tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("SearchSuggestionFilterTapped : ", sjk.e(new Pair("filter_index", this.a), new Pair("filter_label", this.b), new Pair("filter_record_types", this.c), new Pair("location", this.d), new Pair("query_id", null), new Pair("query_length", this.e), new Pair("query_text", this.f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q5v)) {
            return false;
        }
        q5v q5vVar = (q5v) obj;
        return this.a.equals(q5vVar.a) && Intrinsics.f(this.b, q5vVar.b) && this.c.equals(q5vVar.c) && this.d == q5vVar.d && this.e.equals(q5vVar.e) && Intrinsics.f(this.f, q5vVar.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iE = coi.e(this.e, (this.d.hashCode() + jwo.c(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31)) * 961, 31);
        String str2 = this.f;
        return iE + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbG = hza.g("SearchSuggestionFilterTappedEvent(filter_index=", this.a, ", filter_label=", this.b, ", filter_record_types=");
        sbG.append(this.c);
        sbG.append(", location=");
        sbG.append(this.d);
        sbG.append(", query_id=null, query_length=");
        sbG.append(this.e);
        sbG.append(", query_text=");
        sbG.append(this.f);
        sbG.append(")");
        return sbG.toString();
    }
}
