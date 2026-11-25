package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tuk implements sy0, xa0 {
    public final long a;
    public final long b;
    public final String c;

    public tuk(long j, long j2, String str) {
        this.a = j;
        this.b = j2;
        this.c = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("num search results", new jz0(this.a));
        linkedHashMapW.put("query length", new jz0(this.b));
        u.C(this.c, "search query", linkedHashMapW);
        gb0Var.b("member search results returned", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("MemberSearchResultsReturned : ", sjk.e(new Pair("num_search_results", Long.valueOf(this.a)), new Pair("query_length", Long.valueOf(this.b)), new Pair("search_query", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tuk)) {
            return false;
        }
        tuk tukVar = (tuk) obj;
        return this.a == tukVar.a && this.b == tukVar.b && this.c.equals(tukVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + u.b(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "MemberSearchResultsReturnedEvent(num_search_results=", ", query_length=");
        jg3.j(this.b, ", search_query=", this.c, sbP);
        sbP.append(")");
        return sbP.toString();
    }
}
