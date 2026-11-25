package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sjm implements sy0, xa0, kk3 {
    public final cm0 a;

    public sjm(cm0 cm0Var, int i) {
        this.a = (i & 4) != 0 ? null : cm0Var;
    }

    @Override // defpackage.kk3
    public final void a(s0f s0fVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        cm0 cm0Var = this.a;
        if (cm0Var != null) {
            linkedHashMap.put("navigator_controls_location", new sz0(cm0Var.getAnalyticsValue()));
        }
        ((xk3) ((wk3) s0fVar.c)).a("Navigator_Resume_Tapped", linkedHashMap);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        cm0 cm0Var = this.a;
        if (cm0Var != null) {
            linkedHashMapW.put("navigator controls location", new sz0(cm0Var.getAnalyticsValue()));
        }
        gb0Var.b("navigator resume tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorResumeTapped : ", sjk.e(new Pair("distance_from_prev_segment_mi", null), new Pair("has_watch", null), new Pair("navigator_controls_location", this.a), new Pair("watch_app_installed", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sjm) && this.a == ((sjm) obj).a;
    }

    public final int hashCode() {
        cm0 cm0Var = this.a;
        return (cm0Var == null ? 0 : cm0Var.hashCode()) * 31;
    }

    public final String toString() {
        return "NavigatorResumeTappedEvent(distance_from_prev_segment_mi=null, has_watch=null, navigator_controls_location=" + this.a + ", watch_app_installed=null)";
    }
}
