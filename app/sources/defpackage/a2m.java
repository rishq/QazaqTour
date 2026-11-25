package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a2m implements sy0, xa0 {
    public final cm0 a;

    public a2m(cm0 cm0Var) {
        cm0Var.getClass();
        this.a = cm0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("navigator controls location", new sz0(this.a.getAnalyticsValue()));
        gb0Var.b("navigator add route guidance card tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorAddRouteGuidanceCardTapped : ", rjk.b(new Pair("navigator_controls_location", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a2m) && this.a == ((a2m) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "NavigatorAddRouteGuidanceCardTappedEvent(navigator_controls_location=" + this.a + ")";
    }
}
