package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vbm implements sy0, xa0 {
    public final Boolean a;
    public final boolean b;
    public final boolean c;
    public final Boolean d;
    public final km0 e;
    public final Long f;
    public final List g;

    public vbm(Boolean bool, boolean z, boolean z2, Boolean bool2, km0 km0Var, Long l, List list) {
        km0Var.getClass();
        this.a = bool;
        this.b = z;
        this.c = z2;
        this.d = bool2;
        this.e = km0Var;
        this.f = l;
        this.g = list;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("is overflow menu", new gc0(this.a.booleanValue()));
        linkedHashMapW.put("is paused", new gc0(this.b));
        linkedHashMapW.put("is recording", new gc0(this.c));
        linkedHashMapW.put("route loaded", new gc0(this.d.booleanValue()));
        linkedHashMapW.put("section tapped", new sz0(this.e.getAnalyticsValue()));
        Long l = this.f;
        if (l != null) {
            linkedHashMapW.put("trail id", new jz0(l.longValue()));
        }
        List list = this.g;
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((oy0) it.next()).getAnalyticsValue());
            }
            rr4.D(arrayList, linkedHashMapW, "wearable type");
        }
        gb0Var.b("navigator drawer link tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorDrawerLinkTapped : ", sjk.e(new Pair("has_watch", null), new Pair("is_enabled", null), new Pair("is_overflow_menu", this.a), new Pair("is_paused", Boolean.valueOf(this.b)), new Pair("is_recording", Boolean.valueOf(this.c)), new Pair("navigator_session_id", null), new Pair("route_loaded", this.d), new Pair("section_tapped", this.e), new Pair("trail_id", this.f), new Pair("watch_app_installed", null), new Pair("wearable_type", this.g)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vbm)) {
            return false;
        }
        vbm vbmVar = (vbm) obj;
        return this.a.equals(vbmVar.a) && this.b == vbmVar.b && this.c == vbmVar.c && this.d.equals(vbmVar.d) && this.e == vbmVar.e && Intrinsics.f(this.f, vbmVar.f) && Intrinsics.f(this.g, vbmVar.g);
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + cy3.c(this.d, jg3.b(jg3.b(this.a.hashCode() * 31, 31, this.b), 961, this.c), 31)) * 31;
        Long l = this.f;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 961;
        List list = this.g;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavigatorDrawerLinkTappedEvent(has_watch=null, is_enabled=null, is_overflow_menu=");
        sb.append(this.a);
        sb.append(", is_paused=");
        sb.append(this.b);
        sb.append(", is_recording=");
        sb.append(this.c);
        sb.append(", navigator_session_id=null, route_loaded=");
        sb.append(this.d);
        sb.append(", section_tapped=");
        sb.append(this.e);
        sb.append(", trail_id=");
        sb.append(this.f);
        sb.append(", watch_app_installed=null, wearable_type=");
        return u.l(")", sb, this.g);
    }
}
