package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w1k implements sy0, xa0 {
    public final kl0 a;
    public final cl0 b;

    public w1k(cl0 cl0Var, kl0 kl0Var) {
        kl0Var.getClass();
        cl0Var.getClass();
        this.a = kl0Var;
        this.b = cl0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("map location", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("to map tab", new sz0(this.b.getAnalyticsValue()));
        gb0Var.b("map layer drawer tab tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("MapLayerDrawerTabTapped : ", sjk.e(new Pair("map_location", this.a), new Pair("to_map_tab", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w1k)) {
            return false;
        }
        w1k w1kVar = (w1k) obj;
        return this.a == w1kVar.a && this.b == w1kVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MapLayerDrawerTabTappedEvent(map_location=" + this.a + ", to_map_tab=" + this.b + ")";
    }
}
