package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p200 implements sy0, xa0 {
    public final Long a;

    public p200(Long l) {
        this.a = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("trail id", new jz0(this.a.longValue()));
        gb0Var.b("trail details tour button clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TrailDetailsTourButtonClicked : ", sjk.e(new Pair("trail_id", this.a), new Pair("trail_page_type", null), new Pair("web_location", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p200) && this.a.equals(((p200) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() * 961;
    }

    public final String toString() {
        return coi.f(this.a, "TrailDetailsTourButtonClickedEvent(trail_id=", ", trail_page_type=null, web_location=null)");
    }
}
