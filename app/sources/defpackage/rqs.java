package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rqs implements sy0, xa0 {
    public final sq0 a;

    public rqs(sq0 sq0Var) {
        sq0Var.getClass();
        this.a = sq0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("location", new sz0(this.a.getAnalyticsValue()));
        gb0Var.b("rei claim button clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ReiClaimButtonClicked : ", sjk.e(new Pair("location", this.a), new Pair("tier", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rqs) && this.a == ((rqs) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    public final String toString() {
        return "ReiClaimButtonClickedEvent(location=" + this.a + ", tier=null)";
    }
}
