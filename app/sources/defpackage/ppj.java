package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ppj implements sy0, xa0 {
    public final cl0 a;
    public final kl0 b;

    public ppj(cl0 cl0Var, kl0 kl0Var) {
        kl0Var.getClass();
        this.a = cl0Var;
        this.b = kl0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        cl0 cl0Var = this.a;
        if (cl0Var != null) {
            linkedHashMapW.put("map drawer location", new sz0(cl0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("map location", new sz0(this.b.getAnalyticsValue()));
        gb0Var.b("map base layer list expanded", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("MapBaseLayerListExpanded : ", sjk.e(new Pair("map_drawer_location", this.a), new Pair("map_location", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ppj)) {
            return false;
        }
        ppj ppjVar = (ppj) obj;
        return this.a == ppjVar.a && this.b == ppjVar.b;
    }

    public final int hashCode() {
        cl0 cl0Var = this.a;
        return this.b.hashCode() + ((cl0Var == null ? 0 : cl0Var.hashCode()) * 31);
    }

    public final String toString() {
        return "MapBaseLayerListExpandedEvent(map_drawer_location=" + this.a + ", map_location=" + this.b + ")";
    }
}
