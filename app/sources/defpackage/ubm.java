package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ubm implements sy0, xa0 {
    public final Boolean a;
    public final String b;

    public ubm(String str, Boolean bool) {
        this.a = bool;
        this.b = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("is recording", new gc0(this.a.booleanValue()));
        String str = this.b;
        if (str != null) {
            u.C(str, "trail id", linkedHashMapW);
        }
        gb0Var.b("navigator drawer expanded", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorDrawerExpanded : ", sjk.e(new Pair("detent", null), new Pair("is_recording", this.a), new Pair("navigator_route_display_mode", null), new Pair("num_pois", null), new Pair("route_loaded", null), new Pair("segment_count", null), new Pair("trail_id", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ubm)) {
            return false;
        }
        ubm ubmVar = (ubm) obj;
        return this.a.equals(ubmVar.a) && Intrinsics.f(this.b, ubmVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 28629151;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "NavigatorDrawerExpandedEvent(detent=null, is_recording=" + this.a + ", navigator_route_display_mode=null, num_pois=null, route_loaded=null, segment_count=null, trail_id=" + this.b + ")";
    }
}
