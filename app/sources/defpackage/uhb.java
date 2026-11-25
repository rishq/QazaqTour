package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uhb implements sy0, xa0 {
    public final wh0 a;
    public final yh0 b;
    public final Long c;

    public uhb(wh0 wh0Var, yh0 yh0Var, Long l) {
        wh0Var.getClass();
        yh0Var.getClass();
        this.a = wh0Var;
        this.b = yh0Var;
        this.c = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("action taken", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("pin type", new sz0(this.b.getAnalyticsValue()));
        Long l = this.c;
        if (l != null) {
            linkedHashMapW.put("trail id", new jz0(l.longValue()));
        }
        gb0Var.b("explore map pin selected", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ExploreMapPinSelected : ", sjk.e(new Pair("action_taken", this.a), new Pair("map_location", null), new Pair("pin_type", this.b), new Pair("trail_id", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uhb)) {
            return false;
        }
        uhb uhbVar = (uhb) obj;
        return this.a == uhbVar.a && this.b == uhbVar.b && Intrinsics.f(this.c, uhbVar.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 961)) * 31;
        Long l = this.c;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExploreMapPinSelectedEvent(action_taken=");
        sb.append(this.a);
        sb.append(", map_location=null, pin_type=");
        sb.append(this.b);
        sb.append(", trail_id=");
        return h18.m(sb, this.c, ")");
    }
}
