package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lnb implements sy0, xa0 {
    public final es0 a;

    public lnb(es0 es0Var) {
        es0Var.getClass();
        this.a = es0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("search origin", new sz0(this.a.getAnalyticsValue()));
        gb0Var.b("explore search box clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ExploreSearchBoxClicked : ", sjk.e(new Pair("href", null), new Pair("path", null), new Pair("search_origin", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lnb) && this.a == ((lnb) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ExploreSearchBoxClickedEvent(href=null, path=null, search_origin=" + this.a + ")";
    }
}
