package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fum implements sy0, xa0 {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final String d;

    public fum(Boolean bool, Boolean bool2, Boolean bool3, String str) {
        this.a = bool;
        this.b = bool2;
        this.c = bool3;
        this.d = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("is paused", new gc0(this.a.booleanValue()));
        linkedHashMapW.put("is recording", new gc0(this.b.booleanValue()));
        linkedHashMapW.put("route loaded", new gc0(this.c.booleanValue()));
        u.C(this.d, "trail id", linkedHashMapW);
        gb0Var.b("navigator watch controls shown", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorWatchControlsShown : ", sjk.e(new Pair("is_paused", this.a), new Pair("is_recording", this.b), new Pair("navigator_session_id", null), new Pair("route_loaded", this.c), new Pair("trail_id", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fum)) {
            return false;
        }
        fum fumVar = (fum) obj;
        return this.a.equals(fumVar.a) && this.b.equals(fumVar.b) && this.c.equals(fumVar.c) && this.d.equals(fumVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + cy3.c(this.c, cy3.c(this.b, this.a.hashCode() * 31, 961), 31);
    }

    public final String toString() {
        return "NavigatorWatchControlsShownEvent(is_paused=" + this.a + ", is_recording=" + this.b + ", navigator_session_id=null, route_loaded=" + this.c + ", trail_id=" + this.d + ")";
    }
}
