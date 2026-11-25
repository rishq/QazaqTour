package defpackage;

import com.mapbox.maps.interactions.standard.generated.StandardPoi;
import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i6q implements sy0, xa0 {
    public final so0 a;

    public i6q(so0 so0Var) {
        this.a = so0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        so0 so0Var = this.a;
        if (so0Var != null) {
            linkedHashMapW.put("page type", new sz0(so0Var.getAnalyticsValue()));
        }
        u.C(StandardPoi.FEATURESET_ID, "photo id", linkedHashMapW);
        gb0Var.b("photo clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("PhotoClicked : ", sjk.e(new Pair("owned_by_user", null), new Pair("owner_id", null), new Pair("page_type", this.a), new Pair("photo_carousel_type", null), new Pair("photo_id", StandardPoi.FEATURESET_ID), new Pair("photo_location", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i6q) && this.a == ((i6q) obj).a;
    }

    public final int hashCode() {
        so0 so0Var = this.a;
        return (((so0Var == null ? 0 : so0Var.hashCode()) * 961) + 111178) * 31;
    }

    public final String toString() {
        return "PhotoClickedEvent(owned_by_user=null, owner_id=null, page_type=" + this.a + ", photo_carousel_type=null, photo_id=poi, photo_location=null)";
    }
}
