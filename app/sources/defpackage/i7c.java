package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i7c implements sy0, xa0 {
    public final ci0 a;
    public final ei0 b;
    public final Boolean c;
    public final Long d;
    public final Long e;
    public final Boolean f;
    public final Boolean g;

    public i7c(ci0 ci0Var, ei0 ei0Var, Boolean bool, Long l, Long l2, Boolean bool2, Boolean bool3) {
        ci0Var.getClass();
        ei0Var.getClass();
        this.a = ci0Var;
        this.b = ei0Var;
        this.c = bool;
        this.d = l;
        this.e = l2;
        this.f = bool2;
        this.g = bool3;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("fab button location", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("fab cta", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("heatmap applied", new gc0(this.c.booleanValue()));
        linkedHashMapW.put("number pois", new jz0(this.d.longValue()));
        linkedHashMapW.put("number trails", new jz0(this.e.longValue()));
        linkedHashMapW.put("online", new gc0(this.f.booleanValue()));
        linkedHashMapW.put("overlays applied", new gc0(this.g.booleanValue()));
        gb0Var.b("fabb menu item clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("FABBMenuItemClicked : ", sjk.e(new Pair("fab_button_location", this.a), new Pair("fab_cta", this.b), new Pair("heatmap_applied", this.c), new Pair("index_position", null), new Pair("is_featured", null), new Pair("new_badge_on_observation", null), new Pair("number_pois", this.d), new Pair("number_trails", this.e), new Pair("online", this.f), new Pair("overlays_applied", this.g)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i7c)) {
            return false;
        }
        i7c i7cVar = (i7c) obj;
        return this.a == i7cVar.a && this.b == i7cVar.b && this.c.equals(i7cVar.c) && this.d.equals(i7cVar.d) && this.e.equals(i7cVar.e) && this.f.equals(i7cVar.f) && this.g.equals(i7cVar.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + cy3.c(this.f, coi.e(this.e, coi.e(this.d, cy3.c(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 923521), 31), 31), 31);
    }

    public final String toString() {
        return "FABBMenuItemClickedEvent(fab_button_location=" + this.a + ", fab_cta=" + this.b + ", heatmap_applied=" + this.c + ", index_position=null, is_featured=null, new_badge_on_observation=null, number_pois=" + this.d + ", number_trails=" + this.e + ", online=" + this.f + ", overlays_applied=" + this.g + ")";
    }
}
