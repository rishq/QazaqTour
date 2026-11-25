package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bjm implements sy0, xa0 {
    public final cm0 a;

    public bjm(cm0 cm0Var) {
        this.a = cm0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        cm0 cm0Var = this.a;
        if (cm0Var != null) {
            linkedHashMapW.put("navigator controls location", new sz0(cm0Var.getAnalyticsValue()));
        }
        gb0Var.b("navigator pause tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorPauseTapped : ", sjk.e(new Pair("has_watch", null), new Pair("navigator_controls_location", this.a), new Pair("navigator_session_id", null), new Pair("watch_app_installed", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bjm) && this.a == ((bjm) obj).a;
    }

    public final int hashCode() {
        cm0 cm0Var = this.a;
        return (cm0Var == null ? 0 : cm0Var.hashCode()) * 961;
    }

    public final String toString() {
        return "NavigatorPauseTappedEvent(has_watch=null, navigator_controls_location=" + this.a + ", navigator_session_id=null, watch_app_installed=null)";
    }
}
