package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class clu implements sy0, xa0 {
    public final wr0 a;

    public clu(wr0 wr0Var) {
        this.a = wr0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        wr0 wr0Var = this.a;
        if (wr0Var != null) {
            linkedHashMapW.put("location", new sz0(wr0Var.getAnalyticsValue()));
        }
        gb0Var.b("saved custom routes build cta clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("SavedCustomRoutesBuildCTAClicked : ", rjk.b(new Pair("location", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof clu) && this.a == ((clu) obj).a;
    }

    public final int hashCode() {
        wr0 wr0Var = this.a;
        if (wr0Var == null) {
            return 0;
        }
        return wr0Var.hashCode();
    }

    public final String toString() {
        return "SavedCustomRoutesBuildCTAClickedEvent(location=" + this.a + ")";
    }
}
