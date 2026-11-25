package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class t75 implements sy0, xa0 {
    public final af0 a;
    public final Double b;

    public t75(af0 af0Var, Double d) {
        af0Var.getClass();
        this.a = af0Var;
        this.b = d;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("feed location", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("total display time", new wc0(this.b.doubleValue()));
        gb0Var.b("community feed react list exited", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunityFeedReactListExited : ", sjk.e(new Pair("feed_location", this.a), new Pair("total_display_time", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t75)) {
            return false;
        }
        t75 t75Var = (t75) obj;
        return this.a == t75Var.a && this.b.equals(t75Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CommunityFeedReactListExitedEvent(feed_location=" + this.a + ", total_display_time=" + this.b + ")";
    }
}
