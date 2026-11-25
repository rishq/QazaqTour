package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fen implements sy0, xa0 {
    public final wn0 a;
    public final yn0 b;
    public final ao0 c;
    public final Long d;

    public fen(wn0 wn0Var, yn0 yn0Var, ao0 ao0Var, Long l, int i) {
        l = (i & 16) != 0 ? null : l;
        wn0Var.getClass();
        yn0Var.getClass();
        ao0Var.getClass();
        this.a = wn0Var;
        this.b = yn0Var;
        this.c = ao0Var;
        this.d = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("null action", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("null location", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("null state", new sz0(this.c.getAnalyticsValue()));
        Long l = this.d;
        if (l != null) {
            linkedHashMapW.put("trail id", new jz0(l.longValue()));
        }
        gb0Var.b("null state cta clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NullStateCTAClicked : ", sjk.e(new Pair("custom_route_id", null), new Pair("null_action", this.a), new Pair("null_location", this.b), new Pair("null_state", this.c), new Pair("trail_id", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fen)) {
            return false;
        }
        fen fenVar = (fen) obj;
        return this.a == fenVar.a && this.b == fenVar.b && this.c == fenVar.c && Intrinsics.f(this.d, fenVar.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        Long l = this.d;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "NullStateCTAClickedEvent(custom_route_id=null, null_action=" + this.a + ", null_location=" + this.b + ", null_state=" + this.c + ", trail_id=" + this.d + ")";
    }
}
