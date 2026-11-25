package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r85 implements sy0, xa0 {
    public final kl0 a;

    public r85(kl0 kl0Var) {
        kl0Var.getClass();
        this.a = kl0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("map location", new sz0(this.a.getAnalyticsValue()));
        gb0Var.b("community heatmaps cta viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunityHeatmapsCTAViewed : ", rjk.b(new Pair("map_location", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r85) && this.a == ((r85) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "CommunityHeatmapsCTAViewedEvent(map_location=" + this.a + ")";
    }
}
