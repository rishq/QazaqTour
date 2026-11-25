package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r5z implements sy0, xa0 {
    public final kv0 a;
    public final mv0 b;

    public r5z(kv0 kv0Var, mv0 mv0Var) {
        kv0Var.getClass();
        mv0Var.getClass();
        this.a = kv0Var;
        this.b = mv0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put(ggz.FEATURE, new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("tooltip location", new sz0(this.b.getAnalyticsValue()));
        gb0Var.b("tooltip viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TooltipViewed : ", sjk.e(new Pair(ggz.FEATURE, this.a), new Pair("tooltip_location", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r5z)) {
            return false;
        }
        r5z r5zVar = (r5z) obj;
        return this.a == r5zVar.a && this.b == r5zVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TooltipViewedEvent(feature=" + this.a + ", tooltip_location=" + this.b + ")";
    }
}
