package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e0k implements sy0, xa0, bzw {
    public final boolean a;
    public final kl0 b;
    public final Long c;

    public e0k(boolean z, kl0 kl0Var, Long l) {
        kl0Var.getClass();
        this.a = z;
        this.b = kl0Var;
        this.c = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("is addition", new gc0(this.a));
        linkedHashMapW.put("map location", new sz0(this.b.getAnalyticsValue()));
        Long l = this.c;
        if (l != null) {
            linkedHashMapW.put("trail id", new jz0(l.longValue()));
        }
        gb0Var.b("map heatmap tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("MapHeatmapTapped : ", sjk.e(new Pair("is_addition", Boolean.valueOf(this.a)), new Pair("map_location", this.b), new Pair("trail_id", this.c)));
    }

    @Override // defpackage.bzw
    public final void d(c6j c6jVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_addition", new gc0(this.a));
        linkedHashMap.put("map_location", new sz0(this.b.getAnalyticsValue()));
        Long l = this.c;
        if (l != null) {
            linkedHashMap.put("trail_id", new jz0(l.longValue()));
        }
        c6jVar.x("Map_Heatmap_Tapped", linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0k)) {
            return false;
        }
        e0k e0kVar = (e0k) obj;
        return this.a == e0kVar.a && this.b == e0kVar.b && Intrinsics.f(this.c, e0kVar.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31;
        Long l = this.c;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapHeatmapTappedEvent(is_addition=");
        sb.append(this.a);
        sb.append(", map_location=");
        sb.append(this.b);
        sb.append(", trail_id=");
        return h18.m(sb, this.c, ")");
    }
}
